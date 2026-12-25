
package kutuphanesistemi;


public class OdunVerem extends javax.swing.JFrame {
    private AnaSayfa anaSayfa;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(OdunVerem.class.getName());
    
public OdunVerem(KutuphaneYoneticisi yoneticisi, AnaSayfa anaSayfa) {
    this();
    this.yoneticisi = yoneticisi;
    this.anaSayfa = anaSayfa;
    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    jComboBox2.addActionListener(e -> kotaEtiketiniGuncelle());
    jButton3.addActionListener(e -> {
        if (this.anaSayfa != null) {
            this.anaSayfa.setVisible(true);
        }
        this.dispose();
    });
    ekraniYenile();
}
public OdunVerem() {
        initComponents();
    }
    private KutuphaneYoneticisi yoneticisi;

public OdunVerem(KutuphaneYoneticisi yoneticisi) {
    this();
    this.yoneticisi = yoneticisi;
    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    ekraniYenile();
}
private void ekraniYenile() {
    Object oncekiOgrenci = jComboBox2.getSelectedItem();
    jComboBox2.removeAllItems();
    for (Ogrenci o : yoneticisi.getOgrenciler()) {
        jComboBox2.addItem(o.getNumara() + " - " + o.getAdSoyad());
    }
    if (oncekiOgrenci != null) {
        jComboBox2.setSelectedItem(oncekiOgrenci); // seçili öğrenci korunsun
    }

    jComboBox1.removeAllItems();
    for (Kitap k : yoneticisi.musaitKitaplariGetir()) {
        jComboBox1.addItem(k.getKitapAdi());
    }

    javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(
                new String[]{"Kitap Adı", "Ödünç Alan Öğrenci"}, 0
            ) {
                @Override
                public boolean isCellEditable(int r, int c) { return false; }
            };
for (Kitap k : yoneticisi.odunctekiKitaplariGetir()) {
    Ogrenci o = k.getEmanetAlan();
        model.addRow(new Object[]{
            k.getKitapAdi(),
            o != null ? o.getNumara() + " - " + o.getAdSoyad() : ""
        });
    }
    jTable1.setModel(model);
    kotaEtiketiniGuncelle();
}

private void kotaEtiketiniGuncelle() {
    Object secili = jComboBox2.getSelectedItem();
    if (secili == null) {
        jLabel1.setText("-");
        jLabel3.setText("Kota: -");
        return;
    }
    String no = secili.toString().split(" - ")[0].trim();
    Ogrenci o = yoneticisi.ogrenciBul(no);
    if (o != null) {
        jLabel1.setText(o.getAdSoyad());
        jLabel3.setText("Kota: " + o.kalanKota() + " / " + o.getMaxKota());
    }
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setText("Numara");

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03" }));

        jLabel1.setText("Ahmet Mehmet");

        jLabel3.setText("Kota");

        jButton1.setText("Ödünç Ver");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("İade Alma Bölümü");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Ödünç Verme");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jTable1.setToolTipText("");
        jTable1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTable1.setName(""); // NOI18N
        jScrollPane1.setViewportView(jTable1);

        jButton2.setText("İade Al");
        jButton2.addActionListener(this::jButton2ActionPerformed);


        jButton3.setText("Geri");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton3)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 229, Short.MAX_VALUE)
                        .addComponent(jLabel4)
                        .addGap(221, 221, 221))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton1)
                            .addComponent(jLabel3)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(59, 59, 59)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton2)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addGap(107, 107, 107))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jButton3)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(jButton1))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jButton2)
                .addContainerGap(117, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Object ogrSecili = jComboBox2.getSelectedItem();
Object kitapSecili = jComboBox1.getSelectedItem();
if (ogrSecili == null || kitapSecili == null) {
    javax.swing.JOptionPane.showMessageDialog(this, "Öğrenci ve kitap seçin.");
    return;
}
String no = ogrSecili.toString().split(" - ")[0].trim();
String mesaj = yoneticisi.kitapOduncVer(no, kitapSecili.toString());
javax.swing.JOptionPane.showMessageDialog(this, mesaj);
ekraniYenile();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int row = jTable1.getSelectedRow();
if (row < 0) {
    javax.swing.JOptionPane.showMessageDialog(this, "İade edilecek kitabı seçin.");
    return;
}
String kitapAdi = jTable1.getValueAt(row, 0).toString();
String mesaj = yoneticisi.kitapIadeAl(kitapAdi);
javax.swing.JOptionPane.showMessageDialog(this, mesaj);
ekraniYenile();
    }//GEN-LAST:event_jButton2ActionPerformed

    public static void main(String args[]) {
    
        java.awt.EventQueue.invokeLater(() -> new OdunVerem().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
