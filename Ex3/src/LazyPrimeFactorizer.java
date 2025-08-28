public class LazyPrimeFactorizer implements Runnable {
    private int numberArray;

    public LazyPrimeFactorizer(int numberArray) {
        this.numberArray = numberArray;
    }
    @Override
    public void run() {
        int numberCheck = 2;
        while (numberCheck < numberArray) {
            boolean isPrime = true;
            for (int i = 2; i < numberCheck -1; i++) {
                if ( numberCheck % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println("Lazy: "+numberCheck);
            }
            numberCheck++;
        }
    }
}
