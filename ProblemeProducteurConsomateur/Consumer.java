public class Consumer{
    public static void consume(Store s) {
        while (true) {      
            try {
                int id = (int)(Math.random() * s.getCapacity());
                Product suppProduit = s.getProduct(id);
                if (suppProduit != null) {
                    String name = suppProduit.getName();
                    s.removeProduct(suppProduit);
                    System.out.println(name + " consommé par " + Thread.currentThread().getName());
                }
            } catch (InterruptedException e) {
                    e.printStackTrace();
            }
            
        }
    }
}