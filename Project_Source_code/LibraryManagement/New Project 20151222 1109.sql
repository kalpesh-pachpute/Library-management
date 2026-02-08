-- MySQL Administrator dump 1.4
--
-- ------------------------------------------------------
-- Server version	5.6.17


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;


--
-- Create schema library_management
--

CREATE DATABASE IF NOT EXISTS library_management;
USE library_management;

--
-- Definition of table `adminuser`
--

DROP TABLE IF EXISTS `adminuser`;
CREATE TABLE `adminuser` (
  `Admin_Id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `F_Name` varchar(45) NOT NULL,
  `L_Name` varchar(45) NOT NULL,
  `Date_of_birth` varchar(45) NOT NULL,
  `Gender` varchar(45) NOT NULL,
  `Contact_No` varchar(45) NOT NULL,
  `Email_Id` varchar(45) NOT NULL,
  `Password` varchar(45) NOT NULL,
  `R_Password` varchar(45) NOT NULL,
  `City` varchar(45) NOT NULL,
  `Address` varchar(45) NOT NULL,
  PRIMARY KEY (`Admin_Id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `adminuser`
--

/*!40000 ALTER TABLE `adminuser` DISABLE KEYS */;
INSERT INTO `adminuser` (`Admin_Id`,`F_Name`,`L_Name`,`Date_of_birth`,`Gender`,`Contact_No`,`Email_Id`,`Password`,`R_Password`,`City`,`Address`) VALUES 
 (1,'Seema','Singh','28/05/1990','Female','8934567234','smsingh@gmail.com','seema123','seema123','maihar','houbhag calaony');
/*!40000 ALTER TABLE `adminuser` ENABLE KEYS */;


--
-- Definition of table `book_detail`
--

DROP TABLE IF EXISTS `book_detail`;
CREATE TABLE `book_detail` (
  `Book_Id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `Reference_No` varchar(45) NOT NULL,
  `Book_Name` varchar(45) NOT NULL,
  `Author_Name` varchar(45) NOT NULL,
  `Book_Category` varchar(45) NOT NULL,
  `Book_Language` varchar(45) NOT NULL,
  `Edition_No` varchar(45) NOT NULL,
  `Publisher_Name` varchar(45) NOT NULL,
  `Y_of_publication` varchar(45) NOT NULL,
  `T_Quantity` varchar(45) NOT NULL,
  `Book_Price` varchar(45) NOT NULL,
  `Description` varchar(45) NOT NULL,
  PRIMARY KEY (`Book_Id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `book_detail`
--

/*!40000 ALTER TABLE `book_detail` DISABLE KEYS */;
INSERT INTO `book_detail` (`Book_Id`,`Reference_No`,`Book_Name`,`Author_Name`,`Book_Category`,`Book_Language`,`Edition_No`,`Publisher_Name`,`Y_of_publication`,`T_Quantity`,`Book_Price`,`Description`) VALUES 
 (1,'4001','Java Technology','sun microsystem','English','Mca','4','Ashok Mishra','2007','1000','700','programming book'),
 (2,'4002','Sql Developer','Deepak Shukla','English','Mca','2','Ramanand Kashyap','2010','500','400','queary book '),
 (3,'4003','C++','Jhon Rechard ','English','Mca','7','Mohan Agrawal','2000','500','500','programming book'),
 (4,'4004','Basic Engineering Mathematics','S. Chand','English','BE/B.Tech','1','H.K.Dass,Dr. Rama Verma','2006','500','200','for the student of BE ');
/*!40000 ALTER TABLE `book_detail` ENABLE KEYS */;


--
-- Definition of table `faculty`
--

DROP TABLE IF EXISTS `faculty`;
CREATE TABLE `faculty` (
  `F_Id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `Faculty_Name` varchar(45) NOT NULL,
  `Date_of_birth` varchar(45) NOT NULL,
  `Gender` varchar(45) NOT NULL,
  `Contact_No` varchar(45) NOT NULL,
  `Designation` varchar(45) NOT NULL,
  `Department` varchar(45) NOT NULL,
  `Email_Id` varchar(45) NOT NULL,
  `City` varchar(45) NOT NULL,
  `Address` varchar(45) NOT NULL,
  PRIMARY KEY (`F_Id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `faculty`
--

/*!40000 ALTER TABLE `faculty` DISABLE KEYS */;
INSERT INTO `faculty` (`F_Id`,`Faculty_Name`,`Date_of_birth`,`Gender`,`Contact_No`,`Designation`,`Department`,`Email_Id`,`City`,`Address`) VALUES 
 (1,'Priyanka Vyas','02/09/1986','Female','9994445623','Assitant Professor','MCA','priyanka123@gmail.com','Lakhnau','Tilakwada calony');
/*!40000 ALTER TABLE `faculty` ENABLE KEYS */;


--
-- Definition of table `issue_book`
--

DROP TABLE IF EXISTS `issue_book`;
CREATE TABLE `issue_book` (
  `Issue_Book_Id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `Book_Id_1` int(10) unsigned DEFAULT NULL,
  `Book_Id_2` int(10) unsigned DEFAULT NULL,
  `Book_Id_3` int(10) unsigned DEFAULT NULL,
  `Reference_No_1` varchar(45) DEFAULT NULL,
  `Reference_No_2` varchar(45) DEFAULT NULL,
  `Reference_No_3` varchar(45) DEFAULT NULL,
  `Book_Name_1` varchar(45) DEFAULT NULL,
  `Book_Name_2` varchar(45) DEFAULT NULL,
  `Book_Name_3` varchar(45) DEFAULT NULL,
  `Book_Language_1` varchar(45) DEFAULT NULL,
  `Book_Language_2` varchar(45) DEFAULT NULL,
  `Book_Language_3` varchar(45) DEFAULT NULL,
  `T_B_Quantity_1` varchar(45) DEFAULT NULL,
  `T_B_Quantity_2` varchar(45) DEFAULT NULL,
  `T_B_Quantity_3` varchar(45) DEFAULT NULL,
  `I_B_Quantity_1` varchar(45) DEFAULT NULL,
  `I_B_Quantity_2` varchar(45) DEFAULT NULL,
  `I_B_Quantity_3` varchar(45) DEFAULT NULL,
  `L_B_Quantity_1` varchar(45) DEFAULT NULL,
  `L_B_Quantity_2` varchar(45) DEFAULT NULL,
  `L_B_Quantity_3` varchar(45) DEFAULT NULL,
  `Issue_Date` varchar(45) NOT NULL,
  `Return_Date` varchar(45) NOT NULL,
  `S_Id` int(10) unsigned DEFAULT NULL,
  `F_Id` int(10) unsigned DEFAULT NULL,
  `Student_Name` varchar(45) DEFAULT NULL,
  `Faculty_Name` varchar(45) DEFAULT NULL,
  `Contact_No` varchar(45) NOT NULL,
  `Department` varchar(45) NOT NULL,
  PRIMARY KEY (`Issue_Book_Id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `issue_book`
--

/*!40000 ALTER TABLE `issue_book` DISABLE KEYS */;
INSERT INTO `issue_book` (`Issue_Book_Id`,`Book_Id_1`,`Book_Id_2`,`Book_Id_3`,`Reference_No_1`,`Reference_No_2`,`Reference_No_3`,`Book_Name_1`,`Book_Name_2`,`Book_Name_3`,`Book_Language_1`,`Book_Language_2`,`Book_Language_3`,`T_B_Quantity_1`,`T_B_Quantity_2`,`T_B_Quantity_3`,`I_B_Quantity_1`,`I_B_Quantity_2`,`I_B_Quantity_3`,`L_B_Quantity_1`,`L_B_Quantity_2`,`L_B_Quantity_3`,`Issue_Date`,`Return_Date`,`S_Id`,`F_Id`,`Student_Name`,`Faculty_Name`,`Contact_No`,`Department`) VALUES 
 (1,1,2,3,'4001','4002','4003','Java Technology','Sql Developer','C++','Mca','Mca','Mca','900','700','1000','1','1','1','899','699','999','02/08/2015','16/08/2015',1,0,'Neha Agrawal','0','9945663423','MCA'),
 (2,1,2,0,'4001','4002','0','Java Technology','Sql Developer','0','Mca','Mca','0','999','700','0','1','1','0','998','699','0','01/11/2015','15/11/2015',0,1,'0','Priyanka Vyas','9994445623','MCA'),
 (3,2,3,4,'4002','4003','4004','Sql Developer','C++','Basic Engineering Mathematics','Mca','Mca','BE/B.Tech','700','1000','500','1','1','1','699','999','499','1/12/2015','15/12/2015',2,0,'priyanka vishwakarma','0','8962114708','MCA');
/*!40000 ALTER TABLE `issue_book` ENABLE KEYS */;


--
-- Definition of table `return_book`
--

DROP TABLE IF EXISTS `return_book`;
CREATE TABLE `return_book` (
  `Return_Book_Id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `Issue_Book_Id` int(10) unsigned NOT NULL,
  `Book_Id_1` int(10) unsigned DEFAULT NULL,
  `Book_Id_2` int(10) unsigned DEFAULT NULL,
  `Book_Id_3` int(10) unsigned DEFAULT NULL,
  `Reference_No_1` varchar(45) DEFAULT NULL,
  `Reference_No_2` varchar(45) DEFAULT NULL,
  `Reference_No_3` varchar(45) DEFAULT NULL,
  `Book_Name_1` varchar(45) DEFAULT NULL,
  `Book_Name_2` varchar(45) DEFAULT NULL,
  `Book_Name_3` varchar(45) DEFAULT NULL,
  `Book_Language_1` varchar(45) DEFAULT NULL,
  `Book_Language_2` varchar(45) DEFAULT NULL,
  `Book_Language_3` varchar(45) DEFAULT NULL,
  `I_B_Quantity_1` varchar(45) DEFAULT NULL,
  `I_B_Quantity_2` varchar(45) DEFAULT NULL,
  `I_B_Quantity_3` varchar(45) DEFAULT NULL,
  `L_B_Quantity_1` varchar(45) DEFAULT NULL,
  `L_B_Quantity_2` varchar(45) DEFAULT NULL,
  `L_B_Quantity_3` varchar(45) DEFAULT NULL,
  `R_B_Quantity_1` varchar(45) DEFAULT NULL,
  `R_B_Quantity_2` varchar(45) DEFAULT NULL,
  `R_B_Quantity_3` varchar(45) DEFAULT NULL,
  `T_B_Quantity_1` varchar(45) DEFAULT NULL,
  `T_B_Quantity_2` varchar(45) DEFAULT NULL,
  `T_B_Quantity_3` varchar(45) DEFAULT NULL,
  `Issue_Date` varchar(45) NOT NULL,
  `Return_Date` varchar(45) NOT NULL,
  `C_Return_Date` varchar(45) NOT NULL,
  `Over_Date` varchar(45) NOT NULL,
  `Fine_Charge` varchar(45) NOT NULL,
  `Fine_Amount` varchar(45) DEFAULT NULL,
  `S_Id` int(10) unsigned DEFAULT NULL,
  `F_Id` int(10) unsigned DEFAULT NULL,
  `Student_Name` varchar(45) DEFAULT NULL,
  `Faculty_Name` varchar(45) DEFAULT NULL,
  `Contact_No` varchar(45) NOT NULL,
  `Department` varchar(45) NOT NULL,
  PRIMARY KEY (`Return_Book_Id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `return_book`
--

/*!40000 ALTER TABLE `return_book` DISABLE KEYS */;
INSERT INTO `return_book` (`Return_Book_Id`,`Issue_Book_Id`,`Book_Id_1`,`Book_Id_2`,`Book_Id_3`,`Reference_No_1`,`Reference_No_2`,`Reference_No_3`,`Book_Name_1`,`Book_Name_2`,`Book_Name_3`,`Book_Language_1`,`Book_Language_2`,`Book_Language_3`,`I_B_Quantity_1`,`I_B_Quantity_2`,`I_B_Quantity_3`,`L_B_Quantity_1`,`L_B_Quantity_2`,`L_B_Quantity_3`,`R_B_Quantity_1`,`R_B_Quantity_2`,`R_B_Quantity_3`,`T_B_Quantity_1`,`T_B_Quantity_2`,`T_B_Quantity_3`,`Issue_Date`,`Return_Date`,`C_Return_Date`,`Over_Date`,`Fine_Charge`,`Fine_Amount`,`S_Id`,`F_Id`,`Student_Name`,`Faculty_Name`,`Contact_No`,`Department`) VALUES 
 (1,1,1,2,3,'4001','4002','4003','Java Technology','Sql Developer','C++','Mca','Mca','Mca','1','1','1','899','699','999','1','1','1','900','700','1000','02/08/2015','16/08/2015','28/08/2015','12','Yes','120',1,0,'Neha Agrawal','0','9945663423','MCA'),
 (2,3,2,3,4,'4002','4003','4004','Sql Developer','C++','Basic Engineering Mathematics','Mca','Mca','BE/B.Tech','1','1','1','699','999','499','1','1','1','700','1000','500','1/12/2015','15/12/2015','20/12/2015','5','Yes','50',2,0,'priyanka vishwakarma','0','8962114708','MCA'),
 (3,2,1,2,0,'4001','4002','0','Java Technology','Sql Developer','0','Mca','Mca','0','1','1','0','998','699','0','1','1','1','700','1000','500','01/11/2015','15/11/2015','29/11/2015','14','Yes','140',0,1,'0','Priyanka Vyas','9994445623','MCA');
/*!40000 ALTER TABLE `return_book` ENABLE KEYS */;


--
-- Definition of table `student`
--

DROP TABLE IF EXISTS `student`;
CREATE TABLE `student` (
  `S_Id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `Student_Name` varchar(45) NOT NULL,
  `Fathers_Name` varchar(45) NOT NULL,
  `Mothers_Name` varchar(45) NOT NULL,
  `Date_of_birth` varchar(45) NOT NULL,
  `Gender` varchar(45) NOT NULL,
  `Contact_No` varchar(45) NOT NULL,
  `Department` varchar(45) NOT NULL,
  `Roll_No` varchar(45) NOT NULL,
  `Session` varchar(45) NOT NULL,
  `Semester` varchar(45) NOT NULL,
  `City` varchar(45) NOT NULL,
  `Address` varchar(45) NOT NULL,
  PRIMARY KEY (`S_Id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `student`
--

/*!40000 ALTER TABLE `student` DISABLE KEYS */;
INSERT INTO `student` (`S_Id`,`Student_Name`,`Fathers_Name`,`Mothers_Name`,`Date_of_birth`,`Gender`,`Contact_No`,`Department`,`Roll_No`,`Session`,`Semester`,`City`,`Address`) VALUES 
 (1,'Neha Agrawal','Sunil Agrawal','Sunita Agrawal','09/07/1993','Female','9945663423','MCA','CA000101','2011-2012','I','Raipur','Bareli station road'),
 (2,'priyanka vishwakarma','arjun vishwakarma','uma vishwakarma','07/05/1990','Female','8962114708','MCA','2','2014-2015','I','jabalpur','bhantalaiya');
/*!40000 ALTER TABLE `student` ENABLE KEYS */;




/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
