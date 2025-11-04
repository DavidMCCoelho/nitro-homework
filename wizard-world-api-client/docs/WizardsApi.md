# WizardsApi

All URIs are relative to */*

Method | HTTP request | Description
------------- | ------------- | -------------
[**wizardsGet**](WizardsApi.md#wizardsGet) | **GET** /Wizards | 
[**wizardsIdGet**](WizardsApi.md#wizardsIdGet) | **GET** /Wizards/{id} | 

<a name="wizardsGet"></a>
# **wizardsGet**
> List&lt;WizardDto&gt; wizardsGet(firstName, lastName)



### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.WizardsApi;


WizardsApi apiInstance = new WizardsApi();
String firstName = "firstName_example"; // String | 
String lastName = "lastName_example"; // String | 
try {
    List<WizardDto> result = apiInstance.wizardsGet(firstName, lastName);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling WizardsApi#wizardsGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **firstName** | **String**|  | [optional]
 **lastName** | **String**|  | [optional]

### Return type

[**List&lt;WizardDto&gt;**](WizardDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json, text/json

<a name="wizardsIdGet"></a>
# **wizardsIdGet**
> WizardDto wizardsIdGet(id)



### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.WizardsApi;


WizardsApi apiInstance = new WizardsApi();
UUID id = new UUID(); // UUID | 
try {
    WizardDto result = apiInstance.wizardsIdGet(id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling WizardsApi#wizardsIdGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | [**UUID**](.md)|  |

### Return type

[**WizardDto**](WizardDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/plain, application/json, text/json

