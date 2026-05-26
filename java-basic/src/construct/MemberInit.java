package construct;

public class MemberInit {
    String name;
    int age;
    int grade;

    void initMember(String name, int age, int grade) {
        this.name = name; //this는 자신의 참조값
        this.age = age;
        this.grade = grade;
    }
}
