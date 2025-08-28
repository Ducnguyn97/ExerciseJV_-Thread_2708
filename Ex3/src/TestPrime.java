public class TestPrime {
    public static void main(String[] args) {
        LazyPrimeFactorizer lazyPrimeFactorizer = new LazyPrimeFactorizer(20);
        OptimizedPrimeFactorization  optimizedPrimeFactorization =new OptimizedPrimeFactorization(20);

        Thread t1 = new  Thread(lazyPrimeFactorizer);
        Thread t2 = new Thread(optimizedPrimeFactorization);
        t1.start();
        t2.start();
    }
}
