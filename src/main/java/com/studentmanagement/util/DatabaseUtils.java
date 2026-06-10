package com.studentmanagement.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseUtils {

    public static void closeResources(
            Connection connection,
            Statement statement,
            ResultSet resultSet) {

        try {

            if (resultSet != null)
                resultSet.close();

            if (statement != null)
                statement.close();

            if (connection != null)
                connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}