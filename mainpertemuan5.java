class AlatMusik {
    public void bunyi() {
        System.out.println("Alat musik mengeluarkan suara");
    }
}

class Gitar extends AlatMusik {
    @Override
    public void bunyi() {
        System.out.println("Gitar berbunyi: jreng jreng!");
    }
}

// multilevel inheritance
class Pegawai {
    public void dataPegawai() { System.out.println("Data Pegawai"); }
}

class Manajer extends Pegawai {
    public void dataManajer() { System.out.println("Data Manajer"); }
}

class Direktur extends Manajer {
    public void dataDirektur() { System.out.println("Data Direktur"); }
}

// access modifier
class AkunBank {
    private double saldo = 1000000;
    protected String pemilik = "Andi";
    public String bank = "BRI";

    public double getSaldo() { return saldo; }
}

class RekeningTabungan extends AkunBank {
    public void info() {
        System.out.println("Pemilik: " + pemilik);
        System.out.println("Bank: " + bank);
        System.out.println("Saldo: " + getSaldo());
    }
}

public class MainPertemuan5 {
    public static void main(String[] args) {
        new Gitar().bunyi();
        Direktur d = new Direktur();
        d.dataPegawai();
        d.dataManajer();
        d.dataDirektur();
        new RekeningTabungan().info();
    }
}
