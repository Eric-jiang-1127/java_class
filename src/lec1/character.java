package lec1;

import java.util.Scanner;

public class character {
    public static void main(String[] args) {
        int digit = 0;
        int chara = 0;
        int el = 0;
        Scanner input = new Scanner(System.in);
        while (input.hasNext()){
            String str = input.nextLine();
            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                if (Character.isDigit(ch)){
                    digit++;
                } else if (Character.isLetter((ch))) {
                    chara++;
                }
                else{
                    el++;
                }
            }
            System.out.printf("%d %d %d",digit,chara,el);
        }
        input.close();
    }
}
