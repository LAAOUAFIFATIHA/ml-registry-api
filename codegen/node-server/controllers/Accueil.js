'use strict';

var utils = require('../utils/writer.js');
var Accueil = require('../service/AccueilService');

module.exports.getHome = function getHome (req, res, next, acceptLanguage) {
  Accueil.getHome(acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};
