
import java.util.Scanner;



public class ForTry {
    public static void  main(String[] args){
//        String name="Anushka";
//        String my = name;
//        System.out.println("name");
//        System.out.print("name");
      //  System.out.println(my);


        // Primitiv type

//        byte age=30;
//        int phone =1234567890;
//        long phone1=4235678210L;
//        Float aa=3.15F;
//        System.out.println(phone1);


//       // { // NON-Primitive type
//       String name="Anup";
//       String sname="Anushka";
//
//       // length
//        System.out.println(name.length());
//        //concate
//        System.out.println(name + " And " +sname );
//
//        //index char
//        System.out.println(name.charAt(3));
//
//        //replace
//
//        String cc=name.replace('u','g');
//        System.out.println(cc);
//
//        //substring
//
//        String AA="My name is anushka";
//        System.out.println(AA.substring(1,7));
//    }


        //Array

//        int age=30;
//        int []marks={41,12,53,34,67};
//        System.out.println(marks[0]);
//
//        //length
//        System.out.println(marks.length);
//
//        //sort
//        System.out.println(marks[0]);
//        Arrays.sort(marks);
//        System.out.println(marks[0]);



//        int [] marks =new int[4];
//        marks[0] =95;
//        marks[1] =98;
//        marks[3] =99;
//
////        System.out.println(marks[1]);
////
////        System.out.println(marks.length);
//        System.out.println(marks[0]);
//        Arrays.sort(marks);
//        System.out.println(marks[0]);


// 2d array

//        int [][] finalMarks ={{23,54,654} ,{34,12,76}};
//        System.out.println(finalMarks[1][2]);



//        //implicit casting
//
//        int pp=100;
//        double fp=pp+18.45;
//        System.out.println(fp);
//
//        //explicit casting
//
//        int ppp=100;
//        int ffp =ppp+ (int)18.45;
//        System.out.println(ffp);


        //constants=use final for constant

//       final float PI=3.14F;
//        System.out.println(PI);


        //operators

        //Arthmatic Operators(+,-.*,/,%)

//assiment operation(=)
        // uninary operation(++,--)

        //math class
        //System.out.println(Math.min(7,99));

        //random
        //System.out.println((int)(Math.random()*100));



        //use scanner for the input
//        Scanner my =new Scanner(System.in);
//        System.out.println("input your age :");
//        String age = my.nextLine();
//        System.out.println(age);


        //comparison operators
        // a==b,a!=b,a<b,a>b,a<=b,a>=b



        // conditional statements

//        Scanner ssc=new Scanner(System.in);
//        System.out.println("input your record");
//        boolean issunup=ssc.nextBoolean();
//
//        if(issunup==true)
//            System.out.println("is a day ");
//        else
//            System.out.println("is a night");



//        int age=3;
//        if(age>18)
//            System.out.println("can vote");
//        else
//            System.out.println("can not vote");


        //logical operators
        //&& ,||


        //conditional statements -if else

//        Scanner amount =new Scanner(System.in);
//        System.out.println("enter your total amount");
//
//        int ru=amount.nextInt();
//if(ru<10){
//    System.out.println("cannot buy anything");
//    System.out.println("get more cash");
//}
//       else if( ru>10 && ru<50){
//            System.out.println("you can purchess one thing in that rupess");
//        }
//       else{
//    System.out.println("can get both");
//       }


        //conditional  statement --switch
//
//        Scanner days =new Scanner(System.in);
//        System.out.println("enter the case");
//        int day =days.nextInt();
//
//        switch (day){
//            case 1 :
//                System.out.println("monday");
//                break;
//
//            case 2:
//                System.out.println("tuesday");
//                break;
//
//            default:
//                System.out.println("wed-sun");
//        }
//


        //for loop
   Scanner  value=new Scanner(System.in);
        System.out.println("enter the number");
        int n=value.nextInt();
        for(int i=n;i>0;i--){
            System.out.println(i);
        }
  }

}

