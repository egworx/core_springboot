package org.egworx.core_springboot.service.impl;

import org.egworx.core_springboot.config.PropertiesByValueConfig;
import org.egworx.core_springboot.service.PropertiesService;
import org.springframework.stereotype.Service;

@Service
public class PropertiesServiceImpl implements PropertiesService {
	PropertiesByValueConfig propertiesByValueConfig;
	
	public PropertiesServiceImpl(PropertiesByValueConfig propertiesByValueConfig) {
		this.propertiesByValueConfig = propertiesByValueConfig;
	}

	@Override
	public String getApplicationName() {
		return propertiesByValueConfig.getApplicationName();
	}

	@Override
	public String getDatasourceUrl() {
		return propertiesByValueConfig.getDatasourceUrl();
	}

	@Override
	public String getDatasourceDriverclassname() {
		return propertiesByValueConfig.getDatasourceDriverclassname();
	}
}
