from odoo import models, fields

class MusicaArtista(models.Model):
    _name = 'musica.artista'
    _description = 'Artista musical'

    nom = fields.Char(string='Nom', required=True)
    datanaix = fields.Date(string='Data naixement')

class MusicaCanco(models.Model):
    _name = 'musica.canco'
    _description = 'Canço musical'

    titol = fields.Char(string='Títol', required=True)
    minuts = fields.Float(string='Duració', required=True)
    lletra = fields.Text(string='Lletra')
    artista_id = fields.Many2one('musica.artista', string='Artista')