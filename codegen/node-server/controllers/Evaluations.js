'use strict';

var utils = require('../utils/writer.js');
var Evaluations = require('../service/EvaluationsService');

module.exports.createEvaluation = function createEvaluation (req, res, next, body, acceptLanguage) {
  Evaluations.createEvaluation(body, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.deleteEvaluation = function deleteEvaluation (req, res, next, id, acceptLanguage) {
  Evaluations.deleteEvaluation(id, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.getEvaluation = function getEvaluation (req, res, next, id, acceptLanguage) {
  Evaluations.getEvaluation(id, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.listEvaluations = function listEvaluations (req, res, next, page, offset, limit, sort, q, metric, model, author, minValue, maxValue, publishedAfter, publishedBefore, acceptLanguage) {
  Evaluations.listEvaluations(page, offset, limit, sort, q, metric, model, author, minValue, maxValue, publishedAfter, publishedBefore, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};
