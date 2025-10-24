package org.example

import java.sql.Connection
import java.sql.DriverManager
import java.sql.ResultSet

fun main() {
    val url = "jdbc:mysql://localhost:3306/studentdb"  // your DB name
    val user = "root"       // your MySQL username
    val password = "messi"  // your MySQL password

    try {
        // (No need for Class.forName — modern JDBC auto-loads)
        val connection: Connection = DriverManager.getConnection(url, user, password)
        println("✅ Connected to MySQL Database Successfully!")

        val statement = connection.createStatement()

        // Insert Data Example
        val insertQuery = "INSERT INTO students (name, age) VALUES ('Leo Messi', 36)"
        statement.executeUpdate(insertQuery)
        println("🟢 Record inserted successfully!")

        // Fetch Data Example
        val resultSet: ResultSet = statement.executeQuery("SELECT * FROM students")
        println("\n👨‍🎓 Students in Database:")
        while (resultSet.next()) {
            println("ID: ${resultSet.getInt("id")}, Name: ${resultSet.getString("name")}, Age: ${resultSet.getInt("age")}")
        }

        resultSet.close()
        statement.close()
        connection.close()
        println("\n✅ Connection Closed.")
    } catch (e: Exception) {
        e.printStackTrace()
    }
}