{
    'name': 'Mòdul Cinema',
    'version': '1.0',
    'category': 'Tools',
    'summary': 'Gestión de películas, directores y actores',
    'depends': ['base'],
    'data': [
        'security/ir.model.access.csv',
        'views/cinema_views.xml',
    ],
    'installable': True,
    'application': True,
}