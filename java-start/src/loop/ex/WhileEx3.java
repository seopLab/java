package loop.ex;

public class WhileEx3 {
    public static void main(String[] args) {
        //----------------> while문 버전
//        int max = 100;
//        int count = 0;
//        int sum = 0;
//
//        while(count <= max) {
//            sum += count;
//            count++;
//        }
//        System.out.println(sum);
        //----------------->
        //for문 버전
        int max = 100;
        int sum = 0;
        for(int i = 1; i <= max; i++) {
            sum += i;
        }
        System.out.println(sum);
    }
}
