public class Kalkulator {
    int angka1;
    int angka2;

    public Kalkulator(int angka1, int angka2) {
        this.angka1 = angka1;
        this.angka2 = angka2;
    }
    
    public int tambah() {
        return angka1 + angka2;
    }

    public int kali() {
        return angka1 * angka2;
    }
}