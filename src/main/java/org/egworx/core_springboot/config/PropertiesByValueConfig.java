package org.egworx.core_springboot.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PropertiesByValueConfig {
	@Value("${spring.application.name}")
	private String applicationName;
	
	@Value("${spring.datasource.url}")
	private String datasourceUrl;
	
	@Value("${spring.datasource.driver-class-name}")
	private String datasourceDriverclassname;

	public String getApplicationName() {
		return applicationName;
	}

	public void setApplicationName(String applicationName) {
		this.applicationName = applicationName;
	}

	public String getDatasourceUrl() {
		return datasourceUrl;
	}

	public void setDatasourceUrl(String datasourceUrl) {
		this.datasourceUrl = datasourceUrl;
	}

	public String getDatasourceDriverclassname() {
		return datasourceDriverclassname;
	}

	public void setDatasourceDriverclassname(String datasourceDriverclassname) {
		this.datasourceDriverclassname = datasourceDriverclassname;
	}
}
