import java.util.InputMismatchException;
import java.util.Scanner;

class Komputer {
    private int idKomputer;
    private String spesifikasi;
    private boolean statusTersedia;

    public Komputer(int idKomputer, String spesifikasi, boolean statusTersedia) {
        setIdKomputer(idKomputer);
        setSpesifikasi(spesifikasi);
        this.statusTersedia = statusTersedia;
    }

    public void setIdKomputer(int idKomputer) {
        if (idKomputer <= 0) {
            throw new IllegalArgumentException("ID Komputer harus berupa angka positif.");
        }
        this.idKomputer = idKomputer;
    }

    public void setSpesifikasi(String spesifikasi) {
        if (spesifikasi == null || spesifikasi.trim().isEmpty()) {
            throw new IllegalArgumentException("Spesifikasi tidak boleh kosong.");
        }
        this.spesifikasi = spesifikasi;
    }

    public int getIdKomputer() {
        return idKomputer;
    }

    public void setStatusTersedia(boolean statusTersedia) {
        this.statusTersedia = statusTersedia;
    }

    public void tampilkanInformasi() {
        System.out.println("ID Komputer : " + idKomputer);
        System.out.println("Spesifikasi : " + spesifikasi);
        System.out.println("Status      : " + (statusTersedia ? "Tersedia" : "Maintenance"));
    }
}

class KomputerGaming extends Komputer {
    private String kartuGrafis;

    public KomputerGaming(int idKomputer, String spesifikasi, boolean statusTersedia, String kartuGrafis) {
        super(idKomputer, spesifikasi, statusTersedia);
        this.kartuGrafis = kartuGrafis;
    }

    @Override
    public void tampilkanInformasi() {
        super.tampilkanInformasi();
        System.out.println("Tipe        : Gaming (GPU: " + kartuGrafis + ")");
    }
}

class KomputerServer extends Komputer {
    private String ipAddress;

    public KomputerServer(int idKomputer, String spesifikasi, boolean statusTersedia, String ipAddress) {
        super(idKomputer, spesifikasi, statusTersedia);
        this.ipAddress = ipAddress;
    }

    @Override
    public void tampilkanInformasi() {
        super.tampilkanInformasi();
        System.out.println("Tipe        : Server (IP: " + ipAddress + ")");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Komputer[] labKomputer = new Komputer[3];

        try {
            labKomputer[0] = new KomputerGaming(101, "Core i5, RAM 16GB", true, "RTX 3060");
            labKomputer[1] = new KomputerGaming(102, "Core i3, RAM 8GB", true, "GTX 1650");
            labKomputer[2] = new KomputerServer(103, "Core i7, RAM 32GB", false, "192.168.1.100");
        } catch (IllegalArgumentException e) {
            System.out.println("Error saat inisialisasi: " + e.getMessage());
            return;
        }

        int pilihan = 0;

        do {
            System.out.println("\nMenu Sistem Lab Komputer");
            System.out.println("1. Lihat Daftar Komputer");
            System.out.println("2. Ubah Status Komputer");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu (1-3): ");

            try {
                pilihan = scanner.nextInt();

                if (pilihan == 1) {
                    System.out.println("\nDaftar Komputer Laboratorium:");
                    for (int i = 0; i < labKomputer.length; i++) {
                        labKomputer[i].tampilkanInformasi();
                        System.out.println();
                    }
                } else if (pilihan == 2) {
                    System.out.print("\nMasukkan ID Komputer: ");
                    int targetId = scanner.nextInt();
                    boolean ditemukan = false;

                    for (int i = 0; i < labKomputer.length; i++) {
                        if (labKomputer[i].getIdKomputer() == targetId) {
                            ditemukan = true;
                            System.out.print("Pilih Status (1 untuk Tersedia, 0 untuk Maintenance): ");
                            int statusBaru = scanner.nextInt();

                            if (statusBaru == 1) {
                                labKomputer[i].setStatusTersedia(true);
                                System.out.println("Berhasil diubah.");
                            } else if (statusBaru == 0) {
                                labKomputer[i].setStatusTersedia(false);
                                System.out.println("Berhasil diubah.");
                            } else {
                                System.out.println("Pilihan tidak valid.");
                            }
                            break;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Komputer tidak ditemukan.");
                    }
                } else if (pilihan == 3) {
                    System.out.println("\nProgram selesai.");
                } else {
                    System.out.println("\nPilihan tidak valid. Silakan pilih angka 1-3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harap masukkan angka.");
                scanner.nextLine();
            }

        } while (pilihan != 3);

        scanner.close();
    }
}