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
public class Student {
  int S_Id;
  String Student_Name;
  String Fathers_Name;
  String Mothers_Name;
  String Date_of_birth;
  String Gender;
  String Contact_No;
  String Department;
  String Roll_No;
  String Session;
  String Semester;
  String City;
  String Address;

    public Student(int S_Id, String Student_Name, String Fathers_Name, String Mothers_Name, String Date_of_birth, String Gender, String Contact_No, String Department, String Roll_No, String Session, String Semester, String City, String Address) {
        this.S_Id = S_Id;
        this.Student_Name = Student_Name;
        this.Fathers_Name = Fathers_Name;
        this.Mothers_Name = Mothers_Name;
        this.Date_of_birth = Date_of_birth;
        this.Gender = Gender;
        this.Contact_No = Contact_No;
        this.Department = Department;
        this.Roll_No = Roll_No;
        this.Session = Session;
        this.Semester = Semester;
        this.City = City;
        this.Address = Address;
    }

    Student() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public int getS_Id() {
        return S_Id;
    }

    public String getStudent_Name() {
        return Student_Name;
    }

    public String getFathers_Name() {
        return Fathers_Name;
    }

    public String getMothers_Name() {
        return Mothers_Name;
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

    public String getDepartment() {
        return Department;
    }

    public String getRoll_No() {
        return Roll_No;
    }

    public String getSession() {
        return Session;
    }

    public String getSemester() {
        return Semester;
    }

    public String getCity() {
        return City;
    }

    public String getAddress() {
        return Address;
    }

    public void setS_Id(int S_Id) {
        this.S_Id = S_Id;
    }

    public void setStudent_Name(String Student_Name) {
        this.Student_Name = Student_Name;
    }

    public void setFathers_Name(String Fathers_Name) {
        this.Fathers_Name = Fathers_Name;
    }

    public void setMothers_Name(String Mothers_Name) {
        this.Mothers_Name = Mothers_Name;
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

    public void setDepartment(String Department) {
        this.Department = Department;
    }

    public void setRoll_No(String Roll_No) {
        this.Roll_No = Roll_No;
    }

    public void setSession(String Session) {
        this.Session = Session;
    }

    public void setSemester(String Semester) {
        this.Semester = Semester;
    }

    public void setCity(String City) {
        this.City = City;
    }

    public void setAddress(String Address) {
        this.Address = Address;
    }
  
}
