import java.sql.SQLOutput;
import java.util.Scanner;

public class lesson2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student studentNursultan = new Student();
        studentNursultan.name = "Nursultan";
        studentNursultan.age = "13";
        studentNursultan.group = "SE-2603";

        System.out.println(studentNursultan.name);

        Student studentTilekshy = new Student("Tilekshy", "111", "70");
        System.out.println(studentTilekshy.name);
        studentNursultan.toStudy();

        My_own_topic school1 = new My_own_topic("567", 5, true, "789" );
        System.out.println(school1.room);
        school1.setTeacher("123");
        ///System.out.println(school1.getTeacher());

    }
}

