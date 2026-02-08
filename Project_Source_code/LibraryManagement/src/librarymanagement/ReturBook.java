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
public class ReturBook {
int Return_Book_Id;
int Issue_Book_Id;
    int Book_Id_1;
    int Book_Id_2;
    int Book_Id_3;
    String Reference_No_1;
    String Reference_No_2;
    String Reference_No_3;
    String Book_Name_1;
    String Book_Name_2;
    String Book_Name_3;
    String Book_Language_1;
    String Book_Language_2;
    String Book_Language_3;
    String I_B_Quantity_1;
    String I_B_Quantity_2;
    String I_B_Quantity_3;
    String L_B_Quantity_1;
    String L_B_Quantity_2;
    String L_B_Quantity_3;
    String R_B_Quantity_1;
    String R_B_Quantity_2;
    String R_B_Quantity_3;
    String T_B_Quantity_1;
    String T_B_Quantity_2;
    String T_B_Quantity_3;
    String Issue_Date;
    String Return_Date;
    String C_Return_Date;
    String Over_Date;
    String Fine_Charge;
    String Fine_Amount;
    int S_Id;
    int F_Id;
    String Student_Name;
    String Faculty_Name;
    String Contact_No;
    String Department;
ReturBook(){}

    public ReturBook(int Return_Book_Id, int Issue_Book_Id, int Book_Id_1, int Book_Id_2, int Book_Id_3, String Reference_No_1, String Reference_No_2, String Reference_No_3, String Book_Name_1, String Book_Name_2, String Book_Name_3, String Book_Language_1, String Book_Language_2, String Book_Language_3, String I_B_Quantity_1, String I_B_Quantity_2, String I_B_Quantity_3, String L_B_Quantity_1, String L_B_Quantity_2, String L_B_Quantity_3, String R_B_Quantity_1, String R_B_Quantity_2, String R_B_Quantity_3, String T_B_Quantity_1, String T_B_Quantity_2, String T_B_Quantity_3, String Issue_Date, String Return_Date, String C_Return_Date, String Over_Date, String Fine_Charge, String Fine_Amount, int S_Id, int F_Id, String Student_Name, String Faculty_Name, String Contact_No, String Department) {
        this.Return_Book_Id = Return_Book_Id;
        this.Issue_Book_Id = Issue_Book_Id;
        this.Book_Id_1 = Book_Id_1;
        this.Book_Id_2 = Book_Id_2;
        this.Book_Id_3 = Book_Id_3;
        this.Reference_No_1 = Reference_No_1;
        this.Reference_No_2 = Reference_No_2;
        this.Reference_No_3 = Reference_No_3;
        this.Book_Name_1 = Book_Name_1;
        this.Book_Name_2 = Book_Name_2;
        this.Book_Name_3 = Book_Name_3;
        this.Book_Language_1 = Book_Language_1;
        this.Book_Language_2 = Book_Language_2;
        this.Book_Language_3 = Book_Language_3;
        this.I_B_Quantity_1 = I_B_Quantity_1;
        this.I_B_Quantity_2 = I_B_Quantity_2;
        this.I_B_Quantity_3 = I_B_Quantity_3;
        this.L_B_Quantity_1 = L_B_Quantity_1;
        this.L_B_Quantity_2 = L_B_Quantity_2;
        this.L_B_Quantity_3 = L_B_Quantity_3;
        this.R_B_Quantity_1 = R_B_Quantity_1;
        this.R_B_Quantity_2 = R_B_Quantity_2;
        this.R_B_Quantity_3 = R_B_Quantity_3;
        this.T_B_Quantity_1 = T_B_Quantity_1;
        this.T_B_Quantity_2 = T_B_Quantity_2;
        this.T_B_Quantity_3 = T_B_Quantity_3;
        this.Issue_Date = Issue_Date;
        this.Return_Date = Return_Date;
        this.C_Return_Date = C_Return_Date;
        this.Over_Date = Over_Date;
        this.Fine_Charge = Fine_Charge;
        this.Fine_Amount = Fine_Amount;
        this.S_Id = S_Id;
        this.F_Id = F_Id;
        this.Student_Name = Student_Name;
        this.Faculty_Name = Faculty_Name;
        this.Contact_No = Contact_No;
        this.Department = Department;
    }

//    public ReturBook() {
//        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
//    }

