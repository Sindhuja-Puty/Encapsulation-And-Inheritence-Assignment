class Patient {
    private String name;
    private int age;
    private String disease;

    public void setDetails(String n, int a, String d) {
        name = n; age = a; disease = d;
    }
}

class InPatient extends Patient {
    private int roomNumber;
    private double dailyCharge, days;

    public void setRoom(int r, double charge, int days) {
        roomNumber = r; dailyCharge = charge; this.days = days;
    }

    public double bill() {
        return dailyCharge * days;
    }
}

class OutPatient extends Patient {
    private double consultationFee;

    public void setFee(double fee) { consultationFee = fee; }

    public double bill() {
        return consultationFee;
    }
}
public class Patient1 {
    public static void main(String[] args) {

        
        InPatient in = new InPatient();
        in.setDetails("Rahul", 30, "Fever");
        in.setRoom(101, 2000, 3);

        System.out.println("InPatient Bill: " + in.bill());

        
        OutPatient out = new OutPatient();
        out.setDetails("Anita", 25, "Cold");
        out.setFee(500);

        System.out.println("OutPatient Bill: " + out.bill());
    }
}
