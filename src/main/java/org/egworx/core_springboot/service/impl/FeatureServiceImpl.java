package org.egworx.core_springboot.service.impl;

import org.egworx.core_springboot.dto.request.CoreRequestDto;
import org.egworx.core_springboot.service.FeatureService;
import org.egworx.core_springboot.util.PrintJsonUtil;
import org.springframework.stereotype.Service;

@Service
public class FeatureServiceImpl implements FeatureService {
	private final PrintJsonUtil printJsonUtil;
	
	public FeatureServiceImpl(PrintJsonUtil printJsonUtil) {
		this.printJsonUtil = printJsonUtil;
	}
	
	public String printJson(CoreRequestDto coreRequestDto, String format) {
		return printJsonUtil.printJson(coreRequestDto, format);
	}
}
