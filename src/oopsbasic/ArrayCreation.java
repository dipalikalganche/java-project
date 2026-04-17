package oopsbasic;

public class ArrayCreation {
    public static void main(String[] args) {
//            int nums []={3,7,2,4};
//            nums[1]=6;
//            System.out.println(nums[1]);

        int num[] = new int[4];
        num[0] = 4;
        num[1] = 8;
        num[2] = 3;
        num[3] = 9;

        for (int i = 0; i < 4; i++) {
            System.out.println(num[i]);
        }
    }
}


