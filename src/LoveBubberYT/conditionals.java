package LoveBubberYT;

// nested else if ladder example practice

public class conditionals {
    public static void main(String[] args) {
//        boolean hasSubscription =true;
//        int solvedProblems = 200;
//        if(hasSubscription){
//            if(solvedProblems>= 200){
//                System.out.println("Unlock Advanced Sheet");
//            }
//            else{
//                System.out.println("practice More Problems");
//            }
//        }else{
//            System.out.println("Upgrade to problems");
//        }

        int age =12;
        char gender ='M';

        if(gender=='M'){
            System.out.println("You are a male");
            if(age > 18){
                System.out.println("You are not  male and age > 18");
            }
            else{
                System.out.println("You are male and age <=18");
            }
        }
        else{
            System.out.println("You are not a male");
            if (age > 18) {
                System.out.println("You are male and age >18");
            }
            else{
                System.out.println("You are male and age <=18");
            }
        }
    }
}
