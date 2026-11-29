class Student{
    private int studentid;
    private String studentName;
    private int age;
    private String department ;
    private String email;

    public Student(int studentId,String studentName,int age,String department,String email){
        this.studentid=studentId;
        this.studentName=studentName;
        this.age=age;
        this.department=department;
        this.email=email;
    }
    public int getstudentid(){
        return studentid;
    }
    public void setstudentid(int studentid){
        this.studentid=studentid;
    }
    public String getstudentName(){
        return studentName;
    }
    public void setstudentName(String studentName)
    {
        this.studentName=studentName;
    }
    public int getage(){
        return age;
    }
    public void setage(int age)
    {
        this.age=age;
    }
    public String getdepartment(){
        return department;
    }
    public void setdepartment(String department)
    {
        this.department=department;
    }
    public String getemail()
    {
        return email;
    }
    public void setemial(String email)
    {
        this.email=email;
    }
}