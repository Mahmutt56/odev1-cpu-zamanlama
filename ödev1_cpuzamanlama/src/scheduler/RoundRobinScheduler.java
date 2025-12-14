package scheduler;


import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class RoundRobinScheduler implements SchedulerAlgorithm {
     // quantum değerini 4 alalım
    private int quantum = 4; 

    @Override
    public ScheduleResult calistir(List<Process> surecler) {

        ScheduleResult sonuc = new ScheduleResult();
        Queue<Process> kuyruk = new LinkedList<>();
        int zaman = 0;

        kuyruk.addAll(surecler);
        Process onceki = null;

        while (!kuyruk.isEmpty()) {

            Process p = kuyruk.poll();

            if (p.baslamaZamani == -1)
                p.baslamaZamani = zaman;

            int calisma = Math.min(quantum, p.kalanSure);

            if (onceki != null && onceki != p)
                sonuc.toplamContextSwitch++;

            sonuc.gantt.add(new GanttEntry(p.pid, zaman, zaman + calisma));

            zaman += calisma;
            p.kalanSure -= calisma;

            if (p.kalanSure > 0) {
                kuyruk.add(p);
            } else {
                p.bitisZamani = zaman;
            }

            onceki = p;
        }

        return sonuc;
    }
}
