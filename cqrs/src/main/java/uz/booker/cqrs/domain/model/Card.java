package uz.booker.cqrs.domain.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;

import java.util.List;
import java.util.UUID;

import static org.hibernate.type.SqlTypes.VARCHAR;

@Getter
@Setter
@Entity
@Table(name = "cards")
@NoArgsConstructor
public class Card {

    @Id
    @GeneratedValue
    @JdbcTypeCode(VARCHAR)
    private UUID id;

    private String number;

    private String date;

    private String cvv;

    @OneToMany
    @JoinTable(
            joinColumns = @JoinColumn(name = "card_id"),
            inverseJoinColumns = @JoinColumn(name = "transaction_id")
    )
    private List<Transaction> transactions;

    @ManyToOne
    private Account account;

    public Card(Account account) {
        this.account = account;
    }
}
