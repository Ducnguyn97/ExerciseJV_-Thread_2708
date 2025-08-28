public class NumberGenerator extends Thread implements Runnable {

    @Override
    public void run() {
        try{
            for(int i = 0; i < 10 ; i++){
                System.out.println(getName()+" Printing number: "+ i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }
        System.out.println("Thread run is over");

    }
}
