import java.util.Scanner;

public class Resort {
    int Rno, Days;
    String Name;
    double Charges, Amount;

    double compute() {
        Amount = Days * Charges;
        if (Amount > 11000) {
            Amount = Amount + 0.02 * Amount;
        }
        return Amount;
    }

    void getInfo() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room No: ");
        Rno = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();

        System.out.print("Enter Charges per day: ");
        Charges = sc.nextDouble();

        System.out.print("Enter Days: ");
        Days = sc.nextInt();
        sc.close();
    }

    void dispInfo() {
        compute();
        System.out.println("Room No: " + Rno);
        System.out.println("Name: " + Name);
        System.out.println("Charges: " + Charges);
        System.out.println("Days: " + Days);
        System.out.println("Total Amount: " + Amount);
    }

    public static void main(String[] args) {
        Resort r = new Resort();
        r.getInfo();
        r.dispInfo();
    }
}