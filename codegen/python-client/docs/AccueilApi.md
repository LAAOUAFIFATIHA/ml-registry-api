# ml_registry_client.AccueilApi

All URIs are relative to *http://127.0.0.1:8081*

Method | HTTP request | Description
------------- | ------------- | -------------
[**get_home**](AccueilApi.md#get_home) | **GET** /v2 | Point d&#x27;entrée : liens vers toutes les ressources

# **get_home**
> Home get_home(accept_language=accept_language)

Point d'entrée : liens vers toutes les ressources

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.AccueilApi()
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Point d'entrée : liens vers toutes les ressources
    api_response = api_instance.get_home(accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling AccueilApi->get_home: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**Home**](Home.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

