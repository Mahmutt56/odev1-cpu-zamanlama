package scheduler;
public class Main {

  public static void main(String[] args) {

   String csv = "data/case2.csv";
        if (args.length > 0) {
             csv = args[0];
        }

     System.out.println("THREAD BONUS MODU BASLADI");
      System.out.println("CSV: " + csv + "\n");

   Thread fcfs = new Thread(
              new SchedulerTask("FCFS", new FcfsScheduler(), csv)
        );

     Thread sjf_np = new Thread(
                  new SchedulerTask("SJF_NON_PREEMPTIVE", new SjfNonPreemptiveScheduler(), csv)
        );
  
       Thread sjf_p = new Thread(
                new SchedulerTask("SJF_PREEMPTIVE", new SjfPreemptiveScheduler(), csv)
        );

          Thread pr_np = new Thread(
              new SchedulerTask("PRIORITY_NON_PREEMPTIVE", new PriorityNonPreemptiveScheduler(), csv)
        );

     Thread pr_p = new Thread(
                new SchedulerTask("PRIORITY_PREEMPTIVE", new PriorityPreemptiveScheduler(), csv)
        );

        Thread rr = new Thread(
                new SchedulerTask("ROUND_ROBIN", new RoundRobinScheduler(), csv)
        );

        // threadları aynı anda başlatıyoruz
   fcfs.start();
   sjf_np.start();
   sjf_p.start();
    pr_np.start();
    pr_p.start();
    rr.start();

        
   try {
        fcfs.join();
         sjf_np.join();
         sjf_p.join();
         pr_np.join();
         pr_p.join();
          rr.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nTUM THREADLER TAMAMLANDI ✔");
    }
}
