package com.icbt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.icbt.model.Product;

public class ProductDAO {
		public void addProduct(Product product) {
			String query = "INSERT INTO product (name, description, price) VALUES (?, ?, ?)";

			try {
				Connection connection = DBConnectionFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(query);
				statement.setString(1, product.getName());
				statement.setString(2, product.getDescription());
				statement.setDouble(3, product.getPrice());
				statement.executeUpdate();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		public List<Product> getAllProducts() throws SQLException {
			List<Product> products = new ArrayList<>();
			String query = "SELECT * FROM product";

			Connection connection = DBConnectionFactory.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query);
			while (resultSet.next()) {
				int id = resultSet.getInt("product_id");
				String name = resultSet.getString("name");
				String desc = resultSet.getString("description");
				double price = resultSet.getDouble("price");
				products.add(new Product(id, name, desc, price));
			}

			return products;
		}
	}
