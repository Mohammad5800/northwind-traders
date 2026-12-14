package com.pluralsight.data;

import com.pluralsight.models.Supplier;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SupplierDao {

    private BasicDataSource dataSource;

    public SupplierDao(BasicDataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Supplier getById(int supplierId) {

        String sql = """
                SELECT SupplierID, CompanyName, ContactName, Country
                FROM Suppliers
                WHERE SupplierID = ?
                """;

        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, supplierId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    int id = resultSet.getInt("SupplierID");

                    String companyName =
                            resultSet.getString("CompanyName");

                    String contactName =
                            resultSet.getString("ContactName");

                    String country =
                            resultSet.getString("Country");

                    return new Supplier(
                            id,
                            companyName,
                            contactName,
                            country
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error finding supplier", e
            );
        }

        return null;
    }
}