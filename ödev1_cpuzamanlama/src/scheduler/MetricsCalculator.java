package scheduler;

import java.util.List;

public class MetricsCalculator {

    public static void hesapla(List<Process> surecler, ScheduleResult sonuc) {

      if (surecler.isEmpty()) {
             System.out.println("UYARI: Hic process yok!");
                return;
        }

     int toplamBekleme = 0;
     int toplamDonus = 0;

       int maxBekleme = 0;
       int maxDonus = 0;

     int toplamCpu = 0;
     int toplamSure = 0;

          for (Process p : surecler) {

           
            int donus = p.bitisZamani - p.gelisZamani;

           //formül
            int bekleme = donus - p.cpuSuresi;

            toplamBekleme += bekleme;
            toplamDonus += donus;

            maxBekleme = Math.max(maxBekleme, bekleme);
            maxDonus = Math.max(maxDonus, donus);

            toplamCpu += p.cpuSuresi;
            toplamSure = Math.max(toplamSure, p.bitisZamani);
        }

          sonuc.maxBekleme = maxBekleme;
          sonuc.ortBekleme = (double) toplamBekleme / surecler.size();

          sonuc.maxDonus = maxDonus;
          sonuc.ortDonus = (double) toplamDonus / surecler.size();

        double contextMaliyeti = sonuc.toplamContextSwitch * 0.001;
        sonuc.cpuVerimliligi = toplamCpu / (toplamSure + contextMaliyeti);
     // hroughput hesaplama işlemi yapılır
        int[] zamanlar = {50, 100, 150, 200};

        for (int T : zamanlar) {
            int tamamlanan = 0;

            for (Process p : surecler) {
                if (p.bitisZamani <= T) {
                    tamamlanan++;
                }
            }

            sonuc.throughput.put(T, tamamlanan);
        }

    }
}
