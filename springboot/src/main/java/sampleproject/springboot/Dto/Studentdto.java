package sampleproject.springboot.Dto;

public class Studentdto {
    private Integer student_id;
    private String student_name;
    private Integer age;
    private String email;
    private String department;

    public Studentdto( String student_name, int age, String email, String department) {
        this.student_name = student_name;
        this.age = age;
        this.email = email;
        this.department = department;
    }

    public Studentdto() {
    }

    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }

    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
