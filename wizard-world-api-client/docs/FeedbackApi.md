# FeedbackApi

All URIs are relative to */*

Method | HTTP request | Description
------------- | ------------- | -------------
[**feedbackPost**](FeedbackApi.md#feedbackPost) | **POST** /Feedback | 

<a name="feedbackPost"></a>
# **feedbackPost**
> Unit feedbackPost(body)



### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.FeedbackApi;


FeedbackApi apiInstance = new FeedbackApi();
SendFeedbackCommand body = new SendFeedbackCommand(); // SendFeedbackCommand | 
try {
    Unit result = apiInstance.feedbackPost(body);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling FeedbackApi#feedbackPost");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**SendFeedbackCommand**](SendFeedbackCommand.md)|  | [optional]

### Return type

[**Unit**](Unit.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json-patch+json, application/json, text/json, application/_*+json
 - **Accept**: text/plain, application/json, text/json

