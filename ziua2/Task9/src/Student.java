public class Student {
    String name;
    int mark;
    Student (String name, int mark) {
        this.name = name;
        this.mark = mark;
    }
    Student (String name) {
        this.name = name;
    }
    Student(){}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", mark=" + mark +
                '}';
    }
}
