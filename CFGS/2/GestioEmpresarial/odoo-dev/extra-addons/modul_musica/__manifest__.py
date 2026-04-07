{
    'name': "Mòdul de Música",
    'version': '1.0',
    'summary': "Gestió de cançons i artistes",
    'description': """
        Mòdul per al projecte de música.
        Permet gestionar una base de dades de música.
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
    'demo': [
        'demo/demo.xml',
    ],
    'installable': True,
    'application': True,
    'auto_install': False,
}