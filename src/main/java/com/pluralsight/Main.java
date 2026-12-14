package com.pluralsight;

import com.pluralsight.data.SupplierDao;
import com.pluralsight.models.Supplier;
import org.apache.commons.dbcp2.BasicDataSource;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in);
             BasicDataSource dataSource = new BasicDataSource()) {

            dataSource.setUrl(
                    "jdbc:mysql://localhost:3306/northwind"
            );

            dataSource.setUsername("root");

            dataSource.setPassword("yearup26");

            dataSource.setDriverClassName(
                    "com.mysql.cj.jdbc.Driver"
            );

            SupplierDao supplierDao =
                    new SupplierDao(dataSource);

            System.out.println("Welcome to Northwind Traders!");

            System.out.print("Enter Supplier ID: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                return;
            }

            int supplierId = scanner.nextInt();

            Supplier supplier =
                    supplierDao.getById(supplierId);

            if (supplier != null) {

                System.out.println();
                System.out.println("Supplier Found!");
                System.out.println("-------------------");
                System.out.println(supplier);

            } else {

                System.out.println(
                        "No supplier found with ID: " + supplierId
                );
            }
        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }
}
