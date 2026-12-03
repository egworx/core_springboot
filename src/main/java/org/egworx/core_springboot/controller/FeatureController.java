package org.egworx.core_springboot.controller;

import java.util.Arrays;
import java.util.List;

import org.egworx.core_springboot.core.common.TestObject;
import org.egworx.core_springboot.dto.request.CoreRequestDto;
import org.egworx.core_springboot.service.FeatureService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
@RequestMapping("/feature/v1")
public class FeatureController {
	private final FeatureService featureService;
	
	public FeatureController(FeatureService featureService) {
		this.featureService = featureService;
	}
	
	@GetMapping("/print-json/{format}")
	public ResponseEntity<String> jsonPrint(@PathVariable String format) {
		String jsonString;
		TestObject testObject = new TestObject(-11, "Bob", 44, 123412341, "New York", 5.4, 144.2, 123412341L);
		List<TestObject> testObjectList = Arrays.asList(
				new TestObject(1, "Ashley", 37, 555555555, "New York", 5.8, 122.2, 111111111111L),
				new TestObject(2, "Tom", 44, 333333333, "Chicago", 5.11, 171.3, 555555555555L),
				new TestObject(3, "Brendan", 26, 222222222, "Los Angeles", 6.01, 179.2, 333333333333L),
				new TestObject(4, "Tiffany", 37, 666666666, "Boston", 5.9, 139, 777777777777L),
				new TestObject(5, "Nichole", 27, 444444444, "Philadelphia", 5.10, 140.7, 444444444444L),
				new TestObject(6, "Brian", 30, 777777777, "New York", 6.1, 188.8, 999999999999L));
		CoreRequestDto coreRequestDto = new CoreRequestDto();
		
		coreRequestDto.setCoreId(-11L);
		coreRequestDto.setEmail("json@print.com");
		coreRequestDto.setLastAmount(1000.11);
		coreRequestDto.setStatus(true);
		coreRequestDto.setTestObject(testObject);
		coreRequestDto.setTestObjectList(testObjectList);
		
		jsonString = featureService.printJson(coreRequestDto, format);
		
		return ResponseEntity.ok(jsonString);
	}
}
