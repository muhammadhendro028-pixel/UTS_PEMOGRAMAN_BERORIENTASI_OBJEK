/*
Nama   : Hendro
NIM    : 32602400077
*/

class Mahasiswa {
    private String nama;
    private String nim;

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getNim() { return nim; }
    public void setNim(String nim) {
        if (nim.length() == 10) this.nim = nim;
        else {
            System.out.println("NIM harus 10 digit!");
            this.nim = "INVALID";
        }
    }
}

class Buku {
    String judul;
    int tahun;

    public Buku() {
        judul = "Tidak diketahui";
        tahun = 0;
    }

    public Buku(String judul, int tahun) {
        this.judul = judul;
        this.tahun = tahun;
    }

    public Buku(Buku buku) {
        this.judul = buku.judul;
        this.tahun = buku.tahun;
    }
}

public class MainPertemuan3 {
    public static void main(String[] args) {
        Mahasiswa m = new Mahasiswa();
        m.setNama("Andi");
        m.setNim("1234567890");
        System.out.println(m.getNama() + " - " + m.getNim());

        Buku b1 = new Buku("Algoritma", 2022);
        Buku b2 = new Buku(b1);
        System.out.println("Copy: " + b2.judul + " " + b2.tahun);
    }
}
