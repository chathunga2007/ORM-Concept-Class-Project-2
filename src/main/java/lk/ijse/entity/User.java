package lk.ijse.entity;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
//@Getter
//@Setter
//@ToString

@Data //getter+setter+tostring

@Builder

@Entity
@Table(name = "user_table")
public class User {
    @Id //PRIMARY KEY
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //IDENTITY - DB's auto-increment
    //AUTO - Best strategy based on DB
    //SEQUENCE - (C001, C002) database sequence
    //TABLE - Uses a separate table to maintain ID keys
    //UUID - D324fd-cdcdw5-ef4f3re
    private int id;
    @Column(name = "user_name",  nullable = false, unique = true, length = 50)
    private String username;
    private String email;
    private String address;
    @Column(precision =  12, scale = 2)
    private BigDecimal salary;

    @OneToOne(mappedBy = "user")
    private NIC nic;

    //Inverse side
}
