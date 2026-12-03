package org.egworx.core_springboot.repository;

import java.util.List;

import org.egworx.core_springboot.model.Core;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CoreCorexRepository extends JpaRepository<Core, Long> {
	@Query("SELECT c.name AS coreName, c.email AS coreEmail, cx.name AS corexName FROM Core c JOIN Corex cx ON c.coreId = cx.corexId")
	List<CoreCorexResponse> getCoreCorexInfo();
}
