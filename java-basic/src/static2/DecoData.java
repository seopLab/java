package static2;

public class DecoData {
    private int instanceValue;
    private static int staticValue;

    public static void staticCall() {
//        instanceValue++; //인스턴스 변수 접근, compile error -> static은 클래스 소속, 인스턴스 변수는 생성해야 접근 가능
//        instanceMethod(); //인스턴스 메서드 접근, compile error

        staticValue++; //정적 변수 접근
        staticMethod(); //정적 메서드 접근
    }
    public void instanceCall() {
        instanceValue++; //인스턴스 변수 접근
        instanceMethod(); //인스턴스 메서드 접근

        DecoData.staticValue++;
        DecoData.staticMethod();
    }
    private void instanceMethod() {
        System.out.println("instanceValue = " + instanceValue);
    }
    private static void staticMethod() {
        System.out.println("staticValue = " + staticValue);
    }
}
