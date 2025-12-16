package lec1;

import java.util.Scanner;

public class scanner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while(input.hasNext()){
            int a = input.nextInt();
            double b = input.nextDouble();
            System.out.printf("%d + %.2f = %.2f",a,b,a+b);
        }
    }
}
