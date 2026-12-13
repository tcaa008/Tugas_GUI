import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FormBiodata extends JFrame {                       // Top-level container

    private final JTextField txtNim = new JTextField();         // Atomic component
    private final JTextField txtNama = new JTextField();
    private final JComboBox<String> cbProdi = new JComboBox<>(
            new String[]{"Informatika", "Sistem Informasi", "Teknik Komputer"});
    private final JTextArea txtHasil = new JTextArea(7, 30);

    public FormBiodata() {
        super("Form Biodata Mahasiswa");
        setLayout(new BorderLayout(10, 10));                    // Layout 1

        // Panel form (intermediate container)
        JPanel panelForm = new JPanel(new GridLayout(3, 2, 5, 8)); // Layout 2
        panelForm.setBorder(BorderFactory.createEmptyBorder(15, 15, 0, 15));
        panelForm.add(new JLabel("NIM"));
        panelForm.add(txtNim);
        panelForm.add(new JLabel("Nama"));
        panelForm.add(txtNama);
        panelForm.add(new JLabel("Program Studi"));
        panelForm.add(cbProdi);

        // Panel tombol
        JPanel panelTombol = new JPanel(new FlowLayout());      // Layout 3
        JButton btnSimpan = new JButton("Simpan");
        JButton btnReset = new JButton("Reset");
        panelTombol.add(btnSimpan);
        panelTombol.add(btnReset);

        txtHasil.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtHasil);         // Intermediate container
        scroll.setBorder(BorderFactory.createTitledBorder("Hasil"));

        add(panelForm, BorderLayout.NORTH);
        add(panelTombol, BorderLayout.CENTER);
        add(scroll, BorderLayout.SOUTH);

        // Event 1: ActionListener (interface)
        btnSimpan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simpan();
            }
        });

        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtNim.setText("");
                txtNama.setText("");
                cbProdi.setSelectedIndex(0);
                txtHasil.setText("");
                txtNim.requestFocus();
            }
        });

        // Event 2: KeyAdapter (NIM hanya boleh angka)
        txtNim.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && !Character.isISOControl(c)) {
                    e.consume();
                }
            }
        });

        // Event 3: WindowAdapter (konfirmasi keluar)
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int jawab = JOptionPane.showConfirmDialog(FormBiodata.this,
                        "Yakin mau keluar?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
                if (jawab == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        pack();
        setLocationRelativeTo(null);
    }

    private void simpan() {
        String nim = txtNim.getText().trim();
        String nama = txtNama.getText().trim();

        if (nim.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "NIM dan Nama wajib diisi!");
            return;
        }

        txtHasil.append("NIM   : " + nim + "\n"
                + "Nama  : " + nama + "\n"
                + "Prodi : " + cbProdi.getSelectedItem() + "\n\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormBiodata().setVisible(true));
    }
}
