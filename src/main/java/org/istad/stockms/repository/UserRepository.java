package org.istad.stockms.repository;


import org.istad.stockms.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User , UUID> {
    @Query(
            value = """ 
                    select exists(
                    from User as u
                    where u.name = ?1
                    )""",
            nativeQuery = false
    )
    Boolean checkName(String name);

    Optional<User> findByName(String name);
    Optional<User> findByEmail(String email);
    Optional<User> findByNameAndIsActive (String name , Boolean isActive);
    List<User> findByIsActive (Boolean isActive);
    boolean existsByName(String name);


}
