package multithreading;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Consumer {
    Lock lock=new ReentrantLock();
    private  int count=0;
    public void increment(){
        try {
            lock.lock();
            count++;
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }
    }
    public  int getCount(){
        return  count;
    }
}
