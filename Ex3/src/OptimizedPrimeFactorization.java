public class OptimizedPrimeFactorization implements Runnable {
    private int numberArray;

    public OptimizedPrimeFactorization(int numberArray) {
        this.numberArray = numberArray;
    }

    @Override
    public void run() {
        int numberCheck = 2;
        while (numberCheck < numberArray) {
            if(isPrime(numberCheck)) {
                System.out.println("Optimized: " + numberCheck);
            }
            numberCheck++;
        }
    }
    public boolean isPrime(int numberCheck) {
       if(numberCheck < 2){
           return false;
       }
       if(numberCheck  == 2){
           return true;
       }
       if(numberCheck % 2 == 0){
           return false;
       }
       for(int i = 3; i*i <= numberCheck; i+=2){
           if(numberCheck % i == 0){
               return false;
           }
       }
       return true;
    }

}
