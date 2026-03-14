package com.martin.FinancialGame.data.repositories;

import com.martin.FinancialGame.data.models.Player;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PlayerRepository extends MongoRepository<Player, String> {
}
