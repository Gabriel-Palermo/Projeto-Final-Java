import java.util.concurrent.BlockingQueue;


public class OrderProcessor implements Runnable {
private final BlockingQueue<Order> queue;
private final long processingMillis;
private volatile boolean running = true;


public OrderProcessor(BlockingQueue<Order> queue, long processingMillis) {
    this.queue = queue;
        this.processingMillis = processingMillis;
    }


    public void stop() { running = false; }


    @Override
    public void run() {
        while (running) {
            try {
                Order order = queue.take(); // waits until available
                order.setStatus(OrderStatus.PROCESSANDO);
                System.out.println("[Processor] Processando pedido id=" + order.getId());
                Thread.sleep(processingMillis);
                order.setStatus(OrderStatus.FINALIZADO);
                System.out.println("[Processor] Finalizado pedido id=" + order.getId());
                } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}