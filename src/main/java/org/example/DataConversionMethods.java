package org.example;

public class DataConversionMethods {

    public static void main(String[] args) {

        //string to int
        String s = "10";
        String t = "20";
        System.out.println(Integer.parseInt(s) + Integer.parseInt(t));

        //string to double
        String s1 = "10.5";
        String t1 = "20.6";
        System.out.println(Double.parseDouble(s1) + Double.parseDouble(t1));

        //string to boolean
        String q= "welcome" ;
        System.out.println(Boolean.parseBoolean(q)) ;

        // int ,double, boolean,char  -----> String

        int a= 10;
        double d =5.6f;
        boolean c = false ;
        char n ='o' ;
String m = String.valueOf(a);
        System.out.println(String.valueOf(m));
        System.out.println(String.valueOf(d));
        System.out.println(String.valueOf(c));
        System.out.println(String.valueOf(n));
    }
}
