package org.example;

import java.sql.*;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        String url = "jdbs";
        String user = "postgres";
        String password = "root";
        //Connection to DB
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            Class.forName("org.postgresql.Driver");
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database successfully");
            stmt = conn.createStatement();

            String createtablesql = """
                    Create table employees (
                    id serial primary key,
                    name varchar(50),
                    age Integer,
                    salary decimal(10,2)),
                    """;
            stmt.executeUpdate(createtablesql);
            System.out.println("Table created successfully");

            String insertSQL = """
                    Insert into employees values (
                    values ('Ali Vali', 25, 5000.00),
                    ('Ketmon Teshaev', 24, 2000.00),
            """;
            int insertedcount = stmt.executeUpdate(insertSQL);
            System.out.println("Inserted " + insertedcount + " records into employees");

            String selectSQL = "select * from employees";
            rs = stmt.executeQuery(selectSQL);

            System.out.println("Table of employees selected");
            System.out.println("ID\tName\tAge\tSalary");
            System.out.println("--------------------------");

            while (rs.next()) {
                int id = rs.getInt(1);
                String name = rs.getString(2);
                int age = rs.getInt(3);
                double salary = rs.getDouble(4);

                System.out.println(id + "\t" + name + "\t" + age + "\t" + salary);
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }
    }
}