    public int getReturn_Book_Id() {
        return Return_Book_Id;
    }

    public int getIssue_Book_Id() {
        return Issue_Book_Id;
    }

    public int getBook_Id_1() {
        return Book_Id_1;
    }

    public int getBook_Id_2() {
        return Book_Id_2;
    }

    public int getBook_Id_3() {
        return Book_Id_3;
    }

    public String getReference_No_1() {
        return Reference_No_1;
    }

    public String getReference_No_2() {
        return Reference_No_2;
    }

    public String getReference_No_3() {
        return Reference_No_3;
    }

    public String getBook_Name_1() {
        return Book_Name_1;
    }

    public String getBook_Name_2() {
        return Book_Name_2;
    }

    public String getBook_Name_3() {
        return Book_Name_3;
    }

    public String getBook_Language_1() {
        return Book_Language_1;
    }

    public String getBook_Language_2() {
        return Book_Language_2;
    }

    public String getBook_Language_3() {
        return Book_Language_3;
    }

    public String getI_B_Quantity_1() {
        return I_B_Quantity_1;
    }

    public String getI_B_Quantity_2() {
        return I_B_Quantity_2;
    }

    public String getI_B_Quantity_3() {
        return I_B_Quantity_3;
    }

    public String getL_B_Quantity_1() {
        return L_B_Quantity_1;
    }

    public String getL_B_Quantity_2() {
        return L_B_Quantity_2;
    }

    public String getL_B_Quantity_3() {
        return L_B_Quantity_3;
    }

    public String getR_B_Quantity_1() {
        return R_B_Quantity_1;
    }

    public String getR_B_Quantity_2() {
        return R_B_Quantity_2;
    }

    public String getR_B_Quantity_3() {
        return R_B_Quantity_3;
    }

    public String getT_B_Quantity_1() {
        return T_B_Quantity_1;
    }

    public String getT_B_Quantity_2() {
        return T_B_Quantity_2;
    }

    public String getT_B_Quantity_3() {
        return T_B_Quantity_3;
    }

    public String getIssue_Date() {
        return Issue_Date;
    }

    public String getReturn_Date() {
        return Return_Date;
    }

    public String getC_Return_Date() {
        return C_Return_Date;
    }

    public String getOver_Date() {
        return Over_Date;
    }

    public String getFine_Charge() {
        return Fine_Charge;
    }

    public String getFine_Amount() {
        return Fine_Amount;
    }

    public int getS_Id() {
        return S_Id;
    }

    public int getF_Id() {
        return F_Id;
    }

    public String getStudent_Name() {
        return Student_Name;
    }

    public String getFaculty_Name() {
        return Faculty_Name;
    }

    public String getContact_No() {
        return Contact_No;
    }

    public String getDepartment() {
        return Department;
    }

    public void setReturn_Book_Id(int Return_Book_Id) {
        this.Return_Book_Id = Return_Book_Id;
    }

    public void setIssue_Book_Id(int Issue_Book_Id) {
        this.Issue_Book_Id = Issue_Book_Id;
    }

    public void setBook_Id_1(int Book_Id_1) {
        this.Book_Id_1 = Book_Id_1;
    }

    public void setBook_Id_2(int Book_Id_2) {
        this.Book_Id_2 = Book_Id_2;
    }

    public void setBook_Id_3(int Book_Id_3) {
        this.Book_Id_3 = Book_Id_3;
    }

    public void setReference_No_1(String Reference_No_1) {
        this.Reference_No_1 = Reference_No_1;
    }

