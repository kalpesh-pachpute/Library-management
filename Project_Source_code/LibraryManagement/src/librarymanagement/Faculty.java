/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package librarymanagement;

/**
 *
 * @author Prakash
 */
public class Faculty {
    int F_Id;
    String Faculty_Name;
    String Date_of_birth;
    String Gender;
    String Contact_No;
    String Designation;
    String Department;
    String Email_Id;
    String City;
    String Address;

    public Faculty(int F_Id, String Faculty_Name, String Date_of_birth, String Gender, String Contact_No, String Designation, String Department, String Email_Id, String City, String Address) {
        this.F_Id = F_Id;
        this.Faculty_Name = Faculty_Name;
        this.Date_of_birth = Date_of_birth;
        this.Gender = Gender;
        this.Contact_No = Contact_No;
        this.Designation = Designation;
        this.Department = Department;
        this.Email_Id = Email_Id;
        this.City = City;
        this.Address = Address;
    }
   Faculty(){}
    public int getF_Id() {
        return F_Id;
    }

    public String getFaculty_Name() {
        return Faculty_Name;
    }

    public String getDate_of_birth() {
        return Date_of_birth;
    }

    public String getGender() {
        return Gender;
    }

    public String getContact_No() {
        return Contact_No;
    }

    public String getDesignation() {
        return Designation;
    }

    public String getDepartment() {
        return Department;
    }

    public String getEmail_Id() {
        return Email_Id;
    }

    public String getCity() {
        return City;
    }

    public String getAddress() {
        return Address;
    }

    public void setF_Id(int F_Id) {
        this.F_Id = F_Id;
    }

    public void setFaculty_Name(String Faculty_Name) {
        this.Faculty_Name = Faculty_Name;
    }

    public void setDate_of_birth(String Date_of_birth) {
        this.Date_of_birth = Date_of_birth;
    }

    public void setGender(String Gender) {
        this.Gender = Gender;
    }

    public void setContact_No(String Contact_No) {
        this.Contact_No = Contact_No;
    }

    public void setDesignation(String Designation) {
        this.Designation = Designation;
    }

    public void setDepartment(String Department) {
        this.Department = Department;
    }

    public void setEmail_Id(String Email_Id) {
        this.Email_Id = Email_Id;
    }

    public void setCity(String City) {
        this.City = City;
    }

    public void setAddress(String Address) {
        this.Address = Address;
    }

    
}
