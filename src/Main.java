import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String UserFirstName;
        final int NUM = 30;
        String word = "hello world ";
        UserFirstName = word + NUM;
        System.out.println("NUM: " + NUM);
        System.out.println("word: " + word);
        System.out.println("UserFirstName: " + UserFirstName);
        if (NUM <0 ){
            System.out.println("вы сохранили отрецательное число");
        } else if (NUM > 0){
            System.out.println("вы сохранили положительное число");
        }else {
            System.out.println("вы сохранили число");
}
        System.out.println("введите ваще имя:");
        Scanner scanner = new Scanner(System.in);
        String userName = scanner.next();
        System.out.println("Привет, " + userName + "!");
}}