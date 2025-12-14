package scheduler; 

public class GanttEntry {

public String pid;
  public int baslangic;
   public int bitis;

      public GanttEntry(String pid, int baslangic, int bitis) {
          this.pid = pid;
           this.baslangic = baslangic;
            this.bitis = bitis;
    }

     @Override
     public String toString() {
        return "[" + baslangic + "]--" + pid + "--[" + bitis + "]";
    }
}

