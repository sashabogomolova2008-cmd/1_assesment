class My_own_topic {
    private String teacher;
    private int room;
    private Boolean lesson;
    private String group;

    public My_own_topic() {
    }

    public My_own_topic(String teacher, int room, Boolean lesson, String group) {
        this.teacher = teacher;
        this.room = room;
        this.lesson = lesson;
        this.group = group;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public String getTeacher() {
        return this.teacher;
    }

    public void setLesson(Boolean lesson) {
        this.lesson = lesson;
    }

    public Boolean getLesson() {
        return this.lesson;
    }

    public void setRoom(int room) {
        this.room = room;
    }

    public int getRoom() {
        return this.room;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public String getGroup() {
        return this.group;
    }
}

