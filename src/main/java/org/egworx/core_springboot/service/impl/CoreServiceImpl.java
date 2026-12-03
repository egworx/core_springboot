package org.egworx.core_springboot.service.impl;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import org.egworx.core_springboot.component.NotificationManager;
import org.egworx.core_springboot.dto.CoreDto;
import org.egworx.core_springboot.dto.request.CoreRequestDto;
import org.egworx.core_springboot.exception.InsufficientFundsException;
import org.egworx.core_springboot.exception.CoreItemNotFoundException;
import org.egworx.core_springboot.model.Core;
import org.egworx.core_springboot.repository.CoreCorexRepository;
import org.egworx.core_springboot.repository.CoreCorexResponse;
import org.egworx.core_springboot.repository.file.CoreRepositoryFile;
import org.egworx.core_springboot.repository.CoreRepository;
import org.egworx.core_springboot.service.CoreService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CoreServiceImpl implements CoreService {
    private final CoreRepository coreRepository;
    private final CoreCorexRepository coreCorexRepository;
    private final CoreRepositoryFile coreRepositoryFile;
    private final NotificationManager notificationManager;
    
    public CoreServiceImpl(CoreRepository coreRepository, 
    						CoreCorexRepository coreCorexRepository, 
    						CoreRepositoryFile coreRepositoryFile,
    						NotificationManager notificationManager) {
        this.coreRepository = coreRepository;
        this.coreCorexRepository = coreCorexRepository;
        this.coreRepositoryFile = coreRepositoryFile;
        this.notificationManager = notificationManager;
    }
    
    public Core findByCoreId(Long coreID) {
    	return coreRepository.findByCoreId(coreID).orElseThrow();
    }
    
    public List<Core> findByNameContaining(String name) {
    	return coreRepository.findByNameContaining(name);
    }
    
    public List<Core> getByEmailContainingAndNameContaining(String email, String name) {
    	return coreRepository.getByEmailContainingAndNameContaining(email, name);
    }
	
	public List<Core> findEmailsByLastAmounts(Double lastAmount) {
		return coreRepository.findEmailsByLastAmounts(lastAmount);
	}
	
	public List<Core> findActiveCoreItems(Boolean status, Double lastAmount) {
		return coreRepository.findActiveCoreItems(status, lastAmount);
	}
	
	public List<Core> findCoreItemsByEmailDomain(String domain) {
		return coreRepository.findCoreItemsByEmailDomain(domain);
	}
	
	public List<Core> findCoreItemsByDynamicCriteria(String name, Double lastAmount) {
		return coreRepository.findCoreItemsByDynamicCriteria(name, lastAmount);
	}
	
	public List<CoreCorexResponse> getCoreCorexInfo() {
		return coreCorexRepository.getCoreCorexInfo();
	}
	
	@Transactional
	public void transferMoney(Long fromCoreId, Long toCoreId, Double amount) {
		Core fromCoreAccount = coreRepository.findByCoreId(fromCoreId)
				.orElseThrow(() -> new CoreItemNotFoundException("Core item not found for coreId: " + fromCoreId));
		
		if (fromCoreAccount.getLastAmount() < amount) {
			throw new InsufficientFundsException("Insufficient funds!");	//Rolls back the transaction
		}
		
		fromCoreAccount.setLastAmount(fromCoreAccount.getLastAmount() - amount);
		coreRepository.save(fromCoreAccount);
		
		Core toCoreAccount = coreRepository.findByCoreId(toCoreId)
				.orElseThrow(() -> new CoreItemNotFoundException("Core item not found for coreId: " + toCoreId));
		
		toCoreAccount.setLastAmount(toCoreAccount.getLastAmount() + amount);
		coreRepository.save(toCoreAccount);
		
		// Transaction automatically commits here if no exceptions are thrown
	}
	
	//============ ASYNC OPERATIONS ================================
	
	@Async("taskExecutor")
	public CompletableFuture<String> getFilesystemFile(String path) {
		String contents = coreRepositoryFile.getFilesystemFile(path);
		
		return CompletableFuture.completedFuture(path + ": " + contents);
		
		// else return CompletableFuture.failedFuture(e);
	}
	
	@Async("taskExecutor")
	public CompletableFuture<Void> sendNotifications(String type) {
		notificationManager.sendNotifications(type);
		
		return CompletableFuture.completedFuture(null);
	}
	
	//============ BASIC CRUD (CREATE, READ, UPDATE, DELETE) OPERATIONS ================================
	
	//1. CREATE
	public CoreDto addCoreItem(CoreRequestDto coreRequestDto) {
		Core inCoreItem = new Core(coreRequestDto.getName(), coreRequestDto.getEmail(), coreRequestDto.getLastAmount(), coreRequestDto.getStatus());
		
		Core newCoreItem = coreRepository.save(inCoreItem);
		
		CoreDto coreDto = new CoreDto();
		coreDto.setCoreId(newCoreItem.getCoreId());
		coreDto.setName(newCoreItem.getName());
		coreDto.setEmail(newCoreItem.getEmail());
		coreDto.setLastAmount(newCoreItem.getLastAmount());
		
		return coreDto;
	}
	
	//2. READ (ALL)
	public List<CoreDto> getAllCoreItems() {
		List<Core> coreList = coreRepository.findAll();
		List<CoreDto> coreDtoList = coreList.stream()
				.map(m -> new CoreDto(m.getCoreId(), m.getName(), m.getEmail(), m.getLastAmount(), m.getStatus()))
				.collect(Collectors.toList());
		
		return coreDtoList;
	}
	
	//3. READ
	public CoreDto getCoreItem(Long coreId) {
		Core coreItem = coreRepository.findById(coreId)
				.orElseThrow(() -> new CoreItemNotFoundException("Core not found for coreId: " + coreId));
		
		CoreDto coreDto = new CoreDto();
		
		coreDto.setCoreId(coreItem.getCoreId());
		coreDto.setName(coreItem.getName());
		coreDto.setEmail(coreItem.getEmail());
		coreDto.setLastAmount(coreItem.getLastAmount());
		
		return coreDto;
	}
	
	//4. UPDATE
	public CoreDto updateCoreItem(Long coreId, CoreRequestDto coreRequestDto) {
		Core existingCoreItem = coreRepository.findById(coreId)
				.orElseThrow(() -> new CoreItemNotFoundException("Item not found for coreId: " + coreId));
		
		existingCoreItem.setName(coreRequestDto.getName());
		existingCoreItem.setEmail(coreRequestDto.getEmail());
		existingCoreItem.setLastAmount(coreRequestDto.getLastAmount());
		existingCoreItem.setStatus(coreRequestDto.getStatus());
		
		Core updatedCoreItem = coreRepository.save(existingCoreItem);
		CoreDto coreDto = new CoreDto();
		
		coreDto.setCoreId(updatedCoreItem.getCoreId());
		coreDto.setName(updatedCoreItem.getName());
		coreDto.setEmail(updatedCoreItem.getEmail());
		coreDto.setLastAmount(updatedCoreItem.getLastAmount());
		coreDto.setStatus(updatedCoreItem.getStatus());
		
		return coreDto;
	}
	
	//5. DELETE
	public void deleteCoreItem(Long coreId) {
		Core coreItem = coreRepository.findById(coreId)
				.orElseThrow(() -> new CoreItemNotFoundException("Item not found for coreId: " + coreId));

		coreRepository.delete(coreItem);
	}
}
