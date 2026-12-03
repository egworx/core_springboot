package org.egworx.core_springboot.config;

import org.egworx.core_springboot.service.CustomService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomBeanConfig {
	@Bean("restSendMessage")
	public CustomService restSendMessage() {
		return new CustomService("REST");
	}
	
	@Bean("soapSendMessage")
	public CustomService soapSendMessage() {
		return new CustomService("SOAP");
	}
	
	@Bean("kafkaSendMessage")
	public CustomService kafkaSendMessage() {
		return new CustomService("Kafka");
	}
}