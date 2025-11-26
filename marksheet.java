import java . util.Scanner;
public class marksheet {
    public static void main(String [] args) {

        Scanner scanner  = new Scanner(System.in);

        System.out.print("Enter registration number: ");
        String reg1 = scanner.nextLine();
        System.out.print("Enter full name: ");
        String name1 = scanner.nextLine();

        System.out.print("Enter mark1: ");
        int Student1mark1 = scanner.nextInt();
        System.out.print("Enter mark2: ");
        int Student1mark2 = scanner.nextInt();
        System.out.print("Enter mark3: ");
        int Student1mark3 = scanner.nextInt();
        System.out.print("Enter mark4: ");
        int Student1mark4 = scanner.nextInt();
        System.out.print("Enter mark5: ");
        int Student1mark5 = scanner.nextInt();
        System.out.print("Enter mark6: ");
        int Student1mark6 = scanner.nextInt();
        System.out.print("Enter mark7: ");
        int Student1mark7 = scanner.nextInt();

        int total1 = Student1mark1 + Student1mark2 + Student1mark3 +Student1mark4 +Student1mark5 +Student1mark6 + Student1mark7;
        int average1 = total1 / 7;

        scanner.nextLine();

        System.out.print("Enter registration number: ");
        String reg2 = scanner.nextLine();
        System.out.print("Enter full name: ");
        String name2= scanner.nextLine();

        System.out.print("Enter mark1: ");
        int Student2mark1 = scanner.nextInt();
        System.out.print("Enter mark2: ");
        int Student2mark2 = scanner.nextInt();
        System.out.print("Enter mark3: ");
        int Student2mark3 = scanner.nextInt();
        System.out.print("Enter mark4: ");
        int Student2mark4 = scanner.nextInt();
        System.out.print("Enter mark5: ");
        int Student2mark5 = scanner.nextInt();
        System.out.print("Enter mark6: ");
        int Student2mark6 = scanner.nextInt();
        System.out.print("Enter mark7: ");
        int Student2mark7 = scanner.nextInt();

        int total2 = Student2mark1 + Student2mark2 + Student2mark3 +Student2mark4 +Student2mark5 +Student2mark6 + Student2mark7;
        int average2 = total2 / 7;

        scanner.nextLine();

        System.out.print("Enter registration number: ");
        String reg3 = scanner.nextLine();
        System.out.print("Enter full name: ");
        String name3 = scanner.nextLine();

        System.out.print("Enter mark1: ");
        int Student3mark1 = scanner.nextInt();
        System.out.print("Enter mark2: ");
        int Student3mark2 = scanner.nextInt();
        System.out.print("Enter mark3: ");
        int Student3mark3 = scanner.nextInt();
        System.out.print("Enter mark4: ");
        int Student3mark4 = scanner.nextInt();
        System.out.print("Enter mark5: ");
        int Student3mark5 = scanner.nextInt();
        System.out.print("Enter mark6: ");
        int Student3mark6 = scanner.nextInt();
        System.out.print("Enter mark7: ");
        int Student3mark7 = scanner.nextInt();

        int total3 = Student3mark1 + Student3mark2 + Student3mark3 +Student3mark4 +Student3mark5 +Student3mark6 + Student3mark7;
        int average3 = total3 / 7;

        scanner.nextLine();

        System.out.print("Enter registration number: ");
        String reg4 = scanner.nextLine();
        System.out.print("Enter full name: ");
        String name4 = scanner.nextLine();

        System.out.print("Enter mark1: ");
        int Student4mark1 = scanner.nextInt();
        System.out.print("Enter mark2: ");
        int Student4mark2 = scanner.nextInt();
        System.out.print("Enter mark3: ");
        int Student4mark3 = scanner.nextInt();
        System.out.print("Enter mark4: ");
        int Student4mark4 = scanner.nextInt();
        System.out.print("Enter mark5: ");
        int Student4mark5 = scanner.nextInt();
        System.out.print("Enter mark6: ");
        int Student4mark6 = scanner.nextInt();
        System.out.print("Enter mark7: ");
        int Student4mark7 = scanner.nextInt();

        int total4 = Student4mark1 + Student4mark2 + Student4mark3 +Student4mark4 +Student4mark5 +Student4mark6 + Student4mark7;
        int average4 = total4 / 7;

        scanner.nextLine();

        System.out.print("Enter registration number: ");
        String reg5 = scanner.nextLine();
        System.out.print("Enter full name: ");
        String name5 = scanner.nextLine();

        System.out.print("Enter mark1: ");
        int Student5mark1 = scanner.nextInt();
        System.out.print("Enter mark2: ");
        int Student5mark2 = scanner.nextInt();
        System.out.print("Enter mark3: ");
        int Student5mark3 = scanner.nextInt();
        System.out.print("Enter mark4: ");
        int Student5mark4 = scanner.nextInt();
        System.out.print("Enter mark5: ");
        int Student5mark5 = scanner.nextInt();
        System.out.print("Enter mark6: ");
        int Student5mark6 = scanner.nextInt();
        System.out.print("Enter mark7: ");
        int Student5mark7 = scanner.nextInt();

        int total5 = Student5mark1 + Student5mark2 + Student5mark3 +Student5mark4 +Student5mark5 +Student5mark6 + Student5mark7;
        int average5 = total5 / 7;

        scanner.nextLine();




        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t Dedan Kimathi Univesity of Technology");
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t School of Computer Science and IT");
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t  Department of Computer Science");
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t Academic Year: 2024/2025");
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t  STUDENT MARKSHEET (SECOND YEAR RESULTS)");

        System.out.println("Student Score Sheet");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("Reg No. \t\t\t\t Full Name \t\t\t CCS 2207\t\t CCS 2208\t\t CCS 2209\t\t CCS 2210\t\t CCS 2211\t\t CCS 2215\t\t IGS 2101\t\tTOTALS\t\t AVERAGE\t\t STATUS\t\t GRADE");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(reg1+"\t\t"+name1+"\t\t"+Student1mark1+"\t\t\t\t"+Student1mark2+"\t\t\t\t"+Student1mark3+"\t\t\t\t"+Student1mark4+"\t\t\t\t"+Student1mark5+"\t\t\t\t"+Student1mark6+"\t\t\t\t"+Student1mark7+"\t\t\t "+total1+"\t\t\t"+average1);
        System.out.println(reg2+"\t\t"+name2+"\t\t\t"+Student2mark1+"\t\t\t\t"+Student2mark2+"\t\t\t\t"+Student2mark3+"\t\t\t\t"+Student2mark4+"\t\t\t\t"+Student2mark5+"\t\t\t\t"+Student2mark6+"\t\t\t\t"+Student2mark7+"\t\t\t "+total2+"\t\t\t"+average2);
        System.out.println(reg3+"\t\t"+name3+"\t\t"+Student3mark1+"\t\t\t\t"+Student3mark2+"\t\t\t\t"+Student3mark3+"\t\t\t\t"+Student3mark4+"\t\t\t\t"+Student3mark5+"\t\t\t\t"+Student3mark6+"\t\t\t\t"+Student3mark7+"\t\t\t "+total3+"\t\t\t"+average3);
        System.out.println(reg4+"\t\t"+name4+"\t\t\t"+Student4mark1+"\t\t\t\t"+Student4mark2+"\t\t\t\t"+Student4mark3+"\t\t\t\t"+Student4mark4+"\t\t\t\t"+Student4mark5+"\t\t\t\t"+Student4mark6+"\t\t\t\t"+Student4mark7+"\t\t\t "+total4+"\t\t\t"+average4);
        System.out.println(reg5+"\t\t"+name5+"\t\t\t"+Student5mark1+"\t\t\t\t"+Student5mark2+"\t\t\t\t"+Student5mark3+"\t\t\t\t"+Student5mark4+"\t\t\t\t"+Student5mark5+"\t\t\t\t"+Student5mark6+"\t\t\t\t"+Student5mark7+"\t\t\t "+total5+"\t\t\t"+average5);

    }
}
