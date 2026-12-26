# ml_registry_client.TagsApi

All URIs are relative to *http://127.0.0.1:8081*

Method | HTTP request | Description
------------- | ------------- | -------------
[**list_tags**](TagsApi.md#list_tags) | **GET** /v2/tags | Lister et rechercher les tags

# **list_tags**
> PageV2TagV2 list_tags(page=page, limit=limit, sort=sort, q=q, accept_language=accept_language)

Lister et rechercher les tags

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.TagsApi()
page = 0 # int |  (optional) (default to 0)
limit = 20 # int |  (optional) (default to 20)
sort = 'name' # str | Tri par nom : name ou -name (optional) (default to name)
q = '' # str | Texte recherché (optional)
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Lister et rechercher les tags
    api_response = api_instance.list_tags(page=page, limit=limit, sort=sort, q=q, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling TagsApi->list_tags: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | **int**|  | [optional] [default to 0]
 **limit** | **int**|  | [optional] [default to 20]
 **sort** | **str**| Tri par nom : name ou -name | [optional] [default to name]
 **q** | **str**| Texte recherché | [optional] 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**PageV2TagV2**](PageV2TagV2.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

