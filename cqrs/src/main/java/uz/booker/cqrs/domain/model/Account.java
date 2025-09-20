package uz.booker.cqrs.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;

import java.math.BigDecimal;
import java.util.UUID;

import static org.hibernate.type.SqlTypes.VARCHAR;

@Getter
@Setter
@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue
    @JdbcTypeCode(VARCHAR)
    private UUID id;

    private String number;

    private BigDecimal balance;
}
