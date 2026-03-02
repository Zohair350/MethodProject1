/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.methodproject1;

/**
 *
 * @author lab_services_student
 */
public class MethodProject1 {
    public static void showCollege(){
        
        System.out.println("Emeris Ruimsig");
    
    }
    
    public static void addNumbers(int num1, int num2){
    
    System.out.println("Sum is: " + (num1+num2));
    
    }
    
    public static int multiply(int a, int b){
        return a*b ;
    
    }

    public static void main(String[] args) {
        //System.out.println("Hello World!");
        showCollege();
        addNumbers(8, 7);
        
        int results = multiply(7, 6);
        
        System.out.println("Answer is: " + results);
    }
}