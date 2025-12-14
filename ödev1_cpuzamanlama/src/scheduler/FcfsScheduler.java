package scheduler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FcfsScheduler implements SchedulerAlgorithm {

    @Override
 public ScheduleResult calistir(List<Process> surecler) {

  ScheduleResult sonuc = new ScheduleResult();
  List<Process> liste = new ArrayList<>(surecler);

  liste.sort(Comparator.comparingInt(p -> p.gelisZamani));

   int zaman = 0;
    Process onceki = null;

    for (Process p : liste) {

    if (zaman < p.gelisZamani) {
    	sonuc.gantt.add(new GanttEntry("IDLE", zaman, p.gelisZamani));
        zaman = p.gelisZamani;
            }

      if (onceki != null)
       sonuc.toplamContextSwitch++;

       p.baslamaZamani = zaman;
        p.bitisZamani = zaman + p.cpuSuresi;

          sonuc.gantt.add(new GanttEntry(p.pid, p.baslamaZamani, p.bitisZamani));

           
         zaman = p.bitisZamani;
            onceki = p;
        }

         return sonuc;
    }
}
