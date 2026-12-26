'use strict';

var utils = require('../utils/writer.js');
var Modeles = require('../service/ModelesService');

module.exports.createModel = function createModel (req, res, next, body, acceptLanguage) {
  Modeles.createModel(body, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.deleteModel = function deleteModel (req, res, next, id, acceptLanguage) {
  Modeles.deleteModel(id, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.getModel = function getModel (req, res, next, id, acceptLanguage) {
  Modeles.getModel(id, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.listModels = function listModels (req, res, next, page, offset, limit, sort, q, searchIn, framework, tag, owner, minDownloads, maxDownloads, metric, minValue, maxValue, publishedAfter, publishedBefore, acceptLanguage) {
  Modeles.listModels(page, offset, limit, sort, q, searchIn, framework, tag, owner, minDownloads, maxDownloads, metric, minValue, maxValue, publishedAfter, publishedBefore, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.updateModel = function updateModel (req, res, next, body, id, acceptLanguage) {
  Modeles.updateModel(body, id, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};
