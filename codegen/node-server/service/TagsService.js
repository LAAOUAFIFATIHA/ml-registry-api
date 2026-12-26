'use strict';


/**
 * Lister et rechercher les tags
 *
 * page Integer  (optional)
 * limit Integer  (optional)
 * sort String Tri par nom : name ou -name (optional)
 * q String Texte recherché (optional)
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns PageV2TagV2
 **/
exports.listTags = function(page,limit,sort,q,acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "total" : 0,
  "data" : [ {
    "_links" : {
      "key" : {
        "method" : "method",
        "href" : "href",
        "title" : "title"
      }
    },
    "name" : "name"
  }, {
    "_links" : {
      "key" : {
        "method" : "method",
        "href" : "href",
        "title" : "title"
      }
    },
    "name" : "name"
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

