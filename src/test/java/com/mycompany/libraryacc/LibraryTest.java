/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.libraryacc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
public class LibraryTest {
    

@Test
    public void testChechAccountHolderStausMethod(){
    // Step1 create the object and import the class
    Library acc1 = new Library();
   
    // step 2 add input
    acc1.setAccountHolder("Sophia*");
   
    // step3 expected
    boolean expected = true;
   
    // step4 actual
    boolean actualValue = acc1.checkAccountHolderStatus();
   
     //step5 compare using assEquals
     Assertions.assertEquals(expected,actualValue);
     
    }
    @Test
    public void testChechAccountHolderStausMethod_notVaild(){
    // Step1 create the object and import the class
    Library acc1 = new Library();
   
    // step 2 add input
    acc1.setAccountHolder("Sophia");
   
    // step3 expected
    boolean expected = false; // here we are returning a boolean if it was a string being returned
    // you will write what is expected "" and the actual which will be the variable name
   
    // step4 actual
    boolean actualValue = acc1.checkAccountHolderStatus();
   
     //step5 compare using assEquals
     Assertions.assertEquals(expected,actualValue);
     
}
    @Test
    public void testChechAccountHolderStausMethod_True(){
    // Step1 create the object and import the class
    Library acc1 = new Library();
   
    // step 2 add input
    acc1.setAccountHolder("Sophia*");
 
     //step3 expected true
     Assertions.assertTrue(acc1.checkAccountHolderStatus());
     
}
   @Test
    public void testChechAccountHolderStausMethod_False(){
    // Step1 create the object and import the class
    Library acc1 = new Library();
   
    // step 2 add input
    acc1.setAccountHolder("Sophia");
 
     //step3 expected false
     Assertions.assertFalse(acc1.checkAccountHolderStatus());
 }
    @Test
    public void TestCheckAccountHolderMembership (){
    // Step1 create the object and import the class
    Library acc1 = new Library();
   
    // step 2 add input
    acc1.setMembershipType("Staff");
   
    // step4 actual
   Assertions.assertTrue(acc1.checkAccountHolderMembership ());
   
   
   
   
}
}
    
}
