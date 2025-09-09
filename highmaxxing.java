import java.util.Scanner;

public class highmaxxing {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Input Tinggi:");
        int tinggi = in.nextInt();
         System.out.println("Tinggi : " + tinggi);
        if( tinggi > 170) {System.out.println("cagak cuy");  
        } else if (tinggi > 150) { System.out.println("menungso biasa");
    } else {
            System.out.println("tuyul");
        }
    }
}