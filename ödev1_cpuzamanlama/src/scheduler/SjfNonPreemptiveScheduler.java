package scheduler;

import java.util.ArrayList;
import java.util.List;

public class SjfNonPreemptiveScheduler implements SchedulerAlgorithm {

    @Override
    public ScheduleResult calistir(List<Process> surecler) {

        ScheduleResult sonuc = new ScheduleResult();
        List<Process> bekleyen = new ArrayList<>(surecler);
        List<Process> hazir = new ArrayList<>();
 int zaman = 0;
   Process onceki = null;

   while (!bekleyen.isEmpty() || !hazir.isEmpty()) {

      for (Process p : new ArrayList<>(bekleyen)) {
         if (p.gelisZamani <= zaman) {
                 hazir.add(p);
                    bekleyen.remove(p);
                }
            }

        if (hazir.isEmpty()) {
                zaman++;
                continue;
            }

            hazir.sort((a, b) -> Integer.compare(a.cpuSuresi, b.cpuSuresi));
            Process p = hazir.remove(0);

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
