package scheduler;

import java.util.List;

public class SchedulerTask implements Runnable {

  private String isim;
  private SchedulerAlgorithm algoritma;
  private String csv;

   public SchedulerTask(String isim, SchedulerAlgorithm algoritma, String csv) {
        this.isim = isim;
        this.algoritma = algoritma;
        this.csv = csv;
    }

    @Override
    public void run() {
        System.out.println(isim + " thread basladi.");

       //cv leri okuyoruz threadlerle
        List<Process> surecler = CsvReader.oku(csv);

        ScheduleResult sonuc = algoritma.calistir(surecler);
        MetricsCalculator.hesapla(surecler, sonuc);

        String dosyaAdi = isim + "_sonuc.txt";
        ResultWriter.yaz(dosyaAdi, sonuc);

        System.out.println(isim + " thread bitti.");
    }
}
