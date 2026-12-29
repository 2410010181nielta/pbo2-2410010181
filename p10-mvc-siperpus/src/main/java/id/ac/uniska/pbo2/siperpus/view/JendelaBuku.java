package id.ac.uniska.pbo2.siperpus.view;

/**
 * Jendela utama yang hanya berisi PanelBuku.
 */
public class JendelaBuku extends javax.swing.JFrame {

    /** Membuat jendela baru dengan judul tertentu. */
    public JendelaBuku(String judul) {
        initComponents();
        setTitle(judul);
        setSize(900, 520);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Jendela Buku");
    }// </editor-fold>//GEN-END:initComponents

    /** Panel buku di dalam jendela, dipakai BukuController untuk memasang listener. */
    public PanelBuku getBukuPanel() {
        return bukuPanel;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
