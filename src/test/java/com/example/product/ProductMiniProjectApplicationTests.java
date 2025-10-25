package com.example.product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@SpringBootTest(webEnvironment=WebEnvironment.MOCK)
@AutoConfigureMockMvc
class ProductMiniProjectApplicationTests {
    
	@Autowired
	private MockMvc mockMvc;
	
	@Test
	@DisplayName("PostMethod")
	@Order(1)
	public void createMethod() throws Exception {
    //1)create one request by using mocking
	MockHttpServletRequestBuilder request = 
			MockMvcRequestBuilders.post("/product/save")
			.contentType(MediaType.APPLICATION_JSON)
			.content("{\"prodCode\": \"ccccc\", \"prodCost\": 192121212.0}");
	//2)Execute request and get Result
	 MvcResult result = mockMvc.perform(request).andReturn();
	 //3)ReadResponse from Result
	 MockHttpServletResponse response = result.getResponse();
	 //4)Assert Results using JUnit
	 assertEquals(HttpStatus.CREATED.value(),response.getStatus());
	 assertNotNull(response.getContentAsString());
	 assertEquals(MediaType.APPLICATION_JSON_VALUE,response.getContentType());
	}
	
	@Test
	@DisplayName("GetMethod")
	@Order(2)
	public void getMethod() throws Exception {
    //1)create one request by using mocking
	MockHttpServletRequestBuilder request = 
			MockMvcRequestBuilders.get("/product/all");
			
	//2)Execute request and get Result
		 MvcResult result = mockMvc.perform(request).andReturn();
		 //3)ReadResponse from Result
		 MockHttpServletResponse response = result.getResponse();
		 //4)Assert Results using JUnit
		 assertEquals(HttpStatus.OK.value(),response.getStatus());
//		 assertNotNull(response.getContentAsString());
//		 assertEquals(MediaType.APPLICATION_JSON_VALUE,
//
//				 response.getContentType());

	}
	@Test
	@DisplayName("GetByIdMethod")
	@Order(3)
	public void getMethodByid() throws Exception {
    //1)create one request by using mocking
	MockHttpServletRequestBuilder request = 
			MockMvcRequestBuilders.get("/product/one/{id}",1);
			
	//2)Execute request and get Result
		 MvcResult result = mockMvc.perform(request).andReturn();
		 //3)ReadResponse from Result
		 MockHttpServletResponse response = result.getResponse();
		 //4)Assert Results using JUnit
		 assertEquals(HttpStatus.OK.value(),response.getStatus());
//		 assertNotNull(response.getContentAsString());
//		 assertEquals(MediaType.APPLICATION_JSON_VALUE,
//
//				 response.getContentType());

	}
	@Test
	@DisplayName("FETCH ONE PRODUCT NOT EXIST")
	@Order(4)
	public void testfetchOneProductNotFound() throws Exception {

	// I. create one Request using Mocking
	MockHttpServletRequestBuilder request =
	MockMvcRequestBuilders.get("/product/one/{id}",999);
	// II. Execute Request and get Result
	MvcResult result =
	mockMvc.perform(request).andReturn();

	// III. Read Response From Result
	MockHttpServletResponse response =

	result.getResponse();

	// IV. Assert Result using JUnit.
	assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(),

	response.getStatus());

	assertEquals(MediaType.APPLICATION_JSON_VALUE,

	response.getContentType());

	if(!response.getContentAsString().contains("notexist")) {

	fail("MY BE DATA IS PRESENT");

	}
	}
	@Test
	@DisplayName("UPDATE PRODUCT")
	@Order(5)
	public void testUpdateProduct() throws Exception {
	// I. create one Request using Mocking
	MockHttpServletRequestBuilder request =
	MockMvcRequestBuilders
	.put("/product/update")
	.contentType(MediaType.APPLICATION_JSON)
	.content("{ \"prodId\" : 1,\"prodCode\": \"AAAA\",\"prodCost\":2345.0}");
	// II. Execute Request and get Result
	MvcResult result =
	mockMvc.perform(request).andReturn();

	// III. Read Response From Result
	MockHttpServletResponse response =

	result.getResponse();

	// IV. Assert Result using JUnit.

	assertEquals(HttpStatus.OK.value(),

	response.getStatus());

//	if(!response.getContentAsString().contains("Updated"))
//
//	{
//
//	fail("DATA NOT FOUND FOR UPDATE");
//
//	}
//
	}
	
	@Test
	@DisplayName("DELETE PRODUCT")
	@Order(6)
	public void testDeleteProduct() throws Exception {
	// I. create one Request using Mocking
	MockHttpServletRequestBuilder request =
	MockMvcRequestBuilders.delete("/product/remove/{id}",9);
	// II. Execute Request and get Result
	MvcResult result =
	mockMvc.perform(request).andReturn();

	// III. Read Response From Result
	MockHttpServletResponse response =

	result.getResponse();

	// IV. Assert Result using JUnit.
	assertEquals(HttpStatus.OK.value(),response.getStatus());

//	if(!response.getContentAsString().contains("Removed"))
//
//	{
//
//	fail("Not Deleted!");
//
//	}
//
	}
	@Test
	@DisplayName("DELETE PRODUCT NOT EXIST")
	@Order(7)
	public void testDeleteProductNotExist() throws Exception {

	// I. create one Request using Mocking
	MockHttpServletRequestBuilder request =
	MockMvcRequestBuilders.delete("/product/remove/{id}",500);

	// II. Execute Request and get Result
	MvcResult result =
	mockMvc.perform(request).andReturn();

	// III. Read Response From Result
	MockHttpServletResponse response =

	result.getResponse();

	// IV. Assert Result using JUnit.
	assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(),

	response.getStatus());

//	assertEquals(MediaType.APPLICATION_JSON_VALUE,
//
//	response.getContentType());
	

	}
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

