'use strict';

var utils = require('../utils/writer.js');
var Utilisateurs = require('../service/UtilisateursService');

module.exports.createUser = function createUser (req, res, next, body, acceptLanguage) {
  Utilisateurs.createUser(body, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.deleteUser = function deleteUser (req, res, next, id, acceptLanguage) {
  Utilisateurs.deleteUser(id, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.getUser = function getUser (req, res, next, id, acceptLanguage) {
  Utilisateurs.getUser(id, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.listUsers = function listUsers (req, res, next, page, offset, limit, sort, q, acceptLanguage) {
  Utilisateurs.listUsers(page, offset, limit, sort, q, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.updateUser = function updateUser (req, res, next, body, id, acceptLanguage) {
  Utilisateurs.updateUser(body, id, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};
