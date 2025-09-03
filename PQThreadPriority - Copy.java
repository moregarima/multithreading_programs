import java. lang.*;


 class P extends Thread
      { public void run(){ 
              System.out.println("INSIDE THREAD P");
              System.out.println("EXIT FROM THREAD P");
       }
}

 class Q extends Thread{
         public void run(){
           System.out.println("INSIDE THREAD Q");
            System.out.println("EXIT FROM THREAD Q"); }
 }



 public class PQThreadPriority 
{
    public static void main(String args[])

   { 

         P Threadp = new P();
         Q ThreadQ = new Q();

   system.out.println("GARIMA MORE");

   system.out.println("THREAD P starded...");
   THREADP.start();

   system.out.println("Priority of thread Q ="+ThreadQ.getPriority());
   System.out.println("THREAD Q STARTED");
    THREADQ.start();


    System.out.println("Priority of thread P ="+Threadp.getpriority());
    system.out.println("End OF MAIN THREAD ");

  }
}
