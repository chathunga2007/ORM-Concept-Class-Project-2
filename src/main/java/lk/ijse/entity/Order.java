package lk.ijse.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.sql.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderId;
    private String orderStatus;
    private Date orderDate;
    @Column(precision =  12, scale = 2)
    private BigDecimal orderAmount;

    @ManyToOne
    private Person person;
}
