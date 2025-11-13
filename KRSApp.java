import java.util.ArrayList;
import java.util.Scanner;

class MataKuliah {
    private String kode;
    private String nama;
    private int sks;

    public MataKuliah(String kode, String nama, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
    }

    public int getSks() {
        return sks;
    }

    public String toString() {
        return kode + " - " + nama + " (" + sks + " SKS)";
    }
}

 class Mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<MataKuliah> daftarMK = new ArrayList<>();

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public void tambahMK(MataKuliah mk) {
        daftarMK.add(mk);
    }

    public int totalSks() {
        int total = 0;
        for (MataKuliah mk : daftarMK) {
            total += mk.getSks();
        }
        return total;
    }

    public void cetakKRS() {
        System.out.println("\n==============================");
        System.out.println(" KARTU RENCANA STUDI FAIZAHUMAIRAYUSYA ");
        System.out.println("==============================");
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("\nDaftar Mata Kuliah yang Diambil:");
        for (MataKuliah mk : daftarMK) {
            System.out.println("- " + mk.toString());
        }
        System.out.println("\nTotal SKS: " + totalSks());
        System.out.println("\nDosen Pembimbing (KPS)");
        System.out.println("Ttd: ___________________");
        System.out.println("Nama: " + nama + " (NIM: " + nim + ")");
        System.out.println("==============================\n");
    }
}

public class KRSApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM Mahasiswa: ");
        String nim = input.nextLine();
        System.out.print("Masukkan Nama Mahasiswa: ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        int totalSks = 0;
        while (true) {
            System.out.print("\nMasukkan kode mata kuliah: ");
            String kode = input.nextLine();
            System.out.print("Masukkan nama mata kuliah: ");
            String namaMK = input.nextLine();
            System.out.print("Masukkan jumlah SKS: ");
            int sks = input.nextInt();
            input.nextLine(); 

            if (totalSks + sks > 24) {
                System.out.println(" SKS melebihi batas 24! MK ini tidak bisa ditambahkan.");
            } else {
                mhs.tambahMK(new MataKuliah(kode, namaMK, sks));
                totalSks += sks;
            }

            System.out.print("\nTambah mata kuliah lagi? (y/n): ");
            String lagi = input.nextLine();
            if (lagi.equalsIgnoreCase("n")) {
                break;
            }
        }

        mhs.cetakKRS();

        input.close();
    }
}
