package com.example.bai02_ss13.service;

import com.example.bai02_ss13.model.Order;
import com.example.bai02_ss13.model.OrderStatus;
import com.example.bai02_ss13.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final SessionFactory sessionFactory;

    public OrderService(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void cancelOrder(Long orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("Ma don hang khong hop le");
        }

        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            Order order = session.get(Order.class, orderId);
            if (order == null) {
                throw new OrderNotFoundException(orderId);
            }

            Product product = order.getProduct();
            if (product == null) {
                throw new IllegalStateException("Don hang khong co san pham de hoan kho");
            }

            order.setStatus(OrderStatus.CANCELLED);
            session.merge(order);

            product.setStock(product.getStock() + order.getQuantity());
            session.merge(product);

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        }
    }
}

