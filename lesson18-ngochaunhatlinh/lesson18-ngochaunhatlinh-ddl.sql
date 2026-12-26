-- DDL cap nhat co so du lieu java25_shopping cho Lesson 18 (JPA/Hibernate Test)
-- Muc dich: Bo sung cot luong (C09_SALARY) va nguoi quan ly (C09_MANAGER_ID) cho bang t09_employee
-- de phuc vu cau 5 (Liet ke nhan vien co muc luong cao hon nguoi quan ly).

USE `java25_shopping`;

ALTER TABLE `t09_employee`
    ADD COLUMN `C09_SALARY` DECIMAL(17,2) NOT NULL DEFAULT 0 AFTER `C09_EMPLOYEE_PHONE`,
    ADD COLUMN `C09_MANAGER_ID` INT NULL AFTER `C09_SALARY`,
    ADD KEY `FK_T09_MANAGER` (`C09_MANAGER_ID`),
    ADD CONSTRAINT `FK_T09_MANAGER`
        FOREIGN KEY (`C09_MANAGER_ID`) REFERENCES `t09_employee` (`C09_EMPLOYEE_ID`);

-- Du lieu mau de kiem thu cau 5 (co the chinh sua theo nhu cau):
-- Nhan vien 3, 4 la quan ly cap cao (C09_MANAGER_ID = NULL)
-- Nhan vien 1 co luong 70000 > quan ly 3 (60000) -> thoa man dieu kien
-- Nhan vien 2 co luong 80000 < quan ly 4 (90000) -> khong thoa man
UPDATE `t09_employee` SET `C09_SALARY` = 70000.00, `C09_MANAGER_ID` = 3 WHERE `C09_EMPLOYEE_ID` = 1;
UPDATE `t09_employee` SET `C09_SALARY` = 80000.00, `C09_MANAGER_ID` = 4 WHERE `C09_EMPLOYEE_ID` = 2;
UPDATE `t09_employee` SET `C09_SALARY` = 60000.00, `C09_MANAGER_ID` = NULL WHERE `C09_EMPLOYEE_ID` = 3;
UPDATE `t09_employee` SET `C09_SALARY` = 90000.00, `C09_MANAGER_ID` = NULL WHERE `C09_EMPLOYEE_ID` = 4;
UPDATE `t09_employee` SET `C09_SALARY` = 55000.00, `C09_MANAGER_ID` = 3 WHERE `C09_EMPLOYEE_ID` = 5;
UPDATE `t09_employee` SET `C09_SALARY` = 65000.00, `C09_MANAGER_ID` = 3 WHERE `C09_EMPLOYEE_ID` = 6;
UPDATE `t09_employee` SET `C09_SALARY` = 95000.00, `C09_MANAGER_ID` = 4 WHERE `C09_EMPLOYEE_ID` = 7;
UPDATE `t09_employee` SET `C09_SALARY` = 45000.00, `C09_MANAGER_ID` = 6 WHERE `C09_EMPLOYEE_ID` = 8;
UPDATE `t09_employee` SET `C09_SALARY` = 50000.00, `C09_MANAGER_ID` = 6 WHERE `C09_EMPLOYEE_ID` = 9;
UPDATE `t09_employee` SET `C09_SALARY` = 48000.00, `C09_MANAGER_ID` = 7 WHERE `C09_EMPLOYEE_ID` = 10;
