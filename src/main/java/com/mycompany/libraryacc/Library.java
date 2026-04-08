/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libraryacc;

/**
 *
 * @author lab_services_student
 */
  import java.util.Scanner;

public class Library {
    
     // instance variables
    private String accountHolder;
    private String membershipType;

    private int borrowedBooks;
    private int returnedBooks;

    private double fineAmount; //how much do you owe
    private double finePaid; //how much do you want to pay based on what you owe

    //static varibale
    public static final double DEFAULT_FINE = 100.0;

    // Getter and Setter for accountHolder
    public String getAccountHolder() {
        return accountHolder;
       
    }

    public void setAccountHolder(String holderName) {
        accountHolder = holderName;
    }
   
    public boolean checkAccountHolderStatus(){   // make sure method is a boolean
    return accountHolder.contains("*")&& accountHolder.length()>=6 ;
   
    }
           
           
           
           
    // Getter and Setter for membershipType
    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String type) {
        membershipType = type;
    }

    // Getter and Setter for borrowedBooks
    public int getBorrowedBooks() {
       
         if(borrowedBooks <= 0){
        System.out.println("0 books are currently borrowed");
        }
        return borrowedBooks;
       
       
    }

    public void setBorrowedBooks(int booksBorrowed) {
        borrowedBooks = booksBorrowed;
       
        if (booksBorrowed <= 1){
        System.out.println("You must borrow atleast 1 book");
        }
       
        if (booksBorrowed >= 15){
        System.out.println("You cannot borrow 15 book at a time");
        borrowedBooks = 15;
        }
    }

    // Getter and Setter for returnedBooks for getting
    public int getReturnedBooks() {
        return returnedBooks;
    }

    public void setReturnedBooks(int booksReturned) {
        returnedBooks = booksReturned;
    }

    // Getter for fineAmount
    public double getFineAmountToPay() {
        return fineAmount;
    }

    //calculate fine amount
    public void calculateFineAmount() {
        int unreturnedBooks = borrowedBooks - returnedBooks;
        fineAmount = unreturnedBooks * DEFAULT_FINE;

        System.out.println("Your fine is: R" + fineAmount);
    }

    //calulate fine amount user wants to pay
    public void payFine(double finePaid) {
      if(finePaid < 0){
      System.out.println("Balance is too low");
      finePaid = 0;
      } else
         
       if (finePaid > fineAmount/2){
       System.out.println("Balance amount to small, you need to pay at least half");
       }
       else{
        fineAmount = fineAmount - finePaid;
        System.out.println("Remaining fine: R" + fineAmount);}
    }

      public boolean checkAccountHolderMembership(String membershipType){
           boolean upperC = false; // set to fale so that when we find a caplock we can set to true
           boolean lowerC = false;
           boolean digit = false;
        for(int lcv = 0;lcv <= membershipType.length(); lcv++ ){   // put in main method for error to disappear the whole code
      // step3: use lcv as tracker that tracks the index of the string
        char ch = membershipType.charAt(lcv);
    // step4 use the if statments to check for the char at the lcv index
        if(Character.isUpperCase(ch)){
             upperC = true; }
   
        if(Character.isLowerCase(ch)){
              lowerC = true;}
   
          if(Character.isDigit(ch)){
               digit = true;}
           }  
    // for special characters you will have to use the else statements
    return upperC && lowerC && digit;
}
    public static void main(String[] args) {
        Library account1 = new Library();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter account holder name: ");
        String accountHolder = scanner.nextLine();
        account1.setAccountHolder(accountHolder);
        if(account1.checkAccountHolderStatus()){
        System.out.println("Member is a VVIP" + account1.getAccountHolder());
         }
       
        System.out.print("Enter membership type: ");
        String membershipType = scanner.nextLine();
        account1.setMembershipType(membershipType);

        System.out.print("How many books would you like to borrow: ");
        int booksToReturn = scanner.nextInt();
        account1.setBorrowedBooks(booksToReturn);

        System.out.print("Would you like to return any books? Enter 1 for yes and 2 for no");
        int choice = scanner.nextInt();

        //add switch statement for number of books to return
       
        switch(choice){
        case 1: System.out.println("Enter number of books to return");
        int booksIToReturn = scanner.nextInt();
       
        account1.setReturnedBooks(booksIToReturn);
        account1.calculateFineAmount();
       
        System.out.println("How much of the fine amount would you like to pay");
        double toPay = scanner.nextDouble();
        account1.payFine(toPay);
         break;
         
        case 2: System.out.println("Goodbye here are your account details");
         System.out.println("Account holder"+ account1.getAccountHolder()+"/n Membership type" + account1.getMembershipType()+"/n Borrowed books"+
                 account1.getBorrowedBooks()+ "\n Returned books" + account1.getReturnedBooks()+ "/n Remaining fine" + account1.getFineAmountToPay());
         break;
       
        default: System.out.println("Error user should enter 1 or 2");
       
         
        }
               
    }
}


