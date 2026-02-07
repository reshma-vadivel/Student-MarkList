import java.io.*;

class cmdarg1 {
    public static void main(String args[]) throws IOException {

        // Safety check
        if (args.length < 5) {
            System.out.println("Usage: java cmdarg <rno> <name> <mark1> <mark2> <mark3>");
            return;
        }

        double rno = Double.parseDouble(args[0]);
        String name = args[1];
        double Mark1 = Double.parseDouble(args[2]);
        double Mark2 = Double.parseDouble(args[3]);
        double Mark3 = Double.parseDouble(args[4]);

        double total = Mark1 + Mark2 + Mark3;
        double avg = total / 3;

        int i;
        String Result;
        String Grade;

        if (Mark1 >= 40 && Mark2 >= 40 && Mark3 >= 40) {
            Result = "Pass";
            i = 1;
        } else {
            Result = "Fail";
            i = 0;
        }

        if (i == 1 && avg >= 70) {
            Grade = "A";
        } else if (i == 1 && avg >= 60) {
            Grade = "B";
        } else if (i == 1 && avg >= 50) {
            Grade = "C";
        } else {
            Grade = "Nill";
        }

        System.out.println("**** Mark List ****");
        System.out.println("Student rno = " + rno);
        System.out.println("Student name = " + name);
        System.out.println("Mark1 = " + Mark1);
        System.out.println("Mark2 = " + Mark2);
        System.out.println("Mark3 = " + Mark3);
        System.out.println("Total = " + total);
        System.out.println("Average = " + avg);
        System.out.println("Result = " + Result);
        System.out.println("Grade = " + Grade);
        System.out.println("*******************");
    }
}