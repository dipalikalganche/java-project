package LoveBubberYT;

import java.util.Scanner;

//(condition ka output true aaya)? this values willl return:false value;
public class ternaryOperator {
    public static void main(String[] args) {
//        int streakDays = 35;
//                       //true? consistent will be returbn
//        String status = (streakDays >=30)? "Consistent" : "Irregular";
//        System.out.println(status);

//        int age = 10;
//        int ans = (age > 18) ? 22 : 12;
//        System.out.println("Ans: "+ans);


        //SWITCH CASES :

        System.out.println("Enter the value for day");
        Scanner sc = new Scanner (System.in);
        int day = sc.nextInt();

        switch(day){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednsday");
                break;
            default:
                System.out.println("Sunday");
        }
    }
}
