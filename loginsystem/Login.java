package loginsystem;

import java.time.LocalTime;
import java.util.Scanner;

public class Login {
    static Scanner scannerNum=new Scanner(System.in);
    static Scanner scannerStr=new Scanner(System.in);
    static  String fullName;
    static  String phoneNumber;
    static  String password;
    static LocalTime blockedTime;
    static  int count;
    public static void main(String[] args) {
        while (true){
            System.out.print("""
                    1.Login
                    2.Registration
                    0.Exit
                    """);
            System.out.print("Choose one: ");
            int chooseOne=scannerNum.nextInt();
            switch (chooseOne){
                case 1->login();
                case 2->registration();
                case 0->{return;}
            }
        }
    }
    private static void registration() {
        System.out.print("Enter your name: ");  String  fullNAME=scannerStr.nextLine();
        System.out.print("Enter your phoneNumber: ");  String  phoneNUMBER=scannerStr.nextLine();
        System.out.print("Enter your pass: ");  String  pass=scannerStr.nextLine();
        fullName=fullNAME;
        phoneNumber=phoneNUMBER;
        password=pass;
    }
    private static void login() {
        if ( blockedTime!=null && blockedTime.isAfter(LocalTime.now()) ){
            System.out.println("Siz block bo'ldingiz");
            return;
        }
        System.out.print("Enter your phoneNumber: ");  String  phoneNUMBER=scannerStr.nextLine();
        System.out.print("Enter your pass: ");  String  pass=scannerStr.nextLine();

        if (!phoneNumber.equals(phoneNUMBER) ){
            System.out.println("Telfon raqam xato!");
            return;
        }
        while (!password.equals(pass)){
            count++;
            if (count==3 ){
                blockedTime=LocalTime.now().plusHours(1);
                System.out.println("Siz 1 soatga block bo'ldingiz!");
                return;
            }
            System.out.println("Parol xato!");
            System.out.println("Qayta kiriting: ");
            pass=scannerStr.nextLine();
        }
        count=0;
        System.out.println( "Xush kelibsiz");
    }
}
