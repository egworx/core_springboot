package org.egworx.core_springboot.dto.request;

public class TransferFormRequest {
	Long fromCoreId;
	Long toCoreId;
	Double amount;
	
	public Long getFromCoreId() {
		return fromCoreId;
	}
	public void setFromCoreId(Long fromCoreId) {
		this.fromCoreId = fromCoreId;
	}
	public Long getToCoreId() {
		return toCoreId;
	}
	public void setToCoreId(Long toCoreId) {
		this.toCoreId = toCoreId;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
}
