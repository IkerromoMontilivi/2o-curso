# -*- coding: utf-8 -*-
# from odoo import http


# class ModulMusica(http.Controller):
#     @http.route('/modul_musica/modul_musica', auth='public')
#     def index(self, **kw):
#         return "Hello, world"

#     @http.route('/modul_musica/modul_musica/objects', auth='public')
#     def list(self, **kw):
#         return http.request.render('modul_musica.listing', {
#             'root': '/modul_musica/modul_musica',
#             'objects': http.request.env['modul_musica.modul_musica'].search([]),
#         })

#     @http.route('/modul_musica/modul_musica/objects/<model("modul_musica.modul_musica"):obj>', auth='public')
#     def object(self, obj, **kw):
#         return http.request.render('modul_musica.object', {
#             'object': obj
#         })

