public class DeadLockExample {

    public static void main(String[] args) {

        final Object lock1 = new Object();
        final Object lock2 = new Object();

        Thread t1 = new Thread(new Runnable() {
            public void run() {

                while (true) {

                    synchronized (lock1) {

                        System.out.print("1");

                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }

                        synchronized (lock2) {
                        }
                    }
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {

                while (true) {

                    synchronized (lock2) {

                        System.out.print("2");

                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }

                        synchronized (lock1) {
                        }
                    }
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