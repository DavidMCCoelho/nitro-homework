# SpellsApi

All URIs are relative to */*

Method | HTTP request | Description
------------- | ------------- | -------------
[**spellsGet**](SpellsApi.md#spellsGet) | **GET** /Spells | 
[**spellsIdGet**](SpellsApi.md#spellsIdGet) | **GET** /Spells/{id} | 

<a name="spellsGet"></a>
# **spellsGet**
> List&lt;SpellDto&gt; spellsGet(name, type, incantation)



### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.SpellsApi;


SpellsApi apiInstance = new SpellsApi();
String name = "name_example"; // String | 
SpellType type = new SpellType(); // SpellType | 
String incantation = "incantation_example"; // String | 
try {
    List<SpellDto> result = apiInstance.spellsGet(name, type, incantation);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling SpellsApi#spellsGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **name** | **String**|  | [optional]
 **type** | [**SpellType**](.md)|  | [optional]
 **incantation** | **String**|  | [optional]

### Return type

[**List&lt;SpellDto&gt;**](SpellDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json, text/json

<a name="spellsIdGet"></a>
# **spellsIdGet**
> SpellDto spellsIdGet(id)



### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.SpellsApi;


SpellsApi apiInstance = new SpellsApi();
UUID id = new UUID(); // UUID | 
try {
    SpellDto result = apiInstance.spellsIdGet(id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling SpellsApi#spellsIdGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | [**UUID**](.md)|  |

### Return type

[**SpellDto**](SpellDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json, text/json

