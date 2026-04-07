from odoo import models, fields

class TodoTasca(models.Model):
    _name = 'todo.tasca'
    _description = 'Tasca Todo'

    titol = fields.Char(string='Títol', required=True)
    data_final = fields.Date(string='Data final')
    data_inici = fields.Date(string='Data de inici')

    