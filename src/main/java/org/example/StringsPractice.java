package org.example;

import java.util.Arrays;

public class StringsPractice {

    public static void main(String[] args) {
     String s="Welcome";
     s.length();
     s.toUpperCase();
     System.out.println(s.length());
     System.out.println("Welcome".length());
     System.out.println(s.toUpperCase()); // and uppercase

     String s1="Welcome";
     String s2="to Java ";
     String s3= "Automation" ;
        System.out.println(s1+s2);
        System.out.println(s1+s2+s3);
     s1.concat(s2);
     s1.concat(s2).concat(s3);
     System.out.println(s1.concat(s2));
     System.out.println(s1.concat(s2).concat(s3)) ;
     System.out.println(s1.concat(s2+s3));
     System.out.println(("Welcome" + "to Java"));
     System.out.println("Welcome" .concat("to Java"));

     System.out.println(s1==s2) ;
     System.out.println(s1.equals(s)) ;
     System.out.println(s.equals("Welcome")) ;
     System.out.println(s.equalsIgnoreCase(s1));

     String S ="   Selenium   ";
     System.out.println("Before Triming :" +S.length() );

     S.trim();
     System.out.println("After Triming :" +S.trim().length());

     s.charAt(3) ;
     System.out.println("Counting the index :" +s.charAt(3));
     System.out.println(s.contains("wel")) ;
     System.out.println(s.contains("come")) ;
     System.out.println(s.contains("Wel")) ;
     System.out.println(s.concat("wel")) ;

     String a = "Welcome to Selenium Java Selenium Python" ;
     System.out.println(a.replace('e','X' ));
     System.out.println(a.replace("Selenium" , "Playwright"));
     System.out.println(s.substring(1,6)) ;

     // splitting based on delimeter
    String  g= "xyz@gmail.com" ;
    String h[] = g.split("@") ;
    System.out.println(Arrays.toString(h));
    System.out.println(h[0]) ;
     System.out.println(h[1]) ;

     String amount = "$15 ,6,8";
     System.out.println(amount.replace("$" , "").replace("," ,""));
    }
}
