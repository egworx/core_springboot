package org.egworx.core_springboot.service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.egworx.core_springboot.dto.CoreDto;
import org.egworx.core_springboot.dto.request.CoreRequestDto;
import org.egworx.core_springboot.model.Core;
import org.egworx.core_springboot.repository.CoreCorexResponse;

public interface CoreService {
	public Core findByCoreId(Long coreId);
	
	public List<Core> findByNameContaining(String name);
	
	public List<Core> getByEmailContainingAndNameContaining(String email, String name);
	
	public List<Core> findEmailsByLastAmounts(Double lastAmount);
	
	public List<Core> findActiveCoreItems(Boolean status, Double lastAmount);
	
	public List<Core> findCoreItemsByEmailDomain(String domain);
	
	public List<Core> findCoreItemsByDynamicCriteria(String name, Double lastAmount);
	
	public List<CoreCorexResponse> getCoreCorexInfo();
	
	public void transferMoney(Long fromCoreId, Long toCoreId, Double amount);
	
	//============ ASYNC OPERATIONS ================================
	
	public CompletableFuture<String> getFilesystemFile(String path);
	
	public CompletableFuture<Void> sendNotifications(String type);
	
	//============ BASIC CRUD (CREATE, READ, UPDATE, DELETE) OPERATIONS ================================
	
	//1. CREATE
	public CoreDto addCoreItem(CoreRequestDto coreDto);
	
	//2. READ (ALL)
	public List<CoreDto> getAllCoreItems();
	
	//3. READ
	public CoreDto getCoreItem(Long mcoreId);
	
	//4. UPDATE
	public CoreDto updateCoreItem(Long coreId, CoreRequestDto coreRequestDto);
	
	//5. DELETE
	public void deleteCoreItem(Long coreId);
}
