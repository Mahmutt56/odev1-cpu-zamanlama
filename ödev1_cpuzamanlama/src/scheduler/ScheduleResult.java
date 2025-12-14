package scheduler;
import java.util.Map;
import java.util.HashMap;

import java.util.ArrayList;
import java.util.List;

public class ScheduleResult {

   List<GanttEntry> gantt = new ArrayList<>();

  public int maxBekleme;
   public double ortBekleme;

      public int maxDonus;
        public double ortDonus;

    public int toplamContextSwitch;
    public double cpuVerimliligi;
    public Map<Integer, Integer> throughput = new HashMap<>();

}
