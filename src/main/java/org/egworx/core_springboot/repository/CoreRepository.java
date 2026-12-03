package org.egworx.core_springboot.repository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import org.egworx.core_springboot.model.Core;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface CoreRepository extends JpaRepository<Core, Long>, CustomCoreRepository {
	Optional<Core> findByCoreId(Long coreId);
	
	List<Core> findByNameContaining(String name);
	
	List<Core> getByEmailContainingAndNameContaining(String email, String name);
	
	// Using positional parameters (?1)
    @Query("SELECT c FROM Core c WHERE c.lastAmount > ?1")
    List<Core> findEmailsByLastAmounts(Double lastAmount);

    // Using named parameters (:status) with @Param
    @Query("SELECT c FROM Core c WHERE c.status = :status AND c.email LIKE :email")
    List<Core> findActiveCoreItems(@Param("status") Boolean status, @Param("lastAmount") Double lastAmount);
    
    // Using a native query
    @Query(value="SELECT * FROM core WHERE email LIKE %:domain%", nativeQuery=true)
    List<Core> findCoreItemsByEmailDomain(@Param("domain") String domain);
}
