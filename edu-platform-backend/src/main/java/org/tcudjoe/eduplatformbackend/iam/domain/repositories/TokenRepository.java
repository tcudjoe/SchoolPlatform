package org.tcudjoe.eduplatformbackend.iam.domain.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tcudjoe.eduplatformbackend.iam.domain.model.Token;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {
}
