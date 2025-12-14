package scheduler;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

  public static List<Process> oku(String yol) {

   List<Process> liste = new ArrayList<>();

 try (BufferedReader br = new BufferedReader(new FileReader(yol))) {

   String satir;

  while ((satir = br.readLine()) != null) {

        String[] p = satir.split(",");
// 4 sütün olmalı yoksa burayı atlarız
        
    if (p.length < 4)
            continue;

    try {
    String pid = p[0].trim();

    int gelisZamani = (int) Double.parseDouble(p[1].trim());
      int cpuSuresi = (int) Double.parseDouble(p[2].trim());

     String oncelikStr = p[3].trim().toLowerCase();
      int oncelik;

            switch (oncelikStr) {
                case "high":
                    oncelik = 1;
                    break;
                case "medium":
                    oncelik = 2;
                    break;
                case "low":
                    oncelik = 3;
                    break;
                default:
                    oncelik = Integer.parseInt(oncelikStr);
            }

            liste.add(new Process(pid, gelisZamani, cpuSuresi, oncelik));

        } catch (Exception e) {
           
            continue;
        }
    }

} catch (Exception e) {
    System.out.println("CSV okuma hatası: " + e.getMessage());
}

return liste;
}
}
       
               