    public void setReference_No_2(String Reference_No_2) {
        this.Reference_No_2 = Reference_No_2;
    }

    public void setReference_No_3(String Reference_No_3) {
        this.Reference_No_3 = Reference_No_3;
    }

    public void setBook_Name_1(String Book_Name_1) {
        this.Book_Name_1 = Book_Name_1;
    }

    public void setBook_Name_2(String Book_Name_2) {
        this.Book_Name_2 = Book_Name_2;
    }

    public void setBook_Name_3(String Book_Name_3) {
        this.Book_Name_3 = Book_Name_3;
    }

    public void setBook_Language_1(String Book_Language_1) {
        this.Book_Language_1 = Book_Language_1;
    }

    public void setBook_Language_2(String Book_Language_2) {
        this.Book_Language_2 = Book_Language_2;
    }

    public void setBook_Language_3(String Book_Language_3) {
        this.Book_Language_3 = Book_Language_3;
    }

    public void setI_B_Quantity_1(String I_B_Quantity_1) {
        this.I_B_Quantity_1 = I_B_Quantity_1;
    }

    public void setI_B_Quantity_2(String I_B_Quantity_2) {
        this.I_B_Quantity_2 = I_B_Quantity_2;
    }

    public void setI_B_Quantity_3(String I_B_Quantity_3) {
        this.I_B_Quantity_3 = I_B_Quantity_3;
    }

    public void setL_B_Quantity_1(String L_B_Quantity_1) {
        this.L_B_Quantity_1 = L_B_Quantity_1;
    }

    public void setL_B_Quantity_2(String L_B_Quantity_2) {
        this.L_B_Quantity_2 = L_B_Quantity_2;
    }

    public void setL_B_Quantity_3(String L_B_Quantity_3) {
        this.L_B_Quantity_3 = L_B_Quantity_3;
    }

    public void setR_B_Quantity_1(String R_B_Quantity_1) {
        this.R_B_Quantity_1 = R_B_Quantity_1;
    }

    public void setR_B_Quantity_2(String R_B_Quantity_2) {
        this.R_B_Quantity_2 = R_B_Quantity_2;
    }

    public void setR_B_Quantity_3(String R_B_Quantity_3) {
        this.R_B_Quantity_3 = R_B_Quantity_3;
    }

    public void setT_B_Quantity_1(String T_B_Quantity_1) {
        this.T_B_Quantity_1 = T_B_Quantity_1;
    }

    public void setT_B_Quantity_2(String T_B_Quantity_2) {
        this.T_B_Quantity_2 = T_B_Quantity_2;
    }

    public void setT_B_Quantity_3(String T_B_Quantity_3) {
        this.T_B_Quantity_3 = T_B_Quantity_3;
    }

    public void setIssue_Date(String Issue_Date) {
        this.Issue_Date = Issue_Date;
    }

    public void setReturn_Date(String Return_Date) {
        this.Return_Date = Return_Date;
    }

    public void setC_Return_Date(String C_Return_Date) {
        this.C_Return_Date = C_Return_Date;
    }

    public void setOver_Date(String Over_Date) {
        this.Over_Date = Over_Date;
    }

    public void setFine_Charge(String Fine_Charge) {
        this.Fine_Charge = Fine_Charge;
    }

    public void setFine_Amount(String Fine_Amount) {
        this.Fine_Amount = Fine_Amount;
    }

    public void setS_Id(int S_Id) {
        this.S_Id = S_Id;
    }

    public void setF_Id(int F_Id) {
        this.F_Id = F_Id;
    }

    public void setStudent_Name(String Student_Name) {
        this.Student_Name = Student_Name;
    }

    public void setFaculty_Name(String Faculty_Name) {
        this.Faculty_Name = Faculty_Name;
    }

    public void setContact_No(String Contact_No) {
        this.Contact_No = Contact_No;
    }

    public void setDepartment(String Department) {
        this.Department = Department;
    }

}