package loop.ex;

public class WhileEx2 {
    public static void main(String[] args) {
        // ------------> while문
//        int num = 0;
//        int count = 1;
//
//        while(count <= 10) {
//            num += 2;
//            System.out.println(num);
//
//            count++;
//        }
        // <------------

        int num = 2;
        for(int count = 1; count <= 10;count++) {
            System.out.println(num);
            num += 2;
        }
    }
}
