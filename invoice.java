import java.util.Scanner;

public class invoice {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.println("Enter BILL TO Name:");
        String billName = scanner.nextLine();

        System.out.println("Enter BILL TO Address:");
        String billAddress = scanner.nextLine();

        System.out.println("Enter BILL TO City & Pincode:");
        String billCity = scanner.nextLine();

        System.out.println("Enter BILL TO GSTIN:");
        String billGST = scanner.nextLine();

        System.out.println("Enter BILL TO Contact:");
        String billContact = scanner.nextLine();

        System.out.println("Enter BILL TO Email:");
        String billEmail = scanner.nextLine();


        System.out.println("\nEnter SHIP TO Name:");
        String shipName = scanner.nextLine();

        System.out.println("Enter SHIP TO Address:");
        String shipAddress = scanner.nextLine();

        System.out.println("Enter SHIP TO City & Pincode:");
        String shipCity = scanner.nextLine();

        System.out.println("Enter SHIP TO GSTIN:");
        String shipGST = scanner.nextLine();

        System.out.println("Enter SHIP TO Contact:");
        String shipContact = scanner.nextLine();

        System.out.println("Enter SHIP TO Email:");
        String shipEmail = scanner.nextLine();

        System.out.println("\nEnter Product 1 Code:");
        String p1code = scanner.nextLine();

        System.out.println("Enter Product 1 Name:");
        String p1name = scanner.nextLine();

        System.out.println("Enter Product 1 HSN:");
        String p1hsn = scanner.nextLine();

        System.out.println("Enter Product 1 Quantity:");
        int p1qty = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Product 1 Units: ");
        String p1unit = scanner.nextLine();

        System.out.println("Enter Product 1 Rate:");
        double p1rate = scanner.nextDouble();

        System.out.println("Enter Product 1 Tax (%):");
        int p1tax = scanner.nextInt();

        double p1amount = p1qty * p1rate;
        double p1taxAmount = (p1amount * p1tax) / 100.0;
        double p1final = p1amount + p1taxAmount;

        scanner.nextLine();

        System.out.println("\nEnter Product 2 Code:");
        String p2code = scanner.nextLine();

        System.out.println("Enter Product 2 Name:");
        String p2name = scanner.nextLine();

        System.out.println("Enter Product 2 HSN:");
        String p2hsn = scanner.nextLine();

        System.out.println("Enter Product 2 Quantity:");
        int p2qty = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Product 2 Units: ");
        String p2unit = scanner.nextLine();

        System.out.println("Enter Product 2 Rate:");
        double p2rate = scanner.nextDouble();

        System.out.println("Enter Product 2 Tax %:");
        int p2tax = scanner.nextInt();

        double p2amount = p2qty * p2rate;
        double p2taxAmount = (p2amount * p2tax) / 100.0;
        double p2final = p2amount + p2taxAmount;

        scanner.nextLine();

        System.out.println("\nEnter Product 3 Code:");
        String p3code = scanner.nextLine();

        System.out.println("Enter Product  Name:");
        String p3name = scanner.nextLine();

        System.out.println("Enter Product 3 HSN:");
        String p3hsn = scanner.nextLine();

        System.out.println("Enter Product 3 Quantity:");
        int p3qty = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Product 3 Units: ");
        String p3unit = scanner.nextLine();

        System.out.println("Enter Product 3 Rate:");
        double p3rate = scanner.nextDouble();

        System.out.println("Enter Product 3 Tax %:");
        int p3tax = scanner.nextInt();

        double p3amount = p3qty * p1rate;
        double p3taxAmount = (p3amount * p3tax) / 100.0;
        double p3final = p3amount + p3taxAmount;

        scanner.nextLine();

        System.out.println("\nEnter Product 4 Code:");
        String p4code = scanner.nextLine();

        System.out.println("Enter Product 4 Name:");
        String p4name = scanner.nextLine();

        System.out.println("Enter Product 4 HSN:");
        String p4hsn = scanner.nextLine();

        System.out.println("Enter Product 4 Quantity:");
        int p4qty = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Product 4 Units: ");
        String p4unit = scanner.nextLine();

        System.out.println("Enter Product 4 Rate:");
        double p4rate = scanner.nextDouble();

        System.out.println("Enter Product 4 Tax %:");
        int p4tax = scanner.nextInt();

        double p4amount = p4qty * p4rate;
        double p4taxAmount = (p4amount * p4tax) / 100.0;
        double p4final = p4amount + p4taxAmount;

        scanner.nextLine();

        System.out.println("\nEnter Product 5 Code:");
        String p5code = scanner.nextLine();

        System.out.println("Enter Product 5 Name:");
        String p5name = scanner.nextLine();

        System.out.println("Enter Product 5 HSN:");
        String p5hsn = scanner.nextLine();

        System.out.println("Enter Product 5 Quantity:");
        int p5qty = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Product 5 Units: ");
        String p5unit = scanner.nextLine();

        System.out.println("Enter Product 5 Rate:");
        double p5rate = scanner.nextDouble();

        System.out.println("Enter Product 5 Tax %:");
        int p5tax = scanner.nextInt();

        double p5amount = p5qty * p5rate;
        double p5taxAmount = (p1amount * p1tax) / 100.0;
        double p5final = p1amount + p1taxAmount;

        scanner.nextLine();

        System.out.println("\nEnter Product 6 Code:");
        String p6code = scanner.nextLine();

        System.out.println("Enter Product 6 Name:");
        String p6name = scanner.nextLine();

