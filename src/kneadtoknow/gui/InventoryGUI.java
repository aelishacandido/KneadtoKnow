package kneadtoknow.gui;

import kneadtoknow.model.User;

public class InventoryGUI extends javax.swing.JFrame {
    
    private final User currentUser;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(InventoryGUI.class.getName());

    /**
     * Creates new form InventoryGUI
     * @param user
     */
    public InventoryGUI(User user) {
    initComponents();
    
    this.currentUser = user;

    InventoryPanel.setLayout(new java.awt.BorderLayout());

    InventoryPanel.add(new InventoryTabPanel(currentUser),java.awt.BorderLayout.CENTER);
    
    PosPanel.setLayout(new java.awt.BorderLayout());
    PosPanel.add(new POSTabPanel(),java.awt.BorderLayout.CENTER);
    
    ReportsPanel.setLayout(new java.awt.BorderLayout());
    ReportsPanel.add(new ReportsTabPanel(),java.awt.BorderLayout.CENTER);
    
    HistoryPanel.setLayout(new java.awt.BorderLayout());
    HistoryPanel.add(new HistoryTabPanel(),java.awt.BorderLayout.CENTER);
    
    AnalyticsPanel.setLayout(new java.awt.BorderLayout());
    AnalyticsPanel.add(new AnalyticsTabPanel(),java.awt.BorderLayout.CENTER);
    
    setLocationRelativeTo(null);

    public InventoryGUI(Inventory inventory) {
        this(inventory, null);
    }

    public InventoryGUI(Inventory inventory, User user) {
        this.inventory = (inventory != null) ? inventory : new Inventory();
        this.currentUser = user;
        initComponents();
        initTabPanels();
        setLocationRelativeTo(null);
    }

    public User getCurrentUser() {
        return currentUser;
    }

    private void initTabPanels() {
        InventoryPanel.setLayout(new java.awt.BorderLayout());
        inventoryTabPanel = new InventoryTabPanel();
        InventoryPanel.add(inventoryTabPanel, java.awt.BorderLayout.CENTER);

        PosPanel.setLayout(new java.awt.BorderLayout());
        POSTabPanel posTabPanel = new POSTabPanel();
        posTabPanel.setInventory(this.inventory);
        PosPanel.add(posTabPanel, java.awt.BorderLayout.CENTER);

        ReportsPanel.setLayout(new java.awt.BorderLayout());
        reportsTabPanel = new ReportsTabPanel();
        reportsTabPanel.setInventory(this.inventory);
        ReportsPanel.add(reportsTabPanel, java.awt.BorderLayout.CENTER);

        HistoryPanel.setLayout(new java.awt.BorderLayout());
        HistoryPanel.add(new HistoryTabPanel(), java.awt.BorderLayout.CENTER);

        AnalyticsPanel.setLayout(new java.awt.BorderLayout());
        AnalyticsPanel.add(new AnalyticsTabPanel(), java.awt.BorderLayout.CENTER);

        jTabbedPane1.addChangeListener(e -> {
            int selectedIndex = jTabbedPane1.getSelectedIndex();
            if (selectedIndex >= 0) {
                String title = jTabbedPane1.getTitleAt(selectedIndex);
                if ("POS".equals(title)) {
                    posTabPanel.refreshCatalogTable();
                } else if ("Reports".equals(title)) {
                    reportsTabPanel.refreshSuppliers();
                    reportsTabPanel.refreshSummaryView();
                }
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        InventoryPanel = new javax.swing.JPanel();
        PosPanel = new javax.swing.JPanel();
        ReportsPanel = new javax.swing.JPanel();
        HistoryPanel = new javax.swing.JPanel();
        AnalyticsPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("KneadToKnow Inventory System");

        jTabbedPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(114, 92, 63), 2));
        jTabbedPane1.setForeground(new java.awt.Color(204, 102, 0));
        jTabbedPane1.setFont(new java.awt.Font("Bookman Old Style", 1, 12)); // NOI18N

        InventoryPanel.setBackground(new java.awt.Color(255, 204, 204));

        javax.swing.GroupLayout InventoryPanelLayout = new javax.swing.GroupLayout(InventoryPanel);
        InventoryPanel.setLayout(InventoryPanelLayout);
        InventoryPanelLayout.setHorizontalGroup(
            InventoryPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 553, Short.MAX_VALUE)
        );
        InventoryPanelLayout.setVerticalGroup(
            InventoryPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 261, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Inventory", InventoryPanel);

        PosPanel.setBackground(new java.awt.Color(255, 204, 204));

        javax.swing.GroupLayout PosPanelLayout = new javax.swing.GroupLayout(PosPanel);
        PosPanel.setLayout(PosPanelLayout);
        PosPanelLayout.setHorizontalGroup(
            PosPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 553, Short.MAX_VALUE)
        );
        PosPanelLayout.setVerticalGroup(
            PosPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 261, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("POS", PosPanel);

        ReportsPanel.setBackground(new java.awt.Color(255, 204, 204));

        javax.swing.GroupLayout ReportsPanelLayout = new javax.swing.GroupLayout(ReportsPanel);
        ReportsPanel.setLayout(ReportsPanelLayout);
        ReportsPanelLayout.setHorizontalGroup(
            ReportsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 553, Short.MAX_VALUE)
        );
        ReportsPanelLayout.setVerticalGroup(
            ReportsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 261, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Reports", ReportsPanel);

        HistoryPanel.setBackground(new java.awt.Color(255, 204, 204));

        javax.swing.GroupLayout HistoryPanelLayout = new javax.swing.GroupLayout(HistoryPanel);
        HistoryPanel.setLayout(HistoryPanelLayout);
        HistoryPanelLayout.setHorizontalGroup(
            HistoryPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 553, Short.MAX_VALUE)
        );
        HistoryPanelLayout.setVerticalGroup(
            HistoryPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 261, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("History", HistoryPanel);

        AnalyticsPanel.setBackground(new java.awt.Color(255, 204, 204));

        javax.swing.GroupLayout AnalyticsPanelLayout = new javax.swing.GroupLayout(AnalyticsPanel);
        AnalyticsPanel.setLayout(AnalyticsPanelLayout);
        AnalyticsPanelLayout.setHorizontalGroup(
            AnalyticsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 553, Short.MAX_VALUE)
        );
        AnalyticsPanelLayout.setVerticalGroup(
            AnalyticsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 261, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Analytics", AnalyticsPanel);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        /* Create and display the form */
    java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel AnalyticsPanel;
    private javax.swing.JPanel HistoryPanel;
    private javax.swing.JPanel InventoryPanel;
    private javax.swing.JPanel PosPanel;
    private javax.swing.JPanel ReportsPanel;
    private javax.swing.JTabbedPane jTabbedPane1;
    // End of variables declaration//GEN-END:variables
}
