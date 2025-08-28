public class OddThread extends Thread  implements Runnable{

    private int number;
    public OddThread(int number) {
        this.number = number;
    }
    @Override
    public void run() {
        System.out.println("OddThread is running");
        for (int i = 1; i <= number; i++) {
            if(i%2 != 0 ){
                System.out.println("Odd number is " + i);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    System.out.println("Thread interrupted");
                }
            }
        }
    }
}
