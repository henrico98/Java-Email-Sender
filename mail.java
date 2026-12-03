package com.example;

import java.util.*;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class mail {
    public void main2(String container[]) {
        Scanner scanner = new Scanner(System.in);
        
        String email = container[1];  String pass = container[2];

        System.out.print("Enter the email address > "); 
            String dest = scanner.nextLine();
        
         String ass = "Verification Code";
         String mens = "-> Glad to see you again! \nYour verification code is --> 1234"; 

        
        Properties properties = new Properties();
            properties.put("mail.smtp.host", "smtp.gmail.com");
            properties.put("mail.smtp.port", "465");
            properties.put("mail.smtp.auth", "true");
            properties.put("mail.smtp.ssl.enable", "true");

        Session session = Session.getInstance(properties, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() { return new PasswordAuthentication(email, pass); }
        });

        try {

            MimeMessage mensage = new MimeMessage(session);
            mensage.setFrom(new InternetAddress(email));
            mensage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(dest));
            mensage.setSubject(ass, "ASCII");
            mensage.setText(mens, "ASCII");

            Transport.send(mensage); System.out.println("Email was sent successfully!");

            System.out.print("Enter de verification code > "); int code = scanner.nextInt();
            if(code == 1234) System.out.println("Successfull! Code has been verified");
            else System.out.println("Error! You got it wrong");

        } catch (MessagingException e) {

            System.out.println("Error, email wasnt send!"); 
            e.printStackTrace();    // Error catcher!
        }

        scanner.close();
    }
}
