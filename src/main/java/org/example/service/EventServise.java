package org.example.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import static org.example.utils.DBCconnections.connection;
import static org.example.utils.Tool.intScanner;

public class EventServise {

    static Connection connection = null ;
    public void service() throws SQLException {
        while (true) {
            System.out.println("""
                    1 add category
                    2 show categories
                    3 add expense
                    4 show expense by category
                    5 show overall expense
                    0 exit
                    """);
            switch (intScanner.nextInt()) {
                case 0 -> {
                    return;
                }
                case 1 -> {
                    add_category();
                }
                case 2 -> {
                    show_categories();
                }
                case 3 -> {
                    add_expense();
                }
                case 4 -> {
                    show_expense_by_category();
                }
                case 5 -> {
                    show_overall_expense();
                }
            }
        }
    }

    private void show_overall_expense() {
        try {
            Statement statement = connection.createStatement();
            String sql = "select sum(amount) as total from expense;";
            var resultSet = statement.executeQuery(sql);
            if (resultSet.next()) {
                System.out.println("Umumiy xarajat: " + resultSet.getDouble("total"));
            }
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    private void show_expense_by_category() throws SQLException {
        Statement statement = connection.createStatement();
        String sql1 = "select * from category;";
        var resultSet1 = statement.executeQuery(sql1);
        while (resultSet1.next()) {
            System.out.println("ID: " + resultSet1.getInt("id") + ", Name: " + resultSet1.getString("name"));
        }
        statement.close();
        System.out.println("Qaysi yonalish bo'yicha xarajatlarni ko'rsatmoqchisiz?");
        String category = intScanner.nextLine();
        try {
            String sql = "select * from expense where category = '%s';".formatted(category);
            var resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                System.out.println("Category: " + resultSet.getString("category") + ", Amount: " + resultSet.getDouble("amount"));
            }
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void add_expense() {
        System.out.println("Qaysi yonalish bo'yicha xarajat qo'shmoqchisiz?");
        String category = intScanner.nextLine();
        System.out.println("Xarajat miqdorini kiriting:");
        double amount = intScanner.nextDouble();
        try {
            Statement statement = connection.createStatement();
            String sql = "insert into expense(category, amount) values ('%s', %f);".formatted(category, amount);
            statement.execute(sql);
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void show_categories() {
        try {
            Statement statement = connection.createStatement();
            String sql = "select * from category;";
            var resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                System.out.println("ID: " + resultSet.getInt("id") + ", Name: " + resultSet.getString("name"));
            }
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void add_category() throws SQLException {
        System.out.println("Qaysi yonalish boyicha xarajat qo'shmoqchisiz?");
        String category = intScanner.nextLine();
        Statement statement = connection.createStatement();
        String sql = "insert into category(name) values ('%s');".formatted(category);
        statement.execute(sql);
        statement.close();

    }

    private static EventServise instance;

    public static EventServise getInstance() {
        if (instance == null) {
            instance = new EventServise();
        }
        return instance;
    }
}
