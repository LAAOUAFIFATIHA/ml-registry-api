'use strict';


/**
 * Ajouter un utilisateur
 *
 * body UserCreateRequest 
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns user
 **/
exports.createUser = function(body,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "lastName" : "lastName",
  "_links" : {
    "key" : {
      "method" : "method",
      "href" : "href",
      "title" : "title"
    }
  },
  "registerDateText" : "26/12/2026 14:30",
  "dateOfBirth" : "2000-01-23",
  "title" : "title",
  "picture" : "picture",
  "firstName" : "firstName",
  "phone" : "phone",
  "organization" : "organization",
  "location" : {
    "country" : "country",
    "city" : "city",
    "street" : "street",
    "timezone" : "timezone",
    "state" : "state"
  },
  "id" : "id",
  "email" : "email",
  "registerDate" : "2000-01-23T04:56:07.000+00:00"
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}


/**
 * Supprimer un utilisateur, ses modèles et ses évaluations
 *
 * id UUID 
 * acceptLanguage String Langue des messages et format des dates (optional)
 * no response value expected for this operation
 **/
exports.deleteUser = function(id,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    resolve();
  });
}


/**
 * Consulter un utilisateur
 *
 * id UUID 
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns user
 **/
exports.getUser = function(id,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "lastName" : "lastName",
  "_links" : {
    "key" : {
      "method" : "method",
      "href" : "href",
      "title" : "title"
    }
  },
  "registerDateText" : "26/12/2026 14:30",
  "dateOfBirth" : "2000-01-23",
  "title" : "title",
  "picture" : "picture",
  "firstName" : "firstName",
  "phone" : "phone",
  "organization" : "organization",
  "location" : {
    "country" : "country",
    "city" : "city",
    "street" : "street",
    "timezone" : "timezone",
    "state" : "state"
  },
  "id" : "id",
  "email" : "email",
  "registerDate" : "2000-01-23T04:56:07.000+00:00"
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}


/**
 * Lister et rechercher des utilisateurs
 *
 * page Integer Numéro de page, à partir de 0 (optional)
 * offset Integer Position du premier élément (à la place de page) (optional)
 * limit Integer Nombre d'éléments (optional)
 * sort String Tri : firstName, lastName, organization, registerDate (optional)
 * q String Recherche dans le prénom, le nom et l'organisation (optional)
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns PageV2UserV2
 **/
exports.listUsers = function(page,offset,limit,sort,q,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "total" : 0,
  "data" : [ {
    "lastName" : "lastName",
    "_links" : {
      "key" : {
        "method" : "method",
        "href" : "href",
        "title" : "title"
      }
    },
    "registerDateText" : "26/12/2026 14:30",
    "dateOfBirth" : "2000-01-23",
    "title" : "title",
    "picture" : "picture",
    "firstName" : "firstName",
    "phone" : "phone",
    "organization" : "organization",
    "location" : {
      "country" : "country",
      "city" : "city",
      "street" : "street",
      "timezone" : "timezone",
      "state" : "state"
    },
    "id" : "id",
    "email" : "email",
    "registerDate" : "2000-01-23T04:56:07.000+00:00"
  }, {
    "lastName" : "lastName",
    "_links" : {
      "key" : {
        "method" : "method",
        "href" : "href",
        "title" : "title"
      }
    },
    "registerDateText" : "26/12/2026 14:30",
    "dateOfBirth" : "2000-01-23",
    "title" : "title",
    "picture" : "picture",
    "firstName" : "firstName",
    "phone" : "phone",
    "organization" : "organization",
    "location" : {
      "country" : "country",
      "city" : "city",
      "street" : "street",
      "timezone" : "timezone",
      "state" : "state"
    },
    "id" : "id",
    "email" : "email",
    "registerDate" : "2000-01-23T04:56:07.000+00:00"
  } ],
  "offset" : 6,
  "_links" : { },
  "limit" : 1
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}


/**
 * Modifier un utilisateur (sauf son e-mail)
 *
 * body UserUpdateRequest 
 * id UUID 
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns user
 **/
exports.updateUser = function(body,id,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "lastName" : "lastName",
  "_links" : {
    "key" : {
      "method" : "method",
      "href" : "href",
      "title" : "title"
    }
  },
  "registerDateText" : "26/12/2026 14:30",
  "dateOfBirth" : "2000-01-23",
  "title" : "title",
  "picture" : "picture",
  "firstName" : "firstName",
  "phone" : "phone",
  "organization" : "organization",
  "location" : {
    "country" : "country",
    "city" : "city",
    "street" : "street",
    "timezone" : "timezone",
    "state" : "state"
  },
  "id" : "id",
  "email" : "email",
  "registerDate" : "2000-01-23T04:56:07.000+00:00"
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}

