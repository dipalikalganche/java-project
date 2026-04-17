package LoveBubberYT;

public class loops {
    public static void main(String[] args) {
        //first loop
        // initialisation=>condition=>updation=>again condition then execute accordingly
//        for (int i = 1; i <= 5; i++) {
//            System.out.println("Value of i: " + i);
//        }
//
//        //ODD NUMBER
//        for (int i = 1; i <= 20; i += 2) {
//            System.out.println(i);
//        }
        //i=1=> 1<=10 if true then print 1
        // then it will check updation statement i+=2(i=i+2=3)

        //NESTED FOR LOOP
//        for (int i = 1; i <= 4; i++) {          //rows
//            for (int j = 1; j <= 4; j++) {     //columns
//                System.out.print("* ");
//            }
//            System.out.println(); //move to nextline
        // i =1
        //1<=3=>T
        //j=1;
        //1<=3=>T

//        for (int i = 1; i <= 3; i++) {
//            for (int j = 1; j <= 3; j++) {
//                System.out.println("i= " + i + "j=" + j);
//            }
//        }
//
//        for (int i = 1; i <= 10; i++) {
//            if (i == 10) {
//                break;
//            }
//            System.out.println(i);
//        }

//        for(int i=1; i<=10; i++){
//            if(i==1 || i==2 || i==3){
//                continue; //to skip iteration entirely
//            }
//            System.out.println(i);
//        }

   //WHILE LOOP
//   int i =1; //initilisation
//   while(i<=10){//condition
//       //process
//       System.out.println("DIPA");
//       //updation
//       i++;
//   }
//        int i = 1;
//        while(i <= 2) {
//            int j = 1;
//            while(j <= 3) {
//                System.out.println("i=" + i + ", j=" + j);
//                j++;   //  increment inner loop variable
//            }
//            i++;   //  increment outer loop variable
//        }
        int i=1;
       do{
           System.out.println(i);
           i++;
       }while(i<=5);

    }
}



