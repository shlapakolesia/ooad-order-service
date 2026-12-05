package ua.edu.ucu.apps.orders.order;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.List;
import ua.edu.ucu.apps.orders.delivery.Delivery;
import ua.edu.ucu.apps.orders.payment.Payment;

public class Order {
    private static final AtomicLong NEXT_ID = new AtomicLong();
    private final long id = NEXT_ID.getAndIncrement();
    private final List<Item> items = new ArrayList<>();
    private final List<OrderObserver> observers = new ArrayList<>();
    private Payment payment;
    private Delivery delivery;
    private OrderStatus status = OrderStatus.NEW;
    private String trackingNote;

    public long getId() {
        return id;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public List<Item> getItems() {
        return List.copyOf(items);
    }

    public void setPaymentStrategy(Payment payment) {
        this.payment = payment;
    }

    public void setDeliveryStrategy(Delivery delivery) {
        this.delivery = delivery;
    }

    public double calculateTotalPrice() {
        return items.stream().mapToDouble(Item::price).sum();
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getTrackingNote() {
        return trackingNote;
    }

    public void subscribe(OrderObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void unsubscribe(OrderObserver observer) {
        observers.remove(observer);
    }

    private void setStatus(OrderStatus newStatus) {
        if (status != newStatus) {
            status = newStatus;
            for (OrderObserver observer : List.copyOf(observers)) {
                observer.update(this, newStatus);
            }
        }
    }

    /** Pays, then delivers, notifying observers of each status. Returns false if the payment is declined. */
    public boolean processOrder() {
        if (items.isEmpty() || payment == null || delivery == null) {
            throw new IllegalStateException("Items, payment and delivery are required");
        }
        if (status == OrderStatus.SHIPPED) {
            return true;
        }
        if (status != OrderStatus.PAID) {
            if (!payment.pay(calculateTotalPrice())) {
                setStatus(OrderStatus.PAYMENT_FAILED);
                return false;
            }
            setStatus(OrderStatus.PAID);
        }
        trackingNote = delivery.deliver(getItems());
        setStatus(OrderStatus.SHIPPED);
        return true;
    }
}
