package com.example.bankingjpa;

import com.example.bankingjpa.Service.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

@SpringBootApplication
public class BankingJpaApplication implements CommandLineRunner {

	@Autowired
	private BankService bankService;
	@Autowired
	private BranchService branchService;
	@Autowired
	private CustomerService customerService;
	@Autowired
	private CategoryService categoryService;
	@Autowired
	private SchemeService schemeService;
	@Autowired
	private ReviewService reviewService;

	// File paths
	private static final String BANKS_FILE = "Banks.json";
	private static final String BRANCHES_FILE = "Branches.json";
	private static final String CUSTOMERS_FILE = "Customers.json";
	private static final String CATEGORIES_FILE = "Categories.json";
	private static final String SCHEMES_FILE = "Schemes.json";

	public static void main(String[] args) {
		SpringApplication.run(BankingJpaApplication.class, args);
	}

	@Override
	public void run(String... args) {
		createBankData(BANKS_FILE);
		createBranchData(BRANCHES_FILE);
		createCustomerData(CUSTOMERS_FILE);
		createCategoryData(CATEGORIES_FILE);
		createSchemeData(SCHEMES_FILE);
		System.out.printf("Persisted Bank = %d%n", bankService.total());
		System.out.printf("Persisted Branch = %d%n", branchService.total());
		System.out.printf("Persisted Customer = %d%n", customerService.total());
		System.out.printf("Persisted Category = %d%n", categoryService.total());
		System.out.printf("Persisted Scheme = %d%n", schemeService.total());

//		System.out.println(branchService.findBranchByIfsc("000901"));
//		System.out.println(schemeService.lookupByBank("SBIN"));
	}

	private void createBankData(String filePath) {
		readJson(filePath, BankData.class).forEach(bank ->
				bankService.createBank(bank.bankCode, bank.name, bank.headquarters));
	}

	private void createBranchData(String filePath) {
		readJson(filePath, BranchData.class).forEach(branch ->
				branchService.createBranch(branch.ifscCode, branch.bank, branch.branchName, branch.address,
						branch.city, branch.district, branch.state, branch.phone));
	}

	private void createCustomerData(String filePath) {
		readJson(filePath, CustomerData.class).forEach(customer ->
				customerService.createCustomer(customer.name, customer.age, customer.gender, customer.email,
						customer.income, customer.credit_score, customer.phone, customer.address));
	}

	private void createCategoryData(String filePath) {
		readJson(filePath, CategoryData.class).forEach(category ->
				categoryService.createCategory(category.name));
	}

	private void createSchemeData(String filePath) {
		readJson(filePath, SchemeData.class).forEach(scheme ->
				schemeService.createScheme(scheme.name, scheme.description, scheme.bank,
						scheme.category, scheme.interestRate));
	}

	// Generic method to read JSON files
//	private static <T> List<T> readJson(String fileName, Class<T> type) {
//		ObjectMapper objectMapper = new ObjectMapper();
//		Resource resource = new ClassPathResource(fileName);
//		try (InputStream inputStream = resource.getInputStream()) {
//			return objectMapper.readValue(inputStream,
//					objectMapper.getTypeFactory().constructCollectionType(List.class, type));
//		} catch (IOException e) {
//			e.printStackTrace();
//			return Collections.emptyList();
//		}
//	}

	private static <T> List<T> readJson(String fileName, Class<T> type) {
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			// Load the resource from the classpath
			Resource resource = new ClassPathResource(fileName);
			// Get the input stream of the resource
			InputStream inputStream = resource.getInputStream();
			// Read the JSON file and map it to the list of the specified type
			return objectMapper.readValue(inputStream,
					objectMapper.getTypeFactory().constructCollectionType(List.class, type));
		} catch (IOException e) {
			e.printStackTrace();
			return List.of();
		}
	}

	// Data records
	record BankData(String bankCode, String name, String headquarters) {}
	record BranchData(String ifscCode, String bank, String branchName, String address, String city, String district, String state, Long phone) {}
	record CustomerData(String name, int age, String gender, String email, Long income, int credit_score, Long phone, String address) {}
	record CategoryData(String name) {}
	record SchemeData(String name, String description, String bank, int category, double interestRate) {}
}
