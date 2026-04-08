/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.libraryacc;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class LibraryAcc {

    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter account holder name: ");
        String name = input.nextLine();

        System.out.print("Enter membership type: ");
        String membership = input.nextLine();

        BankAccount account = new BankAccount(name, membership);

        // Check membership validity
        if (account.checkAccountHolderMembership()) {
            System.out.println("Membership is VALID ");
        } else {
            System.out.println("Membership is NOT valid ");
        }

        input.close();
    }

    static class BankAccount {
        String accountHolder;
        String membershipType;

        public BankAccount(String accountHolder, String membershipType) {
            this.accountHolder = accountHolder;
            this.membershipType = membershipType;
        }

        public boolean checkAccountHolderMembership() {
            boolean hasUpperCase = false;
            boolean hasLowerCase = false;
            boolean hasDigit = false;

            // Loop through membershipType
            for (int i = 0; i < membershipType.length(); i++) {
                char ch = membershipType.charAt(i);

                if (Character.isUpperCase(ch)) {
                    hasUpperCase = true;
                } else if (Character.isLowerCase(ch)) {
                    hasLowerCase = true;
                } else if (Character.isDigit(ch)) {
                    hasDigit = true;
                }
            }

            return hasUpperCase && hasLowerCase && hasDigit;
        }
    }
       
    }

