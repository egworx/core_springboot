package org.egworx.core_springboot.repository;

import java.util.List;
import org.egworx.core_springboot.model.Core;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

public class CustomCoreRepositoryImpl implements CustomCoreRepository {
	@PersistenceContext
	private EntityManager entityManager;
	
	@Override
	public List<Core> findCoreItemsByDynamicCriteria(String name, Double lastAmount) {
		StringBuilder jpql = new StringBuilder("SELECT c FROM Core c WHERE c.status=true");
		
		if (name != null) jpql.append(" AND c.name LIKE :name");
		if (lastAmount != 0.0) jpql.append(" AND c.lastAmount >= :lastAmount");
		
		TypedQuery<Core> query = entityManager.createQuery(jpql.toString(), Core.class);
		
		if (name != null) query.setParameter("name", "%" + name + "%");
		if (lastAmount != null) query.setParameter("lastAmount", lastAmount);
		
		return query.getResultList();
	}
}