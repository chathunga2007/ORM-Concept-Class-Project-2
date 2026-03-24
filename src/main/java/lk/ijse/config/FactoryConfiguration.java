package lk.ijse.config;

import lk.ijse.entity.Order;
import lk.ijse.entity.Person;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

//HibernateUtil
//global accessible single instance - singleton
public class FactoryConfiguration {
    private static FactoryConfiguration factoryConfiguration;
    //thread-safe
    //Heavyweight
    //singleton used
    //db connection, mapping maintain
    //session
    private SessionFactory sessionFactory; // session

    public FactoryConfiguration() {
        // Hibernate Bootstrapping & Schema Strategies(Start)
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
        //non-thread safe
        //lightweight
        //for db operations
        //1st level caching
        //2 nd level cashing self study
        return sessionFactory.openSession();
    }
}