from flask import Flask, render_template_string
import odoorpc

app = Flask(__name__)

odoo = odoorpc.ODOO('127.0.0.1', port=8069)
odoo.login('admin', 'admin@admin.com', '61e0125c9e2bc68a2cecb331b488f190f52defab')

@app.route("/contacts")
def list_contacts():
    partners = odoo.env['res.partner'].search_read([], ['name', 'email'])
    html = "<h1>Contactos</h1><ul>"
    for p in partners:
        html += f"<li>{p['name']} - {p['email']} <a href='/contacts/{p['id']}'>Ver detalle</a></li>"
    html += "</ul>"
    return html

@app.route("/contacts/<int:partner_id>")
def contact_detail(partner_id):
    p = odoo.env['res.partner'].read([partner_id], ['name', 'phone', 'street', 'parent_id'])[0]
    return f"""
        <h1>{p['name']}</h1>
        <p>Teléfono: {p.get('phone')}</p>
        <p>Dirección: {p.get('street')}</p>
        <p>Compañía: {p['parent_id'][1] if p.get('parent_id') else 'N/A'}</p>
        <a href='/contacts'>Volver</a>
    """

@app.route("/products")
def list_products():
    products = odoo.env['product.product'].search_read([], ['name', 'list_price', 'qty_available'])
    html = "<h1>Productos</h1><ul>"
    for pr in products:
        html += f"<li>{pr['name']} - {pr['list_price']}€ (Stock: {pr['qty_available']}) <a href='/products/{pr['id']}'>Ver detalle</a></li>"
    html += "</ul>"
    return html

@app.route("/products/<int:product_id>")
def product_detail(product_id):
    pr = odoo.env['product.product'].read([product_id], ['name', 'description_sale', 'default_code'])[0]
    return f"""
        <h1>{pr['name']}</h1>
        <p>Referencia: {pr.get('default_code')}</p>
        <p>Descripción: {pr.get('description_sale')}</p>
        <a href='/products'>Volver</a>
    """

@app.route("/stock-low")
def stock_low():
    products = odoo.env['product.product'].search_read([('qty_available', '<', 5)], ['name', 'qty_available'])
    html = "<h1>Alerta de Stock Bajo (Menos de 5 unidades)</h1><ul>"
    for pr in products:
        html += f"<li>{pr['name']} - Unidades: {pr['qty_available']}</li>"
    html += "</ul>"
    return html

if __name__ == "__main__":
    app.run(port=5000)