package com.example.it210ss14b3.service;

package com.example.flashsale.service;

import com.example.flashsale.config.HibernateUtils;
import com.example.flashsale.entity.Order;
import com.example.flashsale.entity.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class FlashSaleService {

    public void buyNow(Long productId) {

        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            // 1. Begin transaction
            tx = session.beginTransaction();

            // 2. Load product
            Product product = session.get(Product.class, productId);

            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại");
            }

            // 3. Check stock
            if (product.getStock() <= 0) {
                System.out.println("Hết hàng!");
                return;
            }

            // 4. Trừ kho
            product.setStock(product.getStock() - 1);

            // 5. Tạo order
            Order order = new Order();
            order.setProductId(productId);
            order.setQuantity(1);
            order.setStatus("SUCCESS");

            session.save(order);

            // 6. Commit (Hibernate check version ở đây)
            tx.commit();

            System.out.println("Mua thành công!");

        } catch (org.hibernate.StaleObjectStateException |
                 jakarta.persistence.OptimisticLockException e) {

            if (tx != null) tx.rollback();

            System.out.println("Hệ thống đang bận, vui lòng thử lại sau");

        } catch (Exception e) {

            if (tx != null) tx.rollback();

            System.out.println("Lỗi: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}