package dev.sule.template.repositories.authorization;

import dev.sule.template.models.entities.authorization.Permission;
import dev.sule.template.models.enums.definitions.StatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {
    Optional<Permission> findByNameAndGroupName(String name, String groupName);


    List<Permission> findByStatus(int status);

    @Query("SELECT p FROM Permission p WHERE p.status = :status")
    List<Permission> findAllByStatus(@Param("status") StatusEnum status);

}
