package org.example;

public class ExceptionDemo {

    public static void main(String[] args){
        
        int num = 0;
        
        System.out.println("Entering the number :" +num) ;
        
        int div ;
        try{
            div= 100 % num ;
            System.out.println("Dividing the number :" +div) ;
        } catch (ArithmeticException e) {
            System.out.println("Invalid Data") ;
        }

       // System.out.println("Dividing the number :" +div) ;

    }
}
