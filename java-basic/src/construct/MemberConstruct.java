package construct;

public class MemberConstruct {
    String name;
    int age;
    int grade;

    //추가
    MemberConstruct(String name, int age) {
        this(name, age, 50); //변경
//        this.name = name;
//        this.age = age;
//        this.grade = 50;
    }

    MemberConstruct(String name, int age, int grade) { //생성자 이름은 클래스 이름과 동일하게 만들어야함
        System.out.println("생성자 호출 name: " + name + " 나이: " + age + " 성적: " + grade);
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
}
