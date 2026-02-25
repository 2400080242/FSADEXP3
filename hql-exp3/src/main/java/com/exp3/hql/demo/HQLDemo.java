import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.exp3.hql.entity.Product;
import com.exp3.hql.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        // Sort by quantity descending
        Query<Product> q1 = session.createQuery(
                "FROM Product p ORDER BY p.quantity DESC", Product.class);

        List<Product> products = q1.list();

        System.out.println("=== Products Sorted by Quantity (DESC) ===");

        for (Product p : products) {
            System.out.println(p.getName() + " - Quantity: " + p.getQuantity());
        }

        session.close();
        factory.close();
    }
}