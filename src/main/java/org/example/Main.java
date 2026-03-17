package org.example;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception{
       Scanner scanner = new Scanner(System.in);
        System.out.println("saxeli");
        String name =scanner.nextLine();
        System.out.println("gvari");
        String lastname= scanner.nextLine();
        System.out.println("saxeli" + " " + name + " gvari" + " "+ lastname );
        Scanner scanner1= new Scanner(System.in);
        System.out.print("asaki");
        int age= scanner1.nextInt();
        System.out.println("sheni asaki aris" + " " + age);

        if (age>18) {
        System.out.println("Adult");
        }
        else  {
            System.out.println("Minor");
        }


        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        System.out.println(numbers);
        int sum= 0;
        for (int num:numbers) {
            sum+=num;
            System.out.println("jami aris"  + sum);

        }
        Car car = new Car ("bmw", "x5", 2022);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        FileWriter writer = null;
        try { writer = new FileWriter("car.json");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        gson.toJson(car, writer);

        try {
         writer.close();
     } catch (IOException e) {
         throw new RuntimeException(e);
     }
        System.out.println("Saved to car.json");
        Scanner scanner2 = new Scanner(System.in);
        System.out.println("texti");
        String text= scanner2.nextLine();


       System.out.println("patara asoebi" +text.toLowerCase());
        System.out.println("didi asoebi" +text.toUpperCase());
        System.out.println("carielia?" +text.isEmpty());
        scanner2.close();
        scanner.close();
        scanner1.close();

    }

}