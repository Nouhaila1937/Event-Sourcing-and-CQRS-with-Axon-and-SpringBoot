package org.example.demoescqrsaxon.query.repositories;
 import org.example.demoescqrsaxon.query.entities.Operation;
 import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationRepository extends JpaRepository<Operation, Long> {
}