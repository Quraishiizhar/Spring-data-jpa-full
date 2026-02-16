package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Owner;
import com.example.repo.OwnerPrimaryKeyUsingAUTOStrategyRepositery;

@Service
public class OwnerPrimaryKeyUsingAUTOStrategyServiceImpl implements OwnerPrimaryKeyUsingAUTOStrategyService {

	@Autowired
	private OwnerPrimaryKeyUsingAUTOStrategyRepositery ownerPrimaryKeyUsingAUTOStrategyRepositery;

	@Override
	public Owner saveOwner(Owner owner) {
		Owner owner2 = ownerPrimaryKeyUsingAUTOStrategyRepositery.save(owner);
		return owner2;
	}

}
