from odoo import models, fields

from odoo import models, fields

class TallerCotxe(models.Model):
    _name = 'taller.cotxe'
    _description = 'Cotxe'

    id = fields.Integer(string='id')
    foto = fields.Binary(string='foto')
    model = fields.Char(string='model')
    matricula = fields.Char(string='matricula')
    color = fields.Char(string='color')
    dataCompra = fields.Date(string='dataCompra')

class TallerAvaria(models.Model):
    _name = 'taller.avaria'
    _description = 'Avaria'

    id = fields.Integer(string='id')
    nom = fields.Char(string='nom')
    descripcio = fields.Text(string='descripcio')
    dataEntrada = fields.Date(string='dataEntrada')
    DataSortida = fields.Date(string='DataSortida')
    preu = fields.Float(string='preu')
    
    cotxe_id = fields.Many2one('taller.cotxe', string='Cotxe')