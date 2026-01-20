public class Main {
    public static void main(String[] args) {
        Store store = new Store(10);
        Thread producer1 = new Thread(new Runnable() {
            @Override
            public void run() {
                Producer.produce(store);
            }
        });

        Thread producer2 = new Thread(new Runnable() {
            @Override
            public void run() {
                Producer.produce(store);
            }
        });

        Thread producer3 = new Thread(new Runnable() {
            @Override
            public void run() {
                Producer.produce(store);
            }
        });

        Thread consumer1 = new Thread(new Runnable() {
            @Override
            public void run() {
                Consumer.consume(store);
            }
        });

        Thread consumer2 = new Thread(new Runnable() {
            @Override
            public void run() {
                Consumer.consume(store);
            }
        });

        producer1.start();
        try {
        Thread.sleep((long)(Math.random()*500));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        producer2.start();
        try {
        Thread.sleep((long)(Math.random()*500));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        producer3.start();
        try {
        Thread.sleep((long)(Math.random()*500));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        consumer1.start();
        consumer2.start();

        System.out.println("Store capacity: " + store.getCapacity());   
    }
}