public class EvenThread extends Thread implements Runnable {

    private int number;

    public EvenThread(int number) {
        this.number = number;
    }
    @Override
    public void run() {
        System.out.println("EvenThread is running");
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                System.out.println("Even number is " + i);
                try {
                    Thread.sleep(15);
                } catch (InterruptedException e) {
                    System.out.println("Thread interrupted");;
                }
            }
        }

    }
}
