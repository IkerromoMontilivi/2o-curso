{
    'name': "Mòdul de Taller",
    'version': '1.0',
    'summary': "Gestió d'avaries i cotxes",
    'description': """
        Mòdul per al projecte del taller.
        Permet gestionar una base de dades de cotxes i les seves avaries.
    """,
    'author': "Iker",
    'website': "https://www.tuweb.com",
    'category': 'Custom',
    'depends': ['base'],
    'data': [
        'security/ir.model.access.csv',
        'views/views.xml',
        'views/templates.xml',
    ],
    'installable': True,
    'application': True,
    'auto_install': False,
}