package loop;

public class Continue1 {
    public static void main(String[] args) {
        int i = 1;

        while(i <= 5) {
            if(i == 3) {
                i++;
                continue; //일단 밑의 줄 무시하고 다시 while문 실행
            }
            System.out.println(i);
            i++;
        }
    }
}
