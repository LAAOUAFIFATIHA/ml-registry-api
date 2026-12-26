'use strict';

var utils = require('../utils/writer.js');
var Tags = require('../service/TagsService');

module.exports.listTags = function listTags (req, res, next, page, limit, sort, q, acceptLanguage) {
  Tags.listTags(page, limit, sort, q, acceptLanguage)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};
