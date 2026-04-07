# -*- coding: utf-8 -*-
{
    'name': "modul_todo",

    'summary': "Modul demostratiu de tasques",

    'description': """
        Modul demostratiu de tasques per a Odoo 18. Permet crear i gestionar tasques amb un títol i una data final.
    """,

    'author': "Montilivi Software",
    'website': "https://institutmontilivi.cat",

    'category': 'Demostració',
    'version': '0.1',

    'depends': ['base'],

    'data': [
        'security/ir.model.access.csv',
        'views/views.xml',
        'views/templates.xml',
    ],

    'images': ['static/description/icon.png'],        

    'demo': [
        'demo/demo.xml',
    ],

    'installable': True,
    'application': True,

}