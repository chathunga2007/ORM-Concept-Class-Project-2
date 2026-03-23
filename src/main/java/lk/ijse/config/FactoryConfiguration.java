package lk.ijse.config;

import lk.ijse.entity.Order;
import lk.ijse.entity.Person;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

// HibernateUtill
//    global accessible single instance - singleton
public class FactoryConfiguration {
    private static FactoryConfiguration factoryConfiguration;
    private SessionFactory sessionFactory; // session

    public FactoryConfiguration() {
        // Hibernate Bootstrapping & Schema Strategies
        Configuration configuration = new Configuration();
        configuration.configure("hibernet.cfg.xml");

//        configuration.addAnnotatedClass(User.class);
//        configuration.addAnnotatedClass(NIC.class);
        configuration.addAnnotatedClass(Person.class);
        configuration.addAnnotatedClass(Order.class);

        sessionFactory = configuration.buildSessionFactory();
    }

    public static FactoryConfiguration getInstance() {
        return factoryConfiguration == null ? new FactoryConfiguration() : factoryConfiguration;
//                factoryConfiguration;
    }

    public Session getSession() {
        return sessionFactory.openSession();
    }
}