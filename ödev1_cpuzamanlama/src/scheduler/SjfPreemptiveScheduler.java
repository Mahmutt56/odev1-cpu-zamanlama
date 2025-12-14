package scheduler;

import java.util.ArrayList;
import java.util.List;

public class SjfPreemptiveScheduler implements SchedulerAlgorithm {

    @Override
    public ScheduleResult calistir(List<Process> surecler) {

        ScheduleResult sonuc = new ScheduleResult();
        List<Process> liste = new ArrayList<>(surecler);
  int zaman = 0;
     Process calisan = null;

        while (!liste.isEmpty()) {

            Process secilen = null;

            for (Process p : liste) {
                if (p.gelisZamani <= zaman) {
                    if (secilen == null || p.kalanSure < secilen.kalanSure) {
                        secilen = p;
                    }
                }
            }

            if (secilen == null) {
                zaman++;
                continue;
            }

            if (calisan != secilen) {
                if (calisan != null)
                    sonuc.toplamContextSwitch++;
                sonuc.gantt.add(new GanttEntry(secilen.pid, zaman, zaman + 1));
            }

            secilen.kalanSure--;
            zaman++;

            if (secilen.kalanSure == 0) {
                secilen.bitisZamani = zaman;
                liste.remove(secilen);
            }

            calisan = secilen;
        }

        return sonuc;
    }
}
