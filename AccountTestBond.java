public class AccountTestBond {
    public static void main(String[] args) {
        Bond bond1 = new Bond();
        bond1.name = "Budi";
        bond1.balance = 1000000; // saldo awal: 1 juta
        bond1.setTermAndRate(24); // termin 24 bulan = 1.5%

        // Simulasikan bunga selama 3 bulan
        for (int i = 0; i < 3; i++) {
            bond1.earnInterest();
        }

    }
}
