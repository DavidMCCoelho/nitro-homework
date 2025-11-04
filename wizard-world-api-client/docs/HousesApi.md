# HousesApi

All URIs are relative to */*

Method | HTTP request | Description
------------- | ------------- | -------------
[**housesGet**](HousesApi.md#housesGet) | **GET** /Houses | 
[**housesIdGet**](HousesApi.md#housesIdGet) | **GET** /Houses/{id} | 

<a name="housesGet"></a>
# **housesGet**
> List&lt;HouseDto&gt; housesGet(query)



### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.HousesApi;


HousesApi apiInstance = new HousesApi();
GetHousesQuery query = new GetHousesQuery(); // GetHousesQuery | 
try {
    List<HouseDto> result = apiInstance.housesGet(query);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling HousesApi#housesGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **query** | [**GetHousesQuery**](.md)|  | [optional]

### Return type

[**List&lt;HouseDto&gt;**](HouseDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json, text/json

<a name="housesIdGet"></a>
# **housesIdGet**
> HouseDto housesIdGet(id)



### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.HousesApi;


HousesApi apiInstance = new HousesApi();
UUID id = new UUID(); // UUID | 
try {
    HouseDto result = apiInstance.housesIdGet(id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling HousesApi#housesIdGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | [**UUID**](.md)|  |

### Return type

[**HouseDto**](HouseDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json, text/json

