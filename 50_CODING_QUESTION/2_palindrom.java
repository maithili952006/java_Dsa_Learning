import java.util.*;

public class 2_palindrom{
    public static void main(String[] args){
        String s = "Hello";
        String reverse = "";

        for(int i = s.length() - 1; i >=0 ;i--){
            reverse += s.charAt(i);
        }

        if(s == reverse){
            System.out.println("Plindrome");
        }else{
            System.out.println("Not palndrom");
        }


    }
}
