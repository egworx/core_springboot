package org.egworx.core_springboot.repository;

import java.util.List;

import org.egworx.core_springboot.model.Core;

public interface CustomCoreRepository {
	List<Core> findCoreItemsByDynamicCriteria(String name, Double lastAmount);
}
