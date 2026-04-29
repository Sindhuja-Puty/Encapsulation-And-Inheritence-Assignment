class Employee{
    private String name;
    private double salary;

    public void setDetails(String name , double salary){
        this.name = name;
        this.salary = salary;
    }
    public double getSalary(){
        return salary;
    }
}
class Manager extends Employee{
    private double bonus;
    public void setBonus(double bonus){
        this.bonus = bonus;
    }
    public double totalSalary(){
        return getSalary() + bonus;
    }
}
class Developer extends Employee{
    private double overtimePay;

    public void setOvertime(double overtimePay){
        this.overtimePay = overtimePay;
    }
        public double totalSalary(){
            return getSalary() + overtimePay;
        }
    
}
public class Employee1{
    public static void main(String[] args) {
        Manager m = new Manager();
        m.setDetails("Amit Pandey", 500000);
        m.setBonus(10000);

        System.out.println("Manager Total Salary :- " +m.totalSalary());

        Developer d = new Developer();
        d.setDetails("Neha Sharma", 400000);
        d.setOvertime(50000);

        System.out.println("Developer Total Salary :- " +d.totalSalary());
    }
}
