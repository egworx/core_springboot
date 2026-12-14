package org.egworx.core_springboot.controller;

import org.egworx.core_springboot.config.ConfigurationPropertiesRecordConfig;
import org.egworx.core_springboot.service.CustomService;
import org.egworx.core_springboot.service.PropertiesService;
import org.egworx.core_springboot.service.ScopedBeanInjectionProblemSingletonService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
@RequestMapping("/spring-feature/v1")
public class SpringFeatureController {
	private final PropertiesService propertiesService;
	private final ConfigurationPropertiesRecordConfig configurationPropertiesRecordConfig;
	private final CustomService restService;
	private final CustomService soapService;
	private final CustomService kafkaService;
	private final ScopedBeanInjectionProblemSingletonService sbipsService;
	
	public SpringFeatureController(PropertiesService propertiesService,
										ConfigurationPropertiesRecordConfig configurationPropertiesRecordConfig,
										@Qualifier("restSendMessage") CustomService restService, 
										@Qualifier("soapSendMessage") CustomService soapService, 
										@Qualifier("kafkaSendMessage") CustomService kafkaService,
										ScopedBeanInjectionProblemSingletonService sbipsService) {
		this.propertiesService = propertiesService;
		this.configurationPropertiesRecordConfig = configurationPropertiesRecordConfig;
		this.restService = restService;
		this.soapService = soapService;
		this.kafkaService = kafkaService;
		this.sbipsService = sbipsService;
	}
	
	@GetMapping("/properties")
	public ResponseEntity<String> getProperties() {
		return ResponseEntity.ok(propertiesService.getApplicationName() + ":" + 
								propertiesService.getDatasourceUrl() + ":" + 
								propertiesService.getDatasourceDriverclassname());
	}
	
	@GetMapping("/config")
    public String getConfig() {
        if (configurationPropertiesRecordConfig.enabled()) {
            return "Security is active. Timeout: " 
            			+ configurationPropertiesRecordConfig.tokenTimeout() 
            			+ " seconds for roles: " + configurationPropertiesRecordConfig.allowedRoles();
        }
        return "Security is disabled.";
    }
	
	/* 
	 * Test custom @Configuration/@Bean (org.egworx.core_springboot.config.CustomBeanConfig) 
	 * using org.egworx.core_springboot.service.CustomService and @Qualifier (above).
	 */
	@GetMapping("/message")
	public ResponseEntity<String> sendMessage() {
		restService.sendMessage("-- REST");
		soapService.sendMessage("-- SOAP");
		kafkaService.sendMessage("-- Kafka");
		
		return ResponseEntity.ok("SENT ALL THREE MESSAGES!");
	}
	
	/* 
	 * Testing the scoped bean injection problem (README-SBIP.txt).
	 */
	@GetMapping("/test/sbip")
	public ResponseEntity<String> getSbip() {
		return ResponseEntity.ok(sbipsService.getTimeStamp());
	}
}
