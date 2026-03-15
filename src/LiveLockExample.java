import java.util.concurrent.locks.ReentrantLock;

public class LiveLockExample {

    public static void main(String[] args) {

        final ReentrantLock lock1 = new ReentrantLock();
        final ReentrantLock lock2 = new ReentrantLock();

        Thread t1 = new Thread(new Runnable() {
            public void run() {

                while (true) {

                    lock1.lock();

                    try {

                        System.out.print("1");

                        try {
                            Thread.sleep(30);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }

                        if (lock2.tryLock()) {

                            try {
                            } finally {
                                lock2.unlock();
                            }

                        } else {
                        }

                    } finally {
                        lock1.unlock();
                    }

                    Thread.yield();
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {

                while (true) {

                    lock2.lock();

                    try {

                        System.out.print("2");

                        try {
                            Thread.sleep(30);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }

                        if (lock1.tryLock()) {

                            try {
                            } finally {
                                lock1.unlock();
                            }

                        } else {
                        }

                    } finally {
                        lock2.unlock();
                    }

                    Thread.yield();
                }
            }
        });

        t1.start();

        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        t2.start();
    }
}