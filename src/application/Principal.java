package application;

import model.entities.ImportedProduct;
import model.entities.Product;
import model.entities.UsedProduct;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) throws ParseException {

        Scanner sc = new Scanner(System.in);

        ArrayList<Product> list = new ArrayList();

        System.out.println("Enter the numbers of product");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            System.out.println("Product #" + (i+1) + "data:");
            System.out.print("Common, used or imported (c/u/i)");
            char imported = sc.next().charAt(0);
            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Price: ");
            double price = sc.nextDouble();
            sc.nextLine();
            if(imported == 'c'){
                list.add(new Product(name, price));
            } else if (imported == 'u') {
                System.out.print("Manufacture date (dd/MM/yyyy): ");
                LocalDate date = LocalDate.parse(sc.next(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                list.add(new UsedProduct(name, price, date));
            } else if (imported == 'i') {
                System.out.print("Customs fee: ");
                double fee = sc.nextDouble();
                list.add(new ImportedProduct(name,price,fee));
            }
        }

        System.out.println();
        System.out.println("Price Tags: ");
        for(Product pro: list){
            System.out.println(pro.priceTag());
        }
        sc.close();
    }
}
