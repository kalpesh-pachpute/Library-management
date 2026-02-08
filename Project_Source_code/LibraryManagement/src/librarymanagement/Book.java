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
public class Book {
    
    int Book_Id;
    String Reference_No;
    String Book_Name;
    String Author_Name;
    String Book_Category;
    String Book_Language;
    String Edition_No;
    String Publisher_Name;
    String Y_of_publication;
    String T_Quantity;
    String Book_Price;
    String Description;

    public Book(int Book_Id,String Reference_No, String Book_Name, String Author_Name, String Book_Category, String Book_Language, String Edition_No, String Publisher_Name, String Y_of_publication, String T_Quantity,String Book_Price, String Description) {
        this.Book_Id = Book_Id;
        this.Reference_No = Reference_No;
        this.Book_Name = Book_Name;
        this.Author_Name = Author_Name;
        this.Book_Category = Book_Category;
        this.Book_Language = Book_Language;
        this.Edition_No = Edition_No;
        this.Publisher_Name = Publisher_Name;
        this.Y_of_publication = Y_of_publication;
        this.Book_Price = Book_Price;
        this.T_Quantity = T_Quantity;
        this.Description = Description;
    }

   
    Book(){}

    public int getBook_Id() {
        return Book_Id;
    }

    public String getReference_No() {
        return Reference_No;
    }

    public String getBook_Name() {
        return Book_Name;
    }

    public String getAuthor_Name() {
        return Author_Name;
    }

    public String getBook_Category() {
        return Book_Category;
    }

    public String getBook_Language() {
        return Book_Language;
    }

    public String getEdition_No() {
        return Edition_No;
    }

    public String getPublisher_Name() {
        return Publisher_Name;
    }

    public String getY_of_publication() {
        return Y_of_publication;
    }

    public String getBook_Price() {
        return Book_Price;
    }

    public String getT_Quantity() {
        return T_Quantity;
    }

    public String getDescription() {
        return Description;
    }

    public void setBook_Id(int Book_Id) {
        this.Book_Id = Book_Id;
    }

    public void setReference_No(String Reference_No) {
        this.Reference_No = Reference_No;
    }

    public void setBook_Name(String Book_Name) {
        this.Book_Name = Book_Name;
    }

    public void setAuthor_Name(String Author_Name) {
        this.Author_Name = Author_Name;
    }

    public void setBook_Category(String Book_Category) {
        this.Book_Category = Book_Category;
    }

    public void setBook_Language(String Book_Language) {
        this.Book_Language = Book_Language;
    }

    public void setEdition_No(String Edition_No) {
        this.Edition_No = Edition_No;
    }

    public void setPublisher_Name(String Publisher_Name) {
        this.Publisher_Name = Publisher_Name;
    }

    public void setY_of_publication(String Y_of_publication) {
        this.Y_of_publication = Y_of_publication;
    }

    public void setBook_Price(String Book_Price) {
        this.Book_Price = Book_Price;
    }

    public void setT_Quantity(String T_Quantity) {
        this.T_Quantity = T_Quantity;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }
    
    
}
