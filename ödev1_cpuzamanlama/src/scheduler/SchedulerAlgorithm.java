package scheduler;

import java.util.List;

public interface SchedulerAlgorithm {
    ScheduleResult calistir(List<Process> surecler);
}
