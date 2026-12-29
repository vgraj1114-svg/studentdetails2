
package com.student;

import com.student.database.DBConnection;
import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        try {
            Connection connection =
                    DBConnection.getConnection();
            //branch testing
            System.out.println(
                    "MySQL Connected Successfully!"
            );

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
