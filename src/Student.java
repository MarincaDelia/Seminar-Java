import java.util.Objects;

public class Student {
    String name;
    int grade;
    public Student(String name, int grade)
    {
        this.name=name;
        this.grade=grade;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grade=" + grade +
                '}';
    }

    @Override
    public boolean equals(Object o)
    {
        if(this==o)
        {
            return true;
        }
        if(!(o instanceof Student))
        {
            return false;
        }
        Student student=(Student) o;
        return grade==student.grade && Objects.equals(name,student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, grade);
    }
}
