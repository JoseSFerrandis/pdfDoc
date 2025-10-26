public class Students {
    private String name;
    private String course;
    private double grade;

    public Students(String name, String course, double grade) {
        this.name = name;
        this.course = course;
        this.grade = grade;
    }
    public String getName(){
        return name;
    }
    public String getCourse(){
        return course;
    }
    public double getGrade(){
        return grade;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setCourse(String course){
        this.course = course;
    }
    public void setGrade(double grade){
        this.grade = grade;
    }

    @Override
    public String toString(){
        return "Name: " + name +"\n" + "Course: " + course +"\n"+ "Grade: " + grade+"\n";
    }
}
