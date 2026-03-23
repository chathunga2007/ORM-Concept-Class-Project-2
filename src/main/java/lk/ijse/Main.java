package lk.ijse;

import lk.ijse.config.FactoryConfiguration;
import lk.ijse.entity.Order;
import lk.ijse.entity.Person;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        User user = User.builder()
//                .address("Galle")
//                .email("abc@gmail.com")
//                .build();
//
//        System.out.println(user);

        Person person = new Person();
        person.setName("Ivan");

        Order order1 = new Order();
        order1.getOrderDate();

        Order order2 = new Order();
        order2.getOrderDate();

        List<Order> orderList = new ArrayList<>();
        orderList.add(order1);
        orderList.add(order2);

        Session session = FactoryConfiguration.getInstance().getSession();
        Transaction transaction = session.beginTransaction();
        session.persist(person);
        transaction.commit();
        session.close();

//        FactoryConfiguration.getInstance();
    }
}