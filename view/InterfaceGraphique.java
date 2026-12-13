package view;
import dao.ProductDao;
import model.Product;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class InterfaceGraphique extends javax.swing.JFrame {
    
    //attribut de la classe
    private int idProduitSelectionne = 0;
    
    private ProductDao productDao = new ProductDao();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(InterfaceGraphique.class.getName());

    //Constructeur
    public InterfaceGraphique() {
    initComponents();
    afficherProduits();
    
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtNomProduit = new javax.swing.JTextField();
        txtPrix = new javax.swing.JTextField();
        txtQuantité = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableProduits = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 255, 204));
        jLabel1.setText("Nom du produit");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 196, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 255, 204));
        jLabel2.setText("Prix ( DH)");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 75, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 255, 204));
        jLabel3.setText("Quantité");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, 109, -1));

        txtNomProduit.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(txtNomProduit, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 160, 298, -1));

        txtPrix.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(txtPrix, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 210, 298, -1));

        txtQuantité.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(txtQuantité, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 270, 298, -1));

        jButton1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jButton1.setText("Ajouter");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 320, -1, 32));

        jButton2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jButton2.setText("Supprimer");
        jButton2.addActionListener(this::jButton2ActionPerformed);
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 320, -1, 32));

        jButton3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jButton3.setText("Modifier");
        jButton3.addActionListener(this::jButton3ActionPerformed);
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 320, -1, 32));

        jButton4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jButton4.setText("Vider");
        jButton4.addActionListener(this::jButton4ActionPerformed);
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 320, -1, 32));

        tableProduits.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nom", "Prix", "Quantité"
            }
        ));
        tableProduits.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableProduitsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableProduits);

        jScrollPane2.setViewportView(jScrollPane1);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 0, 460, 450));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/Images/cofé.jpg"))); // NOI18N
        jLabel4.setText("jLabel4");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 560, 320));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 51, 51));
        jLabel5.setText("Gestion des Produits Café");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    //Boutton Ajouter un Produit ( ADD )   
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        
        try {

        String nom = txtNomProduit.getText();
        double prix = Double.parseDouble(txtPrix.getText());
        int quantite = Integer.parseInt(txtQuantité.getText());

        Product produit = new Product(0, nom, prix, quantite);

        productDao.addProduct(produit);

        afficherProduits();

        txtNomProduit.setText("");
        txtPrix.setText("");
        txtQuantité.setText("");

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(this, "Veuillez saisir un prix et une quantité valides.");

    }
        
    }//GEN-LAST:event_jButton1ActionPerformed

    //Afficher dans le tableau ( READ )
    private void tableProduitsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableProduitsMouseClicked
        
        int ligne = tableProduits.getSelectedRow();
        
    if (ligne != -1) {

        DefaultTableModel model = (DefaultTableModel) tableProduits.getModel();

        idProduitSelectionne = Integer.parseInt(model.getValueAt(ligne, 0).toString());

        txtNomProduit.setText(model.getValueAt(ligne, 1).toString());

        txtPrix.setText(model.getValueAt(ligne, 2).toString());

        txtQuantité.setText(model.getValueAt(ligne, 3).toString());
    }

    }//GEN-LAST:event_tableProduitsMouseClicked

    
    //Boutton Modifier ( Update )
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        try {

        if (idProduitSelectionne == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un produit !");
            return;
        }

        String nom = txtNomProduit.getText();
        double prix = Double.parseDouble(txtPrix.getText());
        int quantite = Integer.parseInt(txtQuantité.getText());

        Product produit = new Product(idProduitSelectionne, nom, prix, quantite);

        productDao.updateProduct(produit);

        afficherProduits();

        txtNomProduit.setText("");
        txtPrix.setText("");
        txtQuantité.setText("");

        idProduitSelectionne = -1;

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(this, "Veuillez saisir un prix et une quantité valides.");

    }
    }//GEN-LAST:event_jButton3ActionPerformed

    
    //Boutton Supprimer ( DELETE )
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
         if (idProduitSelectionne == -1) {
        JOptionPane.showMessageDialog(this, "Veuillez sélectionner un produit !");
        return;
    }

    int confirmation = JOptionPane.showConfirmDialog(
        this,
        "Voulez-vous vraiment supprimer ce produit ?",
        "Confirmation",
        JOptionPane.YES_NO_OPTION
    );

    if (confirmation == JOptionPane.YES_OPTION) {

        productDao.deleteProduct(idProduitSelectionne);

        afficherProduits();

        txtNomProduit.setText("");
        txtPrix.setText("");
        txtQuantité.setText("");

        idProduitSelectionne = -1;
    }
    }//GEN-LAST:event_jButton2ActionPerformed

    //Boutton Vider ( CLEAR )
    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        txtNomProduit.setText("");
    txtPrix.setText("");
    txtQuantité.setText("");

    idProduitSelectionne = -1;

    tableProduits.clearSelection();
    }//GEN-LAST:event_jButton4ActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new InterfaceGraphique().setVisible(true));
    }
    
    
    //Methode afficher des Produits 
    public void afficherProduits() {

    DefaultTableModel model = (DefaultTableModel) tableProduits.getModel();

    model.setRowCount(0);

    List<Product> produits = productDao.getAllProducts();

    for (Product p : produits) {
        model.addRow(new Object[]{
            p.getId(),
            p.getName(),
            p.getPrice(),
            p.getQuantity()
        });
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tableProduits;
    private javax.swing.JTextField txtNomProduit;
    private javax.swing.JTextField txtPrix;
    private javax.swing.JTextField txtQuantité;
    // End of variables declaration//GEN-END:variables
}