        System.out.println("Enter Product 6 HSN:");
        String p6hsn = scanner.nextLine();

        System.out.println("Enter Product 6 Quantity:");
        int p6qty = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Product 6 Units: ");
        String p6unit = scanner.nextLine();

        System.out.println("Enter Product 6 Rate:");
        double p6rate = scanner.nextDouble();

        System.out.println("Enter Product 6 Tax %:");
        int p6tax = scanner.nextInt();

        double p6amount = p6qty * p6rate;
        double p6taxAmount = (p6amount * p6tax) / 100.0;
        double p6final = p6amount + p6taxAmount;

        scanner.nextLine();

        System.out.println("\nEnter Product 7 Code:");
        String p7code = scanner.nextLine();

        System.out.println("Enter Product 7 Name:");
        String p7name = scanner.nextLine();

        System.out.println("Enter Product 7 HSN:");
        String p7hsn = scanner.nextLine();

        System.out.println("Enter Product 7 Quantity:");
        int p7qty = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Product 7 Units: ");
        String p7unit = scanner.nextLine();

        System.out.println("Enter Product 7 Rate:");
        double p7rate = scanner.nextDouble();

        System.out.println("Enter Product 7 Tax %:");
        int p7tax = scanner.nextInt();

        double p7amount = p7qty * p7rate;
        double p7taxAmount = (p7amount * p7tax) / 100.0;
        double p7final = p7amount + p7taxAmount;

        scanner.nextLine();

        double subtotal = p1final + p2final + p3final + p4final + p5final + p6final + p7final;
        double discountRate = 0.6368 / 100.0;
        double discountAmount = subtotal * discountRate;
        double grandTotal = subtotal - discountAmount;

        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("\tBill To: \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tShip To:");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("\t"+billName + "\t\t\t\t\t\t\t\t\t\t\t\t\t" +shipName);
        System.out.println("\t"+billAddress + "\t\t\t\t\t\t\t\t\t\t\t\t\t" +shipAddress);
        System.out.println("\t"+billCity + "\t\t\t\t\t\t\t\t\t\t" +shipCity);
        System.out.println("\tGSTIN:" + billGST + "\t\t\t\t\t\t\t\t\t\t\t\t\t\tGSTIN:" +shipGST);
        System.out.println("\tContact:" + billContact+"\t\t\t\t\t\t\t\t\t\t\t\t\tContact:"+shipContact);
        System.out.println("\tEmail:" + billEmail +  "\t\t\t\t\t\t\t\t\t\tEmail:"+shipEmail);
        System.out.println();
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");

        System.out.println("\t\t\t Payment Date: 7 days from date of delivery\t\t\t\t\t\tPayment Terms: 100% against invoice");

        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(" S.No\t|Product Code\t|  Product Name\t\t| HSN code\t|\tQuantity\t|\t Units\t|\t Rate\t\t| Tax\t\t| Amount");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");

        System.out.println(" 1\t\t|\t\t" + p1code + "\t\t|" + p1name + "\t|" + p1hsn + "\t|\t "+ p1qty + "\t\t\t|"+"\t" + p1unit+ "\t\t|"+"\t" + p1rate + "\t\t|" + p1tax + "% \t\t|" + p1final);
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(" 2\t\t|\t\t" + p2code + "\t\t|" + p2name + "\t\t\t|" + p2hsn + "\t|\t "+ p2qty + "\t\t\t|"+"\t" + p2unit+ "\t\t|"+"\t" + p2rate + "\t\t|" + p2tax + "% \t\t|" + p2final);
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(" 3\t\t|\t\t" + p3code + "\t\t|" + p3name + "\t|" + p3hsn + "\t|\t "+ p3qty + "\t\t\t|"+"\t" + p3unit+ "\t\t|"+"\t"+ p3rate + "\t\t|" + p3tax + "% \t\t|" + p3final);
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(" 4\t\t|\t\t" + p4code + "\t\t|" + p4name + "\t\t|" + p4hsn + "\t|\t "+ p4qty + "\t\t\t|"+ "\t"+ p4unit+ "\t\t|"+ "\t" + p4rate + "\t\t|" + p4tax + "% \t\t|" + p4final);
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(" 5\t\t|\t\t" + p5code + "\t\t|" + p5name + "\t|" + p5hsn + "\t|\t "+ p5qty + "\t\t\t|"+"\t"+ p5unit+ "\t\t|"+"\t"+ p5rate + "\t\t|" + p5tax + "% \t\t|" + p5final);
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(" 6\t\t|\t\t" + p6code + "\t\t|" + p6name + "\t\t|" + p6hsn + "\t|\t "+ p6qty + "\t\t\t|"+"\t"+ p6unit+ "\t\t|"+"\t"+ p6rate + "\t\t|" + p6tax + "% \t\t|" + p6final);
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(" 7\t\t|\t\t" + p7code + "\t\t|" + p7name + "\t|" + p7hsn + "\t|\t "+ p7qty + "\t\t\t|"+"\t"+ p7unit+ "\t\t|"+"\t"+ p7rate + "\t\t|" + p7tax + "% \t\t|" + p7final);
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------");

        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tTotal\t\t|\t" + subtotal);
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t----------------------------------------------------------------------------------------------");
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tDiscounts\t|\t\t" + discountRate);
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t------------------------------------------------------------------------------");
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tGrand total |\t" + grandTotal);
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t-----------------------------------------------------------------------------------------------");
    }
}
