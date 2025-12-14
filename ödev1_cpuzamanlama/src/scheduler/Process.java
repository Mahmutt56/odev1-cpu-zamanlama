package scheduler;

public class Process {

  public String pid;
   public int gelisZamani;
    public int cpuSuresi;
     public int oncelik;

   
  public int kalanSure;

  
    public int baslamaZamani = -1;
    public int bitisZamani = -1;

    public Process(String pid, int gelisZamani, int cpuSuresi, int oncelik) {
        this.pid = pid;
        this.gelisZamani = gelisZamani;
        this.cpuSuresi = cpuSuresi;
        this.oncelik = oncelik;
        this.kalanSure = cpuSuresi; 
    }
}
