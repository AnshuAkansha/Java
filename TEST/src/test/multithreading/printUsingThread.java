package test.multithreading;

import java.util.concurrent.atomic.AtomicInteger;

public class printUsingThread {
    static AtomicInteger counter = new AtomicInteger();
    public static void main(String[] args)
    {
        Runnable task = () -> {
            while(true)
            {
                int number = counter.getAndIncrement();
                if(number>100)
                {
                    break;
                }
                System.out.println(Thread.currentThread().getName()+"->"+number);
            }
        };
        Thread t1 = new Thread(task,"thread-1");
        Thread t2 = new Thread(task,"thread-2");
        t1.start();
        t2.start();
    }
}
/*
* print 1-100 using threads
* */