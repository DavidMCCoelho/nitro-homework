# IngredientsApi

All URIs are relative to */*

Method | HTTP request | Description
------------- | ------------- | -------------
[**ingredientsGet**](IngredientsApi.md#ingredientsGet) | **GET** /Ingredients | 
[**ingredientsIdGet**](IngredientsApi.md#ingredientsIdGet) | **GET** /Ingredients/{id} | 

<a name="ingredientsGet"></a>
# **ingredientsGet**
> List&lt;IngredientDto&gt; ingredientsGet(name)



### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.IngredientsApi;


IngredientsApi apiInstance = new IngredientsApi();
String name = "name_example"; // String | 
try {
    List<IngredientDto> result = apiInstance.ingredientsGet(name);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling IngredientsApi#ingredientsGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **name** | **String**|  | [optional]

### Return type

[**List&lt;IngredientDto&gt;**](IngredientDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json, text/json

<a name="ingredientsIdGet"></a>
# **ingredientsIdGet**
> IngredientDto ingredientsIdGet(id)



### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.IngredientsApi;


IngredientsApi apiInstance = new IngredientsApi();
UUID id = new UUID(); // UUID | 
try {
    IngredientDto result = apiInstance.ingredientsIdGet(id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling IngredientsApi#ingredientsIdGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | [**UUID**](.md)|  |

### Return type

[**IngredientDto**](IngredientDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json, text/json

