package method.ex;

public class MethodEx2Ref {
    public static void main(String[] args) {
        hello("hello world!", 3);
        hello("hello world!", 5);
        hello("hello world!", 7);
    }

    public static void hello(String message, int count) {
        for(int i = 0; i < count; i++) {
            System.out.println(message);
        }
    }
}
