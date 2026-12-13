# Form Biodata Mahasiswa

Aplikasi GUI sederhana berbasis Java Swing untuk mengisi dan menampilkan biodata mahasiswa.

## 5 Komponen Utama GUI

| No | Komponen | Class / Interface | Kegunaan |
|----|----------|-------------------|----------|
| 1 | Top-level Container | `JFrame` | Jendela utama aplikasi |
| 2 | Intermediate Container | `JPanel`, `JScrollPane` | Mengelompokkan komponen dan memberi scroll pada hasil |
| 3 | Atomic Component | `JLabel`, `JTextField`, `JComboBox`, `JButton`, `JTextArea` | Label, input, pilihan, tombol, dan tampilan hasil |
| 4 | Layout | `BorderLayout`, `GridLayout`, `FlowLayout` | Mengatur posisi komponen |
| 5 | Event Listener | `ActionListener`, `KeyAdapter`, `WindowAdapter` | Aksi tombol, NIM hanya angka, konfirmasi keluar |

## Cara Menjalankan

```
javac FormBiodata.java
java FormBiodata
```

## Screenshot

![Screenshot aplikasi](screenshot.png)
