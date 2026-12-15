public class My_own_topic {
    String teacher;
    int room;
    Boolean lesson;
    String group;

    public My_own_topic() {

    }
    public My_own_topic(String teacher, int room, Boolean lesson, String group) {
        this.teacher =teacher;
        this.room =room;
        this.lesson =lesson;
        this.group =group;
    }
    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }
    ///public String getTeacher(String teacher) {
        ///return this.teacher;
    ///}
}
