package pl.edu.agh.mwo.hibernate;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class JDBCMain {
    public static void main(String[] args) {
        executeSQL();
    }

    private static void executeSQL() {
        try {
            Connection connection = DriverManager.getConnection("jdbc:sqlite:school.db", "", "");
            Statement statement = connection.createStatement();

            String query = "SELECT * FROM schools";
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                System.out.println("School name: " + resultSet.getString("name"));
                System.out.println("       address: " + resultSet.getString("address"));
            }

            ResultSet resultSet1 = statement.executeQuery(
                    "select * from schoolClasses as sC left join schools as s on sC.school_id = s.id;");

            HashMap<String, List<String>> hashMap = new HashMap<>();
            while (resultSet1.next()) {
                String name = resultSet.getString("name");
                String profile = resultSet.getString("profile");
                hashMap.computeIfAbsent(name, k -> new ArrayList<>()).add(profile);
            }
            hashMap.forEach((k, v) -> System.out.println(k + ": " + String.join(", ", v)));

            resultSet.close();
            statement.close();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
