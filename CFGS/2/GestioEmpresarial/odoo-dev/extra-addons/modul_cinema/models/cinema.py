from odoo import models, fields, api
from datetime import date

class CinemaGenere(models.Model):
    _name = 'cinema.genere'
    _description = 'Género de película'

    name = fields.Char(string='Nombre', required=True)
    pelicula_ids = fields.Many2many('cinema.pelicula', string='Películas')
    num_pelicules = fields.Integer(string='Número de películas', compute='_compute_num_pelicules')

    @api.depends('pelicula_ids')
    def _compute_num_pelicules(self):
        for record in self:
            record.num_pelicules = len(record.pelicula_ids)

class CinemaDirector(models.Model):
    _name = 'cinema.director'
    _description = 'Director de cine'
    _rec_name = 'display_name'

    nom = fields.Char(string='Nombre', required=True)
    cognom = fields.Char(string='Apellido', required=True)
    display_name = fields.Char(compute='_compute_display_name')
    datanaix = fields.Date(string='Fecha de nacimiento')
    bibliografia = fields.Text(string='Bibliografía')
    pelicula_ids = fields.One2many('cinema.pelicula', 'director_id', string='Películas')

    @api.depends('nom', 'cognom')
    def _compute_display_name(self):
        for record in self:
            record.display_name = f"{record.nom} {record.cognom}"

class CinemaActor(models.Model):
    _name = 'cinema.actor'
    _description = 'Actor de cine'
    _rec_name = 'display_name'

    nom = fields.Char(string='Nombre', required=True)
    cognom = fields.Char(string='Apellido', required=True)
    display_name = fields.Char(compute='_compute_display_name')
    datanaix = fields.Date(string='Fecha de nacimiento')
    bibliografia = fields.Text(string='Bibliografía')
    pelicula_ids = fields.Many2many('cinema.pelicula', string='Películas')
    edat = fields.Integer(string='Edad', compute='_compute_edat')

    @api.depends('nom', 'cognom')
    def _compute_display_name(self):
        for record in self:
            record.display_name = f"{record.nom} {record.cognom}"

    @api.depends('datanaix')
    def _compute_edat(self):
        today = date.today()
        for record in self:
            if record.datanaix:
                record.edat = today.year - record.datanaix.year - ((today.month, today.day) < (record.datanaix.month, record.datanaix.day))
            else:
                record.edat = 0

class CinemaPelicula(models.Model):
    _name = 'cinema.pelicula'
    _description = 'Película'

    name = fields.Char(string='Título', required=True)
    pais = fields.Char(string='País')
    any = fields.Integer(string='Año')
    duracio = fields.Integer(string='Duración (min)')
    puntuacio = fields.Float(string='Puntuación')
    resum = fields.Text(string='Resumen')
    
    director_id = fields.Many2one('cinema.director', string='Director')
    genere_ids = fields.Many2many('cinema.genere', string='Géneros')
    actor_ids = fields.Many2many('cinema.actor', string='Actores')
    antiguitat = fields.Integer(string='Antigüedad', compute='_compute_antiguitat')

    @api.depends('any')
    def _compute_antiguitat(self):
        current_year = date.today().year
        for record in self:
            if record.any:
                record.antiguitat = current_year - record.any
            else:
                record.antiguitat = 0