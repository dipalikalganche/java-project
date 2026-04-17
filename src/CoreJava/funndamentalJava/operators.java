package CoreJava.funndamentalJava;

public class operators {
    public static void main(String[] args) {
//        int solvedThisWeek =25;
//        int solvedLastWeek=15;
//
//        int total =solvedThisWeek + solvedLastWeek;
//       int difference = solvedThisWeek - solvedLastWeek;
//       int projected = solvedThisWeek * 4;
//       int average = solvedThisWeek / 7;
//       int remainder = solvedThisWeek % 7;
//
//       System.out.println(total);
//        System.out.println(difference);
//        System.out.println(projected);
//        System.out.println(average);
//        System.out.println(remainder);

        //Unary Operators
        int activeUsers =100;
        int  prefix = ++activeUsers;
        //first activeuser incremenet then copy that value into prefix
        // so prefix value is 101

        int postfix = activeUsers++;
        //firstly use the value which is 101 and then increase the value
        // to activeusers become 102 now

        System.out.println(prefix);//101
        System.out.println(postfix);//101
        System.out.println(activeUsers);//102
        
    }
}




