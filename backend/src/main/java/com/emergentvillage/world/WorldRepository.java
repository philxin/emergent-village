package com.emergentvillage.world;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface WorldRepository extends JpaRepository<WorldState, Long> {
    Optional<WorldState> findFirstByOrderByTurnNumberDesc();
}
