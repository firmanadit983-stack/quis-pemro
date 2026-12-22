import java.util.Scanner;


public class quis {

        static int BIAYA_7_KURSI = 50000;
        static int BIAYA_SPORT = 25000;
        static  double DISKON = 0.10;


        static String[]  nama = {
                "Toyota Avanza", "Honda Brio", "Honda Beat", "Yamaha R15", "Kawasaki Ninja"
        };
         static String[] jenis = {
                "Mobil", "Mobil", "Motor", "Motor", "Motor"
        };
         static String[] Info = {
                "7 Kursi", "5 Kursi", "Matic", "Sport", "Sport"
        };
         static int[] Harga = {
                350000, 300000, 80000, 150000, 200000
        };
         static int[] Unit = {
                3, 0, 5, 2, 2
        };
         static String[] Kondisi = {
                "Baik", "Baik", "Baik", "Rusak", "Baik"
        };
         
         static int transaksiBerhasil = 0;
         static int transaksiGagal = 0;
         static int totalpendapatan = 0;

         public static void main(String[] args) {
            Scanner in = new Scanner(System.in);

            System.out.println("Nama petugas: ");
            String namapetugas = in.nextLine();

            int pilih;
            do {
            System.out.println("=== RENTAL KENDARAAN (Petugas: " + namapetugas + ") ===");    
            System.out.println("1.Daftar kendaraan ");    
            System.out.println("2.Sewa kendaraan "); 
            System.out.println("3.Rekap transaksi ");  
            System.out.println("0.Keluar ");  
            System.out.println("Pilih");      
            pilih = in.nextInt();
            in.nextLine();

             switch (pilih) {
                case 1:
                    tampilkanDaftar();
                    break;
                case 2:
                    System.out.print("Nama pelanggan   : ");
                    String pelanggan = in.nextLine();
                    System.out.print("Nomor kendaraan  : ");
                    int no = in.nextInt();
                    System.out.print("Lama sewa (hari) : ");
                    int hari = in.nextInt();
                    in.nextLine(); 

                    if (no < 1 || no > 5) {
                        transaksiGagal++;
                        System.out.println("Pelanggan : " + pelanggan);
                        System.out.println("Status    : GAGAL");
                        System.out.println("Alasan    : Nomor kendaraan tidak valid");
                        break;
                    }
                     int idx = no - 1;
                    String hasilCek = cekSyarat(idx, hari);

                    System.out.println("Pelanggan: " + pelanggan);
                    System.out.println("Kendaraan: " + nama[idx]);

                    if (hasilCek.equals("OK")) {

                        int total;

                        if (Info[idx].equals("7 kursi")) {
                            total = hitungBiaya(Harga[idx], hari, BIAYA_7_KURSI);
                        } else if (Info[idx].equals("Sport")) {
                            total = hitungBiaya(Harga[idx], hari, BIAYA_SPORT);
                        } else {
                            total = hitungBiaya(Harga[idx], hari);
                        }

                        Unit[idx]--;
                        transaksiBerhasil++;
                        totalpendapatan += total;

                        System.out.println("Status: BERHASIL");
                        System.out.println("Total: Rp" + total);
                        System.out.println("Sisa unit: " + Unit[idx]);

                    } else {
                        transaksiGagal++;
                        System.out.println("Status: GAGAL");
                        System.out.println("Alasan: " + hasilCek);
                    }

                    break;

                case 3:
                    tampilkanRekap();
                    break;

                case 0:
                    System.out.println("Selesai.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia.");
            }

        } while (pilih != 0);

        in.close();
    }

   
    static void tampilkanDaftar() {
        System.out.printf("%-4s %-15s %-7s %-9s %-9s %-5s %-8s%n",
                "No", "Nama", "Jenis", "Info", "Harga", "Unit", "Kondisi");

        for (int i = 0; i < nama.length; i++) {
            System.out.printf("%-4d %-15s %-7s %-9s %-9d %-5d %-8s%n",
                    i + 1, nama[i], jenis[i], Info[i],
                    Harga[i], Unit[i], Kondisi[i]);
        }
    }

 
    static int hitungBiaya(int harga, int hari) {
        int total = harga * hari;

        if (hari >= 5) {
            total = total - (int)(total * DISKON);
        }

        return total;
    }

   
    static int hitungBiaya(int harga, int hari, int tambahan) {
        int total = (harga + tambahan) * hari;

        if (hari >= 5) {
            total = total - (int)(total * DISKON);
        }

        return total;
    }

   
    static String cekSyarat(int idx, int hari) {

        if (Unit[idx] <= 0) {
            return "Unit kendaraan tidak tersedia";
        }

        if (!Kondisi[idx].equals("Baik")) {
            return "Kondisi kendaraan tidak layak";
        }

        if (hari < 1 || hari > 30) {
            return "Jumlah hari sewa tidak valid";
        }

        return "OK";
    }


    static void tampilkanRekap() {
        System.out.println("=== REKAP TRANSAKSI ===");
        System.out.println("Transaksi berhasil: " + transaksiBerhasil);
        System.out.println("Transaksi gagal: " + transaksiGagal);
        System.out.println("Total pendapatan: Rp" + totalpendapatan);
    }
}




                   