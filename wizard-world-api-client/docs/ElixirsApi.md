# ElixirsApi

All URIs are relative to */*

Method | HTTP request | Description
------------- | ------------- | -------------
[**elixirsGet**](ElixirsApi.md#elixirsGet) | **GET** /Elixirs | 
[**elixirsIdGet**](ElixirsApi.md#elixirsIdGet) | **GET** /Elixirs/{id} | 

<a name="elixirsGet"></a>
# **elixirsGet**
> List&lt;ElixirDto&gt; elixirsGet(name, difficulty, ingredient, inventorFullName, manufacturer)



### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.ElixirsApi;


ElixirsApi apiInstance = new ElixirsApi();
String name = "name_example"; // String | 
ElixirDifficulty difficulty = new ElixirDifficulty(); // ElixirDifficulty | 
String ingredient = "ingredient_example"; // String | 
String inventorFullName = "inventorFullName_example"; // String | 
String manufacturer = "manufacturer_example"; // String | 
try {
    List<ElixirDto> result = apiInstance.elixirsGet(name, difficulty, ingredient, inventorFullName, manufacturer);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ElixirsApi#elixirsGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **name** | **String**|  | [optional]
 **difficulty** | [**ElixirDifficulty**](.md)|  | [optional]
 **ingredient** | **String**|  | [optional]
 **inventorFullName** | **String**|  | [optional]
 **manufacturer** | **String**|  | [optional]

### Return type

[**List&lt;ElixirDto&gt;**](ElixirDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json, text/json

<a name="elixirsIdGet"></a>
# **elixirsIdGet**
> ElixirDto elixirsIdGet(id)



### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.ElixirsApi;


ElixirsApi apiInstance = new ElixirsApi();
UUID id = new UUID(); // UUID | 
try {
    ElixirDto result = apiInstance.elixirsIdGet(id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ElixirsApi#elixirsIdGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | [**UUID**](.md)|  |

### Return type

[**ElixirDto**](ElixirDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json, text/json

