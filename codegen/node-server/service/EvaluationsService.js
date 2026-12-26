'use strict';


/**
 * Ajouter une évaluation
 *
 * body EvaluationCreateRequest 
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns evaluation
 **/
exports.createEvaluation = function(body,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "metric" : "metric",
  "_links" : {
    "key" : {
      "method" : "method",
      "href" : "href",
      "title" : "title"
    }
  },
  "author" : {
    "firstName" : "firstName",
    "lastName" : "lastName",
    "id" : "id",
    "title" : "title",
    "picture" : "picture"
  },
  "datasetName" : "datasetName",
  "publishDate" : "2000-01-23T04:56:07.000+00:00",
  "publishDateText" : "26/12/2026 14:30",
  "comment" : "comment",
  "model" : "model",
  "id" : "id",
  "value" : 0.8008281904610115
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}


/**
 * Supprimer une évaluation
 *
 * id UUID 
 * acceptLanguage String Langue des messages et format des dates (optional)
 * no response value expected for this operation
 **/
exports.deleteEvaluation = function(id,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    resolve();
  });
}


/**
 * Consulter une évaluation
 *
 * id UUID 
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns evaluation
 **/
exports.getEvaluation = function(id,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "metric" : "metric",
  "_links" : {
    "key" : {
      "method" : "method",
      "href" : "href",
      "title" : "title"
    }
  },
  "author" : {
    "firstName" : "firstName",
    "lastName" : "lastName",
    "id" : "id",
    "title" : "title",
    "picture" : "picture"
  },
  "datasetName" : "datasetName",
  "publishDate" : "2000-01-23T04:56:07.000+00:00",
  "publishDateText" : "26/12/2026 14:30",
  "comment" : "comment",
  "model" : "model",
  "id" : "id",
  "value" : 0.8008281904610115
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}


/**
 * Lister et filtrer des évaluations
 *
 * page Integer Numéro de page, à partir de 0 (optional)
 * offset Integer Position du premier élément (à la place de page) (optional)
 * limit Integer Nombre d'éléments (optional)
 * sort String Tri : metric, value, datasetName, publishDate (optional)
 * q String Recherche dans le jeu de données et le commentaire (optional)
 * metric List Une ou plusieurs métriques (optional)
 * model UUID Identifiant du modèle (optional)
 * author UUID Identifiant de l'auteur (optional)
 * minValue Double  (optional)
 * maxValue Double  (optional)
 * publishedAfter date  (optional)
 * publishedBefore date  (optional)
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns PageV2EvaluationV2
 **/
exports.listEvaluations = function(page,offset,limit,sort,q,metric,model,author,minValue,maxValue,publishedAfter,publishedBefore,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "total" : 6,
  "data" : [ {
    "metric" : "metric",
    "_links" : {
      "key" : {
        "method" : "method",
        "href" : "href",
        "title" : "title"
      }
    },
    "author" : {
      "firstName" : "firstName",
      "lastName" : "lastName",
      "id" : "id",
      "title" : "title",
      "picture" : "picture"
    },
    "datasetName" : "datasetName",
    "publishDate" : "2000-01-23T04:56:07.000+00:00",
    "publishDateText" : "26/12/2026 14:30",
    "comment" : "comment",
    "model" : "model",
    "id" : "id",
    "value" : 0.8008281904610115
  }, {
    "metric" : "metric",
    "_links" : {
      "key" : {
        "method" : "method",
        "href" : "href",
        "title" : "title"
      }
    },
    "author" : {
      "firstName" : "firstName",
      "lastName" : "lastName",
      "id" : "id",
      "title" : "title",
      "picture" : "picture"
    },
    "datasetName" : "datasetName",
    "publishDate" : "2000-01-23T04:56:07.000+00:00",
    "publishDateText" : "26/12/2026 14:30",
    "comment" : "comment",
    "model" : "model",
    "id" : "id",
    "value" : 0.8008281904610115
  } ],
  "offset" : 1,
  "_links" : { },
  "limit" : 5
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}

