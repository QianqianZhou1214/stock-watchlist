package qianqian.zhou.watchlistbackend.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

/**
 * Entity class represents a stock added to the user Watchlist.(table in database for persistence)
 *
 * Contains info of a stock (company name, symbol, current price).
 *
 * Assumption: User management has not implemented yet.
 */
@Getter
@Setter
@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Watchlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;

    private String symbol;

    private double currentPrice;

}
