public class Producer {
    private static int i = 0;
    private static synchronized int getNextId() {
            return i++;
    }

    public static void produce(Store s) {
        while(true) {
            try {
                int id = getNextId();
                s.addProduct(new Product(id, "Produit " + id, (long)(Math.random()*10)));
                System.out.println("Produit " + id + " produit par " + Thread.currentThread().getName());
                Thread.sleep((long)(Math.random()*1000));    
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}