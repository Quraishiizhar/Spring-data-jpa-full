package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Owner;
import com.example.service.OwnerPrimaryKeyUsingAUTOStrategyServiceImpl;

@RestController
@RequestMapping("/owner")
public class OwnerPrimaryKeyUsingAUTOStrategyController {

	@Autowired
	private OwnerPrimaryKeyUsingAUTOStrategyServiceImpl ownerPrimaryKeyUsingAUTOStrategyServiceImpl;

	@PostMapping("/save")
	public Owner saeOwner(@RequestBody Owner owner) {
		Owner saveOwner = ownerPrimaryKeyUsingAUTOStrategyServiceImpl.saveOwner(owner);
		return saveOwner;
	}

}
