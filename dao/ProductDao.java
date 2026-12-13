package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Product;


public class ProductDao {
    
    //Methode pour Ajouter Produit ( CREATE )
   public void addProduct(Product product) {

    Connection cn = DbConnection.getConnection();

    if (cn == null) {
        JOptionPane.showMessageDialog(null, "Connexion impossible !");
        return;
    }

    try {

        String sql = "INSERT INTO products (name, price, quantity) VALUES (?, ?, ?)";

        PreparedStatement ps = cn.prepareStatement(sql);

        ps.setString(1, product.getName());
        ps.setDouble(2, product.getPrice());
        ps.setInt(3, product.getQuantity());

        ps.executeUpdate();

        JOptionPane.showMessageDialog(null, "Product Added Successfully");

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(null, ex.getMessage());

    }
}
    
    //Afficher Tout les Produits ( SELECT )  
    public List<Product> getAllProducts() {

    List<Product> products = new ArrayList<>();

    Connection cn = DbConnection.getConnection();

    try {

        String sql = "SELECT * FROM products";

        PreparedStatement ps = cn.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Product p = new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity")
            );

            products.add(p);
        }

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(null, "Error Getting Products");

    }

    return products;
    }
    
    //Methode pour Modifier Produit ( UPDATE )    
    public void updateProduct(Product product) {

    Connection cn = DbConnection.getConnection();

    try {

        String sql = "UPDATE products SET name=?, price=?, quantity=? WHERE id=?";

        PreparedStatement ps = cn.prepareStatement(sql);

        ps.setString(1, product.getName());
        ps.setDouble(2, product.getPrice());
        ps.setInt(3, product.getQuantity());
        ps.setInt(4, product.getId());

        ps.executeUpdate();

        JOptionPane.showMessageDialog(null, "Product Updated Successfully");

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(null, "Error Updating Product");

    }
    }

    //Methode pour Supprimer Produit ( DELETE )
    public void deleteProduct(int id) {

    Connection cn = DbConnection.getConnection();

    try {

        String sql = "DELETE FROM products WHERE id=?";

        PreparedStatement ps = cn.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();

        JOptionPane.showMessageDialog(null, "Product Deleted Successfully");

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(null, "Error Deleting Product");

    }
}



}
