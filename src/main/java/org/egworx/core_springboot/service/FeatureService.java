package org.egworx.core_springboot.service;

import org.egworx.core_springboot.dto.request.CoreRequestDto;

public interface FeatureService {
	public String printJson(CoreRequestDto coreRequestDto, String format);
}
