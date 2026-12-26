# ml_registry_client.EvaluationsApi

All URIs are relative to *http://127.0.0.1:8081*

Method | HTTP request | Description
------------- | ------------- | -------------
[**create_evaluation**](EvaluationsApi.md#create_evaluation) | **POST** /v2/evaluations | Ajouter une évaluation
[**delete_evaluation**](EvaluationsApi.md#delete_evaluation) | **DELETE** /v2/evaluations/{id} | Supprimer une évaluation
[**get_evaluation**](EvaluationsApi.md#get_evaluation) | **GET** /v2/evaluations/{id} | Consulter une évaluation
[**list_evaluations**](EvaluationsApi.md#list_evaluations) | **GET** /v2/evaluations | Lister et filtrer des évaluations

# **create_evaluation**
> Evaluation create_evaluation(body, accept_language=accept_language)

Ajouter une évaluation

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.EvaluationsApi()
body = ml_registry_client.EvaluationCreateRequest() # EvaluationCreateRequest | 
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Ajouter une évaluation
    api_response = api_instance.create_evaluation(body, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling EvaluationsApi->create_evaluation: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**EvaluationCreateRequest**](EvaluationCreateRequest.md)|  | 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**Evaluation**](Evaluation.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **delete_evaluation**
> delete_evaluation(id, accept_language=accept_language)

Supprimer une évaluation

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.EvaluationsApi()
id = '38400000-8cf0-11bd-b23e-10b96e4ef00d' # str | 
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Supprimer une évaluation
    api_instance.delete_evaluation(id, accept_language=accept_language)
except ApiException as e:
    print("Exception when calling EvaluationsApi->delete_evaluation: %s\n" % e)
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

# **get_evaluation**
> Evaluation get_evaluation(id, accept_language=accept_language)

Consulter une évaluation

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.EvaluationsApi()
id = '38400000-8cf0-11bd-b23e-10b96e4ef00d' # str | 
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Consulter une évaluation
    api_response = api_instance.get_evaluation(id, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling EvaluationsApi->get_evaluation: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | [**str**](.md)|  | 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**Evaluation**](Evaluation.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **list_evaluations**
> PageV2EvaluationV2 list_evaluations(page=page, offset=offset, limit=limit, sort=sort, q=q, metric=metric, model=model, author=author, min_value=min_value, max_value=max_value, published_after=published_after, published_before=published_before, accept_language=accept_language)

Lister et filtrer des évaluations

### Example
```python
from __future__ import print_function
import time
import ml_registry_client
from ml_registry_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = ml_registry_client.EvaluationsApi()
page = 56 # int | Numéro de page, à partir de 0 (optional)
offset = 56 # int | Position du premier élément (à la place de page) (optional)
limit = 20 # int | Nombre d'éléments (optional) (default to 20)
sort = '-publishDate' # str | Tri : metric, value, datasetName, publishDate (optional) (default to -publishDate)
q = 'q_example' # str | Recherche dans le jeu de données et le commentaire (optional)
metric = ['metric_example'] # list[str] | Une ou plusieurs métriques (optional)
model = '38400000-8cf0-11bd-b23e-10b96e4ef00d' # str | Identifiant du modèle (optional)
author = '38400000-8cf0-11bd-b23e-10b96e4ef00d' # str | Identifiant de l'auteur (optional)
min_value = 1.2 # float |  (optional)
max_value = 1.2 # float |  (optional)
published_after = '2013-10-20' # date |  (optional)
published_before = '2013-10-20' # date |  (optional)
accept_language = 'accept_language_example' # str | Langue des messages et format des dates (optional)

try:
    # Lister et filtrer des évaluations
    api_response = api_instance.list_evaluations(page=page, offset=offset, limit=limit, sort=sort, q=q, metric=metric, model=model, author=author, min_value=min_value, max_value=max_value, published_after=published_after, published_before=published_before, accept_language=accept_language)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling EvaluationsApi->list_evaluations: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | **int**| Numéro de page, à partir de 0 | [optional] 
 **offset** | **int**| Position du premier élément (à la place de page) | [optional] 
 **limit** | **int**| Nombre d&#x27;éléments | [optional] [default to 20]
 **sort** | **str**| Tri : metric, value, datasetName, publishDate | [optional] [default to -publishDate]
 **q** | **str**| Recherche dans le jeu de données et le commentaire | [optional] 
 **metric** | [**list[str]**](str.md)| Une ou plusieurs métriques | [optional] 
 **model** | [**str**](.md)| Identifiant du modèle | [optional] 
 **author** | [**str**](.md)| Identifiant de l&#x27;auteur | [optional] 
 **min_value** | **float**|  | [optional] 
 **max_value** | **float**|  | [optional] 
 **published_after** | **date**|  | [optional] 
 **published_before** | **date**|  | [optional] 
 **accept_language** | **str**| Langue des messages et format des dates | [optional] 

### Return type

[**PageV2EvaluationV2**](PageV2EvaluationV2.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/xml, text/csv

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

