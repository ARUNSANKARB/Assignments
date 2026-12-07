
use quick_commerce_db;

-- procedure for login quick commerce

DELIMITER $$
create procedure login(IN p_username varchar(255),IN p_password varchar(255),OUT p_role varchar(255))
BEGIN
declare v_password varchar(255);
declare v_is_active boolean;
declare v_role varchar(255);

select u.password,u.is_active,u.role into v_password,v_is_active,v_role
from user u
where u.username = p_username;

IF v_password is null or p_password <> v_password then signal sqlstate "45000" set message_text = "Invalid credentials";
END IF;

IF v_is_active = FALSE then signal sqlstate "45000" set message_text = "Invalid credentials";
END IF;

set p_role = v_role;
END;
$$

INSERT INTO user (username, password, role, is_active)
VALUES
('arun', 'arun@123', 'ADMIN', 1),
('rahul', 'rahul@123', 'CUSTOMER', 1),
('vijay', 'vijay@123', 'CUSTOMER', 1),
('kumar', 'kumar@123', 'RIDER', 1),
('store_manager', 'store@123', 'STORE_MANAGER', 1);

call login('arun', 'arun@123', @role);
select @role;

-- procedure for signup in quick commerce

DELIMITER $$
create procedure signup(IN p_name varchar(255),IN p_username varchar(255),IN p_password varchar(255),IN p_role varchar(255),IN p_email varchar(255),IN p_phone varchar(255))

BEGIN
declare v_user_id INT;
declare v_count INT;

select count(*) into v_count
from user
where username = p_username;

IF v_count > 0 then signal sqlstate "45000" set message_text = "Username already exists";
END IF;

IF p_role not in ('RIDER','CUSTOMER') then signal sqlstate "45000" set message_text = "Invalid role to insert";
END IF;

insert into user(username,password,role,is_active)  values(p_username,p_password,p_role,TRUE);
set v_user_id = LAST_INSERT_ID();

IF p_role = 'CUSTOMER' then insert into customer(customer_name,email,phone,user_id) values(p_name,p_email,p_phone,v_user_id);
END IF;

IF p_role = 'RIDER' then insert into rider(rider_name,phone,user_id) values(p_name,p_phone,v_user_id);
END IF;

END;
$$

call signup('bass','ba','bas12345','CUSTOMER','bas@gmail.com','8778020619');

-- using triggers in quick commerce as Order audit trigger

-- creating audit log table

CREATE TABLE order_audit_log (
    id INT PRIMARY KEY AUTO_INCREMENT,
    action VARCHAR(255),
    performed_by VARCHAR(255),
    performed_at DATE,
    order_id INT,
    customer_id INT
);

DELIMITER $$

CREATE TRIGGER trg_order_audit_log
AFTER INSERT ON customer_order
FOR EACH ROW
BEGIN
    INSERT INTO order_audit_log(action, performed_by, performed_at, order_id, customer_id)
    VALUES('ORDER_PLACED', USER(), CURRENT_DATE(), NEW.id, NEW.customer_id);
END;
$$
-- testing trigger

INSERT INTO customer_order(customer_id, order_date, total_amount, status)
VALUES(1, CURRENT_DATE(), 500, 'PLACED');

SELECT * FROM order_audit_log;
-- creating  audit log table 

CREATE TABLE inventory_audit_log (
    id INT PRIMARY KEY AUTO_INCREMENT,
    action VARCHAR(255),
    performed_by VARCHAR(255),
    performed_at DATE,
    inventory_id INT,
    old_quantity INT,
    new_quantity INT
);

DELIMITER $$

CREATE TRIGGER trg_inventory_audit_log
AFTER UPDATE ON inventory
FOR EACH ROW
BEGIN
    INSERT INTO inventory_audit_log(action, performed_by, performed_at, inventory_id, old_quantity, new_quantity)
    VALUES('STOCK_UPDATED', USER(), CURRENT_DATE(), OLD.id, OLD.quantity, NEW.quantity);
END;
$$

-- test inventory audit trigger

UPDATE inventory
SET quantity = quantity - 5
WHERE id = 1;

SELECT * FROM inventory_audit_log;


