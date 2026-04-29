class Person{
    private String name ;
    private int age;

    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
}
    class Student extends Person{
        private int marks;

        public void setMarks(int marks){
            this.marks = marks;
        }

        public int getMarks(){
            return marks;
        }

        public void show(){
            System.out.println("Name Of Student :- " +getName());
            System.out.println("Student Age :- " +getAge());
            System.out.println("Marks Of Student :- "+getMarks());
        }
    }

public class Person1{
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Sindhuja Puty");
        s1.setAge(23);
        s1.setMarks(90);

        s1.show();
    }
}
