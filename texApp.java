
import java.util.Scanner;

class texApp {
    public static void main(String args[]) {
        System.out.println(
                "  ____                        _     _____           _     _                                              ");
        System.out.println(
                " /  __|                      | |   |  ___|         | |   (_)                                             ");
        System.out.println(
                "| (___  _ __ ___  __ ___ _ __| |_  | |___ __ _ ____| |__  _  ___  _ __                                    ");
        System.out.println(
                " \\___ \\| |' _`  _\\/ `   | '__| __| |  __/  _` / ___| '_ \\| |/ _ \\| '_ \\                                   ");
        System.out.println(
                " _____)| | | | | | (_|  | |  | |_  | |  | (_| \\___ \\ | | | | (_) | | | |                                  ");
        System.out.println(
                "|_____/|_| |_| |_|\\___,_|_|   \\__| |_|   \\__,_|____/_| |_|_|\\___/|_| |_|                                    ");

        System.out.println("");
        System.out.println("");

        System.out.print("Date : ");
        Scanner input = new Scanner(System.in);
        String date = input.next();

        System.out.println("");

        System.out.print("Coustomer Name : ");
        Scanner input1 = new Scanner(System.in);
        String cusName = input1.next();

        System.out.println("");
        System.out.println("");

        System.out.println(
                "_______________________________________________________________________________________________________________________________");

        System.out.println("");
        System.out.println("");
        System.out.println("");

        System.out.println("  _____     ___ _    _     _         ");
        System.out.println(" |_   _|___/ __| |_ (_)_ _| |_ ___   ");
        System.out.println("   | ||____\\__ \\ || | | '_|  _(__-<  ");
        System.out.println("   |_|     |___/_||_|_|_| \\___/___/  ");

        System.out.println("");
        System.out.println("");

        System.out.print("Number of T-Shirts : ");
        Scanner input2 = new Scanner(System.in);
        int numTS = input2.nextInt();

        System.out.println("");

        System.out.print("Unit Price of T-Shirt : ");
        Scanner input3 = new Scanner(System.in);
        int uPTS = input3.nextInt();

        System.out.println("");

        System.out.print("Discount Rate (%) : ");
        Scanner input4 = new Scanner(System.in);
        int dR = input4.nextInt();

        double amount = (uPTS * numTS) / 100 * dR;

        System.out.println();

        System.out.println("+------------------------------------------------------------------+");
        System.out.printf("|  Description |  %-7s |   %-12s |     %-17s |\n", "QTY", "Unit Price", "Amount");
        System.out.println("+------------------------------------------------------------------+");
        System.out.printf("|  T-Shirt     |  %-7d |   %-12d |     %-17.2f |\n", numTS, uPTS, amount);
        System.out.println("+------------------------------------------------------------------+");

        System.out.println(
                "_______________________________________________________________________________________________________________________________");

        System.out.println("");
        System.out.println("");

        System.out.println("   _____                              ");
        System.out.println("  |_   _| _ ___ _  _ ___ ___ _ _ ___             ");
        System.out.println("    | || '_/ _ \\ || (_-</ -_) '_(_-<         ");
        System.out.println("    |_||_| \\___/\\___/__/\\___|_| /__/      ");

        System.out.println("");
        System.out.println("");

        System.out.print("Number of Trousers : ");
        Scanner input5 = new Scanner(System.in);
        int numT = input5.nextInt();

        System.out.println("");

        System.out.print("Unit Price of Trousers : ");
        Scanner input6 = new Scanner(System.in);
        int uPT = input6.nextInt();

        System.out.println("");

        System.out.print("Discount Rate (%) : ");
        Scanner input7 = new Scanner(System.in);
        int dRT = input7.nextInt();

        double amountT = (uPT * numT) / 100 * dRT;

        System.out.println();

        System.out.println("+------------------------------------------------------------------+");
        System.out.printf("|  Description |  %-7s |   %-12s |     %-17s |\n", "QTY", "Unit Price", "Amount");
        System.out.println("+------------------------------------------------------------------+");
        System.out.printf("|  Trouser     |  %-7d |   %-12d |     %-17.2f |\n", numT, uPT, amountT);
        System.out.println("+------------------------------------------------------------------+");

        System.out.println(
                "_______________________________________________________________________________________________________________________________");

        System.out.println("");
        System.out.println("");

        System.out.println(" ___ _             _        ");
        System.out.println("/ __| |_  ___ _ __| |_ ___        ");
        System.out.println("\\__ \\ ' \\/ _ \\ ' _|  _(__-<   ");
        System.out.println("|___/_||_\\___/|_|  \\__/___/    ");

        System.out.println("");
        System.out.println("");

        System.out.print("Number of Shorts : ");
        Scanner input8 = new Scanner(System.in);
        int numS = input8.nextInt();

        System.out.println("");

        System.out.print("Unit Price of Shorts : ");
        Scanner input9 = new Scanner(System.in);
        int uPS = input9.nextInt();

        System.out.println("");

        System.out.print("Discount Rate (%) : ");
        Scanner input10 = new Scanner(System.in);
        int dRS = input10.nextInt();

        double amountS = (uPS * numS) / 100 * dRS;

        System.out.println();

        System.out.println("+------------------------------------------------------------------+");
        System.out.printf("|  Description |  %-7s |   %-12s |     %-17s |\n", "QTY", "Unit Price", "Amount");
        System.out.println("+------------------------------------------------------------------+");
        System.out.printf("|  Shorts      |  %-7d |   %-12d |     %-17.2f |\n", numS, uPS, amountS);
        System.out.println("+------------------------------------------------------------------+");

        System.out.println(
                "_______________________________________________________________________________________________________________________________");

        System.out.println("");
        System.out.println("");

        System.out.println(" ___ _    _     _           ");
        System.out.println("/ __| |_ (_)_ _| |_ ___         ");
        System.out.println("\\__ \\ ' \\| | '_|  _(_-<          ");
        System.out.println("|___/_||_|_| |  \\__/__/        ");

        System.out.println("");
        System.out.println("");

        System.out.print("Number of Shirts : ");
        Scanner input22 = new Scanner(System.in);
        int numSH = input22.nextInt();

        System.out.println("");

        System.out.print("Unit Price of Trousers : ");
        Scanner input66 = new Scanner(System.in);
        int uSH = input66.nextInt();

        System.out.println("");

        System.out.print("Discount Rate (%) : ");
        Scanner input77 = new Scanner(System.in);
        int dRSH = input77.nextInt();

        double amountSH = (uSH * numSH) / 100 * dRSH;

        System.out.println();

        System.out.println("+------------------------------------------------------------------+");
        System.out.printf("|  Description |  %-7s |   %-12s |     %-17s |\n", "QTY", "Unit Price", "Amount");
        System.out.println("+------------------------------------------------------------------+");
        System.out.printf("|    Shirt     |  %-7d |   %-12d |     %-17.2f |\n", numSH, uSH, amountSH);
        System.out.println("+------------------------------------------------------------------+");

        System.out.println(
                "_______________________________________________________________________________________________________________________________");

        System.out.println("");
        System.out.println("");

        System.out.println("+------------------------------------------------------------------+");
        System.out.println("|            ___ _ _ _   ___                                       |");
        System.out.println("|           | _ |_) | | / __|_  _ _ __  _ __  __ _ _ _ _  _        |");
        System.out.println("|           | _ \\ | | | \\__ \\ || | '  \\| '  \\/ _` | '_| || |       |");
        System.out.println("|           |___/_|_|_| |___/\\_,_|_|_|_|_|_|_\\__,_|_|  \\_, |       |");
        System.out.println("|                                                      |__/        |");
        System.out.println("|                                                                  |");
        System.out.printf("|Customer: %-34s Date: %-14s |\n", cusName, date);
        System.out.println("|                                                                  |");
        System.out.println("+------------------------------------------------------------------+");
        System.out.println("|    Description   |     QTY    |    Unit Price   |     Amount     |");
        System.out.println("+------------------------------------------------------------------+");
        System.out.println("|                  |            |                 |                |");

        System.out.printf("|  T-Shirt         |  %-9d |   %-13d |     %-10.2f |\n", numTS, uPTS, amount);
        System.out.println("|                  |            |                 |                |");

        System.out.printf("|  Trouser         |  %-9d |   %-13d |     %-10.2f |\n", numT, uPT, amountT);
        System.out.println("|                  |            |                 |                |");

        System.out.printf("|  Shorts          |  %-9d |   %-13d |     %-10.2f |\n", numS, uPS, amountS);
        System.out.println("|                  |            |                 |                |");

        System.out.printf("|  Shirts          |  %-9d |   %-13d |     %-10.2f |\n", numSH, uSH, amountSH);
        System.out.println("|                  |            |                 |                |");

        double ft = amount + amountT + amountS + amountSH;
        System.out.println("+------------------+------------+-----------------+----------------+");
        System.out.printf("|    Total                                        |     %-10.2f |\n", ft);
        System.out.println("+-------------------------------------------------+----------------+");

    }
}
