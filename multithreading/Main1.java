package multithreading;
public class Main1 {
    public static void main(String[] args) throws InterruptedException {
        Consumer counter=new Consumer();
        Thread thread1 =new Thread(()->{
            for (int i = 0; i <120; i++) {
                counter.increment();
            }
        });
        Thread thread2 =new Thread(()->{
            for (int i = 0; i <120; i++) {
                counter.increment();
            }
        });
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println(counter.getCount());
    }
}


