package com.example.automatictransmissionpartsinventory.specification;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import com.example.automatictransmissionpartsinventory.entity.AutomativePart;

@Component
public class AutomaticPartsSpecification {
	/**
	 * パーツ名で検索
	 * @param partsName
	 * @return
	 */
	public Specification<AutomativePart> likePartsName(String partsName) {
		// 検索条件がNullの場合、絞り込みをしない
		if(partsName.isEmpty()) {
			return null;
		}
		
		Specification<AutomativePart> specificator = (root, query, builder) -> {
			return builder.like(root.get("partName"), "%" + partsName + "%");
		};
		
		return specificator;
	}
}