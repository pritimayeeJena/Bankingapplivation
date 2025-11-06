package com.example.demo.controller;

import java.util.List;
import java.util.Map; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AccountDto;
import com.example.demo.service.AccountService;

@RestController
@RequestMapping("/api/account")



public class AccountController {

	@Autowired
	private AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}
	
	@PostMapping
	public ResponseEntity<AccountDto> createAccount(@RequestBody AccountDto accountDto) {
	    AccountDto savedAccount = accountService.createAccount(accountDto);
	    return ResponseEntity.ok(savedAccount);
	}
	//get account rest api
	@GetMapping("/{id}")
	public ResponseEntity<AccountDto>getAccountbyId(@PathVariable Long id){
		AccountDto accountDto =accountService.getAccountById(id);
		return ResponseEntity.ok(accountDto);
	}
	
	//Deposit Rest Api
	@PutMapping("/{id}/deposit")
	public ResponseEntity<AccountDto>deposit(@PathVariable Long id,@RequestBody Map<String ,Double>request){
		Double amount=request.get("amount");
	AccountDto accountDto=	accountService.deposit(id, request.get("amount"));
		return ResponseEntity.ok(accountDto);
	}
	
	//withdraw Rest Api
	@PutMapping("/{id}/withdraw")
	public ResponseEntity<AccountDto>withdraw(@PathVariable Long id,@RequestBody Map<String ,Double>request){
		double amount=request.get("amount");
		AccountDto accountDto=accountService.withdraw(id, amount);
		return ResponseEntity.ok(accountDto);
	}
	
	//Getall Account Rest api
	@GetMapping
	 public ResponseEntity<List<AccountDto>> getAllAccounts() {
	        List<AccountDto> account = accountService.getAllAccount();
	        return  ResponseEntity.ok(account);
	 }
	
	//delet accountrest api
	@DeleteMapping("/{id}")
	 public ResponseEntity<String> deletAccount(@PathVariable Long id){
		 accountService.deleteAccount(id);
		 return ResponseEntity.ok("account is deleted successfully");
	 }
}
