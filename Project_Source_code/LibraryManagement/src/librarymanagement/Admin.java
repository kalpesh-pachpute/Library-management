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
public class Admin {
    int Admin_Id;
    String F_Name;
    String L_Name;
    String Date_of_birth;
    String Gender;
    String Contact_No;
    String Email_Id;
    String Password;
    String R_Password;
    String City;
    String Address;

    public Admin(int Admin_Id, String F_Name, String L_Name, String Date_of_birth, String Gender, String Contact_No, String Email_Id, String Password, String R_Password, String City, String Address) {
        this.Admin_Id = Admin_Id;
        this.F_Name = F_Name;
        this.L_Name = L_Name;
        this.Date_of_birth = Date_of_birth;
        this.Gender = Gender;
        this.Contact_No = Contact_No;
        this.Email_Id = Email_Id;
        this.Password = Password;
        this.R_Password = R_Password;
        this.City = City;
        this.Address = Address;
    }
Admin(){}
    public int getAdmin_Id() {
        return Admin_Id;
    }

    public String getF_Name() {
        return F_Name;
    }

    public String getL_Name() {
        return L_Name;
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

    public String getEmail_Id() {
        return Email_Id;
    }

    public String getPassword() {
        return Password;
    }

    public String getR_Password() {
        return R_Password;
    }

    public String getCity() {
        return City;
    }

    public String getAddress() {
        return Address;
    }

    public void setAdmin_Id(int Admin_Id) {
        this.Admin_Id = Admin_Id;
    }

    public void setF_Name(String F_Name) {
        this.F_Name = F_Name;
    }

    public void setL_Name(String L_Name) {
        this.L_Name = L_Name;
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

    public void setEmail_Id(String Email_Id) {
        this.Email_Id = Email_Id;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public void setR_Password(String R_Password) {
        this.R_Password = R_Password;
    }

    public void setCity(String City) {
        this.City = City;
    }

    public void setAddress(String Address) {
        this.Address = Address;
    }

   
}
