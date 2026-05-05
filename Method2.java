package method2;
import javax.swing.JOptionPane;
public class Method2 {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Menghitung Luas Segitiga");
        double alas = Double.parseDouble(
                JOptionPane.showInputDialog("Masukkan Ukuran Alas: ")
        );
        double tinggi = Double.parseDouble(
                JOptionPane.showInputDialog("Masukkan Ukuran Tinggi: ")
        );
        Method2 aa = new Method2();
        double luas = aa.segitiga(alas, tinggi);
        JOptionPane.showMessageDialog(
                null,
                "Luas Segitiga Adalah: " + luas
        );
    }
    double segitiga(double alas, double tinggi) {
        double luas = 0.5 * alas * tinggi;
        return luas;
    }    
}
