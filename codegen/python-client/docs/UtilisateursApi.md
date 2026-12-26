# ml_registry_client.UtilisateursApi

All URIs are relative to *http://127.0.0.1:8081*

Method | HTTP request | Description
------------- | ------------- | -------------
[**create_user**](UtilisateursApi.md#create_user) | **POST** /v2/users | Ajouter un utilisateur
[**delete_user**](UtilisateursApi.md#delete_user) | **DELETE** /v2/users/{id} | Supprimer un utilisateur, ses modèles et ses évaluations
[**get_user**](UtilisateursApi.md#get_user) | **GET** /v2/users/{id} | Consulter un utilisateur
[**list_users**](UtilisateursApi.md#list_users) | **GET** /v2/users | Lister et rechercher des utilisateurs
[**update_user**](UtilisateursApi.md#update_user) | **PATCH** /v2/users/{id} | Modifier un utilisateur (sauf son e-mail)

# **create_user**
> User create_user(body, accept_language=accept_language)

Ajouter un utilisateur

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.UtilisateursApi()
body = ml_registry_client.UserCreateRequest() # UserCreateRequest | 
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Ajouter un utilisateur
    api_response = api_instance.create_user(body, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling UtilisateursApi->create_user: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**UserCreateRequest**](UserCreateRequest.md)|  | 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**User**](User.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **delete_user**
> delete_user(id, accept_language=accept_language)

Supprimer un utilisateur, ses modèles et ses évaluations

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.UtilisateursApi()
id = '38400000-8cf0-11bd-b23e-10b96e4ef00d' # str | 
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Supprimer un utilisateur, ses modèles et ses évaluations
    api_instance.delete_user(id, accept_language=accept_language)
except ApiException as e:
    print("Exception when calling UtilisateursApi->delete_user: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | [**str**](.md)|  | 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

void (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_user**
> User get_user(id, accept_language=accept_language)

Consulter un utilisateur

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.UtilisateursApi()
id = '38400000-8cf0-11bd-b23e-10b96e4ef00d' # str | 
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Consulter un utilisateur
    api_response = api_instance.get_user(id, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling UtilisateursApi->get_user: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | [**str**](.md)|  | 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**User**](User.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **list_users**
> PageV2UserV2 list_users(page=page, offset=offset, limit=limit, sort=sort, q=q, accept_language=accept_language)

Lister et rechercher des utilisateurs

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.UtilisateursApi()
page = 56 # int | Numéro de page, à partir de 0 (optional)
offset = 56 # int | Position du premier élément (à la place de page) (optional)
limit = 20 # int | Nombre d'éléments (optional) (default to 20)
sort = '-registerDate' # str | Tri : firstName, lastName, organization, registerDate (optional) (default to -registerDate)
q = 'q_example' # str | Recherche dans le prénom, le nom et l'organisation (optional)
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Lister et rechercher des utilisateurs
    api_response = api_instance.list_users(page=page, offset=offset, limit=limit, sort=sort, q=q, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling UtilisateursApi->list_users: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | **int**| Numéro de page, à partir de 0 | [optional] 
 **offset** | **int**| Position du premier élément (à la place de page) | [optional] 
 **limit** | **int**| Nombre d&#x27;éléments | [optional] [default to 20]
 **sort** | **str**| Tri : firstName, lastName, organization, registerDate | [optional] [default to -registerDate]
 **q** | **str**| Recherche dans le prénom, le nom et l&#x27;organisation | [optional] 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**PageV2UserV2**](PageV2UserV2.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update_user**
> User update_user(body, id, accept_language=accept_language)

Modifier un utilisateur (sauf son e-mail)

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.UtilisateursApi()
body = ml_registry_client.UserUpdateRequest() # UserUpdateRequest | 
id = '38400000-8cf0-11bd-b23e-10b96e4ef00d' # str | 
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Modifier un utilisateur (sauf son e-mail)
    api_response = api_instance.update_user(body, id, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling UtilisateursApi->update_user: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**UserUpdateRequest**](UserUpdateRequest.md)|  | 
 **id** | [**str**](.md)|  | 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**User**](User.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

