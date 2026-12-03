package com.example;

import java.util.*;

class Main {
    public static void main(String args[]) {

// Object definition ↓ ↓ ↓ 
        Scanner scan = new Scanner(System.in);  //  Obeject 'scan', needed to scan LOL.
        mail mail_caller = new mail();          //  Obeject 'mail_caller', to call email mensager sender.

        String[] container = new String[3];

        System.out.println("======================= WELCOME =======================");
            System.out.print("User Name > ");       container[0]  = scan.nextLine();    // not necessary i know.
            System.out.print("email > ");           container[1]  = scan.nextLine();    // indeed, we just need a email.
            System.out.print("PassWord > ");        container[2]  = scan.nextLine();    // Must be the google pass key.

            mail_caller.main2(container);   // Calling mail_caller usin container as a parameter, in mail.java, container[1] ➡ email.

        scan.close();
    }
}
