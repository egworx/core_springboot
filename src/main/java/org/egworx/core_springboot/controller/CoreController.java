package org.egworx.core_springboot.controller;

import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import org.egworx.core_springboot.dto.CoreDto;
import org.egworx.core_springboot.dto.request.CoreRequestDto;
import org.egworx.core_springboot.dto.request.TransferFormRequest;
import org.egworx.core_springboot.repository.CoreCorexResponse;
import org.egworx.core_springboot.service.CoreService;
import org.egworx.core_springboot.validation.OnCreate;
import org.egworx.core_springboot.validation.OnUpdate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.constraints.Pattern;

@RestController
@Validated
@RequestMapping("/core/v1")
public class CoreController {
	private final CoreService coreService;
	List<String> list = new ArrayList<String>(Arrays.asList("One", "Two", "Three", "Four"));
	String string = "Norway";
	@Value("${spring.datasource.driver-class-name}")
	String datasourceDriverclassname;
	
	public CoreController(CoreService coreService) {
		this.coreService = coreService;
	}
	
	@GetMapping("/public/operation/search")
    public ResponseEntity<List<CoreCorexResponse>> searchCoreItems() {		
		//ResponseEntity.status(HttpStatus.OK).body(coreService.getCoreCorexInfo());
		return ResponseEntity.ok(coreService.getCoreCorexInfo());
    }
	
	@GetMapping("/public/operation/query")
	public ResponseEntity<String> getQuery(@RequestParam String name, @RequestParam String Id) {
		return ResponseEntity.ok("NAME: " + name + "; Id: " + Id + "====" + datasourceDriverclassname);
	}
	
	@GetMapping("/public/operation/object")
	public ResponseEntity<List<String>> getStringList() {
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("/public/operation/status/{status}")
	public ResponseEntity<String> setStatus(@PathVariable String status) {
		return ResponseEntity.status(HttpStatus.CREATED).body("Status: " + status + " is now set!");
	}
	
	@GetMapping("/public/operation/header/{header}")
	public ResponseEntity<String> setHeader(@PathVariable String header) {
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.add("Custom-Header", header);
		return ResponseEntity.ok().headers(httpHeaders).body("Header: " + header + " is now set!");
	}
	
	@GetMapping("/public/operation/bad-request")
	public ResponseEntity<String> badRequest() {
		//return ResponseEntity.badRequest().build();
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid request!");
	}
	
	@GetMapping("/public/operation/no-content")
	public ResponseEntity<String> noContent() {
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/public/operation/custom-response")
	public ResponseEntity<Map<String, String>> customResponse() {
		Map<String, String> responseBody = Map.of("X-1-Header", "X-1-Header", "X-2-Header", "X-2-Header", "X-3-Header", "X-3-Header");
		
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.header("X-1-Header", "X-1-Header")
				.header("X-2-Header", "X-2-Header")
				.header("X-3-Header", "X-3-Header")
				.body(responseBody);
	}
	
	@PostMapping("/operation/transfer")
	public ResponseEntity<?> transferMoney(@RequestBody TransferFormRequest transferFormRequest) {
		try {
			coreService.transferMoney(transferFormRequest.getFromCoreId(), transferFormRequest.getToCoreId(), transferFormRequest.getAmount());
			
			return ResponseEntity.ok(null);
		} catch (Exception e) {
			return ResponseEntity.badRequest().body("Transaction failed: " + e.getMessage());
		}
	}
	
	/* 
	 * Async operation.
	 */
	@GetMapping("/operation/file")
	//public CompletableFuture<ResponseEntity<String>> getFile() {
	public CompletableFuture<String> getFile() {
		String path = "/Users/evangiannopoulos/_workspace/_dev/_testfiles/CoreAsync.txt";
		
		return coreService.getFilesystemFile(path);
				//.thenApply(data -> ResponseEntity.ok(data))
				//.exceptionally(ex -> ResponseEntity.status(500).body("Error: " + ex.getMessage()));
	}
	
	@GetMapping("/public/operation/notification/{type}")
	public CompletableFuture<Void> sendNotifications(
			@PathVariable 
			@Pattern(
					regexp = "^(email|rest|soap|kafka)$",
					message = "Invalid status. Allowed values are: email, rest, soap, kafka"
					) String type) {
		//coreService.sendNotifications(type);
		
		return coreService.sendNotifications(type)
				.thenRun(() -> System.out.println("Logging pipeline updated: Notification was successful!"))
				.exceptionally(ex -> {
					System.err.println("Notification failed: " + ex.getMessage());
					return null;
				});
	}
	
	/* 
	 * Basic CRUD (Create, Read, Update, Delete) operations.
	 */
	//1. CREATE
	@PostMapping("/operation/add")
	public ResponseEntity<?> addCoreItem(@Validated(OnCreate.class) @RequestBody CoreRequestDto coreDto) {
		CoreDto createdCoreDto = coreService.addCoreItem(coreDto);
		
		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(createdCoreDto.getCoreId())
				.toUri();
		
		return ResponseEntity.created(location).body(createdCoreDto);
	}
	
	//2. READ (ALL)
	@GetMapping("/operation/get")
	public List<CoreDto> getAllCoreItems() {
		return coreService.getAllCoreItems();
	}

	//3. READ
	@GetMapping("/operation/{coreId}/get")
	public ResponseEntity<CoreDto> getCoreItem(@PathVariable Long coreId) {
		CoreDto coreDto = coreService.getCoreItem(coreId);
		
		return ResponseEntity.ok(coreDto);
	}
	
	//4. UPDATE
	@PutMapping("/operation/{coreId}/update")
	public ResponseEntity<?> updateCoreItem(@PathVariable Long coreId, @Validated(OnUpdate.class) @RequestBody CoreRequestDto coreDto) {
		CoreDto updatedCoreDto = coreService.updateCoreItem(coreId, coreDto);
		
		return ResponseEntity.ok(updatedCoreDto);
	}
	
	//5. DELETE
	@DeleteMapping("/operation/{coreId}/delete")
	public ResponseEntity<Void> deleteCoreItem(@PathVariable Long coreId) {
		coreService.deleteCoreItem(coreId);
		
		return ResponseEntity.noContent().build();
	}
}
