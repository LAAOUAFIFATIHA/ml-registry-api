'use strict';


/**
 * Ajouter un modèle
 *
 * body ModelCreateRequest 
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns model
 **/
exports.createModel = function(body,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "owner" : {
    "firstName" : "firstName",
    "lastName" : "lastName",
    "id" : "id",
    "title" : "title",
    "picture" : "picture"
  },
  "framework" : "framework",
  "downloads" : 0,
  "_links" : {
    "key" : {
      "method" : "method",
      "href" : "href",
      "title" : "title"
    }
  },
  "name" : "name",
  "publishDate" : "2000-01-23T04:56:07.000+00:00",
  "description" : "description",
  "artifactUrl" : "artifactUrl",
  "publishDateText" : "26/12/2026 14:30",
  "id" : "id",
  "version" : "version",
  "tags" : [ "tags", "tags" ]
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}


/**
 * Supprimer un modèle et ses évaluations
 *
 * id UUID 
 * acceptLanguage String Langue des messages et format des dates (optional)
 * no response value expected for this operation
 **/
exports.deleteModel = function(id,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    resolve();
  });
}


/**
 * Consulter un modèle
 *
 * id UUID 
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns model
 **/
exports.getModel = function(id,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "owner" : {
    "firstName" : "firstName",
    "lastName" : "lastName",
    "id" : "id",
    "title" : "title",
    "picture" : "picture"
  },
  "framework" : "framework",
  "downloads" : 0,
  "_links" : {
    "key" : {
      "method" : "method",
      "href" : "href",
      "title" : "title"
    }
  },
  "name" : "name",
  "publishDate" : "2000-01-23T04:56:07.000+00:00",
  "description" : "description",
  "artifactUrl" : "artifactUrl",
  "publishDateText" : "26/12/2026 14:30",
  "id" : "id",
  "version" : "version",
  "tags" : [ "tags", "tags" ]
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}


/**
 * Lister, filtrer, trier et rechercher des modèles
 *
 * page Integer Numéro de page, à partir de 0 (optional)
 * offset Integer Position du premier élément (à la place de page) (optional)
 * limit Integer Nombre d'éléments (optional)
 * sort String Tri : name, framework, version, downloads, publishDate ; - pour l'ordre décroissant (optional)
 * q String Texte recherché (optional)
 * searchIn List Champs de la recherche : name, description (optional)
 * framework List Un ou plusieurs frameworks (optional)
 * tag String Tag (optional)
 * owner UUID Identifiant du propriétaire (optional)
 * minDownloads Integer  (optional)
 * maxDownloads Integer  (optional)
 * metric String Modèles évalués avec cette métrique (optional)
 * minValue Double Valeur minimale de la métrique (optional)
 * maxValue Double Valeur maximale de la métrique (optional)
 * publishedAfter date Publié à partir de cette date (optional)
 * publishedBefore date Publié jusqu'à cette date (optional)
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns PageV2ModelV2
 **/
exports.listModels = function(page,offset,limit,sort,q,searchIn,framework,tag,owner,minDownloads,maxDownloads,metric,minValue,maxValue,publishedAfter,publishedBefore,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "total" : 6,
  "data" : [ {
    "owner" : {
      "firstName" : "firstName",
      "lastName" : "lastName",
      "id" : "id",
      "title" : "title",
      "picture" : "picture"
    },
    "framework" : "framework",
    "downloads" : 0,
    "_links" : {
      "key" : {
        "method" : "method",
        "href" : "href",
        "title" : "title"
      }
    },
    "name" : "name",
    "publishDate" : "2000-01-23T04:56:07.000+00:00",
    "description" : "description",
    "artifactUrl" : "artifactUrl",
    "publishDateText" : "26/12/2026 14:30",
    "id" : "id",
    "version" : "version",
    "tags" : [ "tags", "tags" ]
  }, {
    "owner" : {
      "firstName" : "firstName",
      "lastName" : "lastName",
      "id" : "id",
      "title" : "title",
      "picture" : "picture"
    },
    "framework" : "framework",
    "downloads" : 0,
    "_links" : {
      "key" : {
        "method" : "method",
        "href" : "href",
        "title" : "title"
      }
    },
    "name" : "name",
    "publishDate" : "2000-01-23T04:56:07.000+00:00",
    "description" : "description",
    "artifactUrl" : "artifactUrl",
    "publishDateText" : "26/12/2026 14:30",
    "id" : "id",
    "version" : "version",
    "tags" : [ "tags", "tags" ]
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


/**
 * Modifier un modèle
 *
 * body ModelUpdateRequest 
 * id UUID 
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns model
 **/
exports.updateModel = function(body,id,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "owner" : {
    "firstName" : "firstName",
    "lastName" : "lastName",
    "id" : "id",
    "title" : "title",
    "picture" : "picture"
  },
  "framework" : "framework",
  "downloads" : 0,
  "_links" : {
    "key" : {
      "method" : "method",
      "href" : "href",
      "title" : "title"
    }
  },
  "name" : "name",
  "publishDate" : "2000-01-23T04:56:07.000+00:00",
  "description" : "description",
  "artifactUrl" : "artifactUrl",
  "publishDateText" : "26/12/2026 14:30",
  "id" : "id",
  "version" : "version",
  "tags" : [ "tags", "tags" ]
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}

