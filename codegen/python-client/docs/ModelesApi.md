# ml_registry_client.ModelesApi

All URIs are relative to *http://127.0.0.1:8081*

Method | HTTP request | Description
------------- | ------------- | -------------
[**create_model**](ModelesApi.md#create_model) | **POST** /v2/models | Ajouter un modèle
[**delete_model**](ModelesApi.md#delete_model) | **DELETE** /v2/models/{id} | Supprimer un modèle et ses évaluations
[**get_model**](ModelesApi.md#get_model) | **GET** /v2/models/{id} | Consulter un modèle
[**list_models**](ModelesApi.md#list_models) | **GET** /v2/models | Lister, filtrer, trier et rechercher des modèles
[**update_model**](ModelesApi.md#update_model) | **PATCH** /v2/models/{id} | Modifier un modèle

# **create_model**
> Model create_model(body, accept_language=accept_language)

Ajouter un modèle

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.ModelesApi()
body = ml_registry_client.ModelCreateRequest() # ModelCreateRequest | 
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Ajouter un modèle
    api_response = api_instance.create_model(body, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelesApi->create_model: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**ModelCreateRequest**](ModelCreateRequest.md)|  | 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**Model**](Model.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **delete_model**
> delete_model(id, accept_language=accept_language)

Supprimer un modèle et ses évaluations

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.ModelesApi()
id = '38400000-8cf0-11bd-b23e-10b96e4ef00d' # str | 
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Supprimer un modèle et ses évaluations
    api_instance.delete_model(id, accept_language=accept_language)
except ApiException as e:
    print("Exception when calling ModelesApi->delete_model: %s\n" % e)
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

# **get_model**
> Model get_model(id, accept_language=accept_language)

Consulter un modèle

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.ModelesApi()
id = '38400000-8cf0-11bd-b23e-10b96e4ef00d' # str | 
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Consulter un modèle
    api_response = api_instance.get_model(id, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelesApi->get_model: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | [**str**](.md)|  | 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**Model**](Model.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **list_models**
> PageV2ModelV2 list_models(page=page, offset=offset, limit=limit, sort=sort, q=q, search_in=search_in, framework=framework, tag=tag, owner=owner, min_downloads=min_downloads, max_downloads=max_downloads, metric=metric, min_value=min_value, max_value=max_value, published_after=published_after, published_before=published_before, accept_language=accept_language)

Lister, filtrer, trier et rechercher des modèles

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.ModelesApi()
page = 56 # int | Numéro de page, à partir de 0 (optional)
offset = 56 # int | Position du premier élément (à la place de page) (optional)
limit = 20 # int | Nombre d'éléments (optional) (default to 20)
sort = '-publishDate' # str | Tri : name, framework, version, downloads, publishDate ; - pour l'ordre décroissant (optional) (default to -publishDate)
q = 'q_example' # str | Texte recherché (optional)
search_in = ['[\"name\",\"description\"]'] # list[str] | Champs de la recherche : name, description (optional) (default to ["name","description"])
framework = ['framework_example'] # list[str] | Un ou plusieurs frameworks (optional)
tag = 'tag_example' # str | Tag (optional)
owner = '38400000-8cf0-11bd-b23e-10b96e4ef00d' # str | Identifiant du propriétaire (optional)
min_downloads = 56 # int |  (optional)
max_downloads = 56 # int |  (optional)
metric = 'metric_example' # str | Modèles évalués avec cette métrique (optional)
min_value = 1.2 # float | Valeur minimale de la métrique (optional)
max_value = 1.2 # float | Valeur maximale de la métrique (optional)
published_after = '2013-10-20' # date | Publié à partir de cette date (optional)
published_before = '2013-10-20' # date | Publié jusqu'à cette date (optional)
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Lister, filtrer, trier et rechercher des modèles
    api_response = api_instance.list_models(page=page, offset=offset, limit=limit, sort=sort, q=q, search_in=search_in, framework=framework, tag=tag, owner=owner, min_downloads=min_downloads, max_downloads=max_downloads, metric=metric, min_value=min_value, max_value=max_value, published_after=published_after, published_before=published_before, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelesApi->list_models: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | **int**| Numéro de page, à partir de 0 | [optional] 
 **offset** | **int**| Position du premier élément (à la place de page) | [optional] 
 **limit** | **int**| Nombre d&#x27;éléments | [optional] [default to 20]
 **sort** | **str**| Tri : name, framework, version, downloads, publishDate ; - pour l&#x27;ordre décroissant | [optional] [default to -publishDate]
 **q** | **str**| Texte recherché | [optional] 
 **search_in** | [**list[str]**](str.md)| Champs de la recherche : name, description | [optional] [default to [&quot;name&quot;,&quot;description&quot;]]
 **framework** | [**list[str]**](str.md)| Un ou plusieurs frameworks | [optional] 
 **tag** | **str**| Tag | [optional] 
 **owner** | [**str**](.md)| Identifiant du propriétaire | [optional] 
 **min_downloads** | **int**|  | [optional] 
 **max_downloads** | **int**|  | [optional] 
 **metric** | **str**| Modèles évalués avec cette métrique | [optional] 
 **min_value** | **float**| Valeur minimale de la métrique | [optional] 
 **max_value** | **float**| Valeur maximale de la métrique | [optional] 
 **published_after** | **date**| Publié à partir de cette date | [optional] 
 **published_before** | **date**| Publié jusqu&#x27;à cette date | [optional] 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**PageV2ModelV2**](PageV2ModelV2.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update_model**
> Model update_model(body, id, accept_language=accept_language)

Modifier un modèle

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.ModelesApi()
body = ml_registry_client.ModelUpdateRequest() # ModelUpdateRequest | 
id = '38400000-8cf0-11bd-b23e-10b96e4ef00d' # str | 
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Modifier un modèle
    api_response = api_instance.update_model(body, id, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelesApi->update_model: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**ModelUpdateRequest**](ModelUpdateRequest.md)|  | 
 **id** | [**str**](.md)|  | 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**Model**](Model.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

