public class Student {
    String name;
    String age;
    String group;
    public Student() {

    }
    public Student(String name1, String age1, String group1) {
        name = name1;
        age = age1;
        group = group1;
    }

    ///public Student(String name, String age, String group) {
        ///this.name = name;
        ///this.age = age;
        ///this.group = group;
    ///}

    public void toStudy() {
        System.out.println("studying");
    }

}
