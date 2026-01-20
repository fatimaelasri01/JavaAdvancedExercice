import java.util.ArrayList;

public class Store {
    private int capacity;
    private ArrayList<Product> products;

    public Store(int capacity) {
        this.capacity = capacity;
        this.products = new ArrayList<>();
    }

    public int getCapacity() {
        return this.capacity;
    }

    public synchronized Product getProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id)
                return p;
        }
        return null;
    }

    private boolean isFull() {
        return this.products.size() == this.capacity;
    }

    private boolean isEmpty() {
        return this.products.isEmpty();
    }

    public synchronized void addProduct(Product newProduct) throws InterruptedException {
        while(isFull())
            wait();
        products.add(newProduct);
        notifyAll();
    }

    public synchronized void removeProduct(Product product) throws InterruptedException {
        while(isEmpty())
            wait();
        products.remove(product);
        notifyAll();
    }

}