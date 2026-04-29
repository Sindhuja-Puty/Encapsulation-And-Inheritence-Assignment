class Person{
    private String name;
    public void setName(String name){
        this.name = name;
    } 
    public String getName(){
        return name;
    }
    
}
class StudentRole extends Person{
    public void showRole(){
        System.out.println(getName() + " is a Student");
    }
}
class Teacher extends Person{
    public void showRole(){
        System.out.println(getName() + " is a Teacher");
    }
}
public class PersonBase1{
    public static void main(String[] args) {
        
    StudentRole s = new StudentRole();
    s.setName("Eleena");
    s.showRole();

    Teacher t =new Teacher();
    t.setName("Anita");
    t.showRole();
}
}