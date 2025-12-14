package scheduler;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ResultWriter {

    public static void yaz(String dosya, ScheduleResult s) {

       try (PrintWriter pw = new PrintWriter(new FileWriter(dosya))) {

           
            pw.println("=== ZAMAN TABLOSU ===");
            for (GanttEntry g : s.gantt) {
                pw.println(g);
            }

          
     pw.println();
     pw.println("Toplam Context Switch: " + s.toplamContextSwitch);

      pw.println("Max Waiting Time: " + s.maxBekleme);
      pw.println("Average Waiting Time: " + s.ortBekleme);

       pw.println("Max Turnaround Time: " + s.maxDonus);
       pw.println("Average Turnaround Time: " + s.ortDonus);

        pw.println("CPU Verimliligi: " + s.cpuVerimliligi);

            
            pw.println();
            pw.println("=== THROUGHPUT ===");

    if (s.throughput == null || s.throughput.isEmpty()) {
            pw.println("Throughput hesaplanmadi.");
        } else {
             List<Integer> anahtarlar = new ArrayList<>(s.throughput.keySet());
               Collections.sort(anahtarlar);

        for (int T : anahtarlar) {
                pw.println("T = " + T + " -> " + s.throughput.get(T) + " is");
                }
            }

        } catch (Exception e) {
            System.out.println("Dosya yazma hatası: " + e.getMessage());
        }
    }
}
