'use strict';


/**
 * Point d'entrée : liens vers toutes les ressources
 *
 * acceptLanguage String Langue des messages et format des dates (optional)
 * returns home
 **/
exports.getHome = function(acceptLanguage) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "date" : "date",
  "_links" : {
    "key" : {
      "method" : "method",
      "href" : "href",
      "title" : "title"
    }
  },
  "language" : "language",
  "message" : "message"
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}

