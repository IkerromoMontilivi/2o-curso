package implementations;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;

import interfaces.DAOProduct;
import model.Product;
import model.ProductLine;

public class DAOProductImpl implements DAOProduct {

    EntityManager em;
    EntityTransaction tx;

    public DAOProductImpl(EntityManager em, EntityTransaction tx) {
        this.em = em;
        this.tx = tx;
    }

    @Override
    public Product GetProduct(String codiArticle) throws SQLException {
        Product p = null;

        try {
            p = em.createNamedQuery("Product.getProduct", Product.class)
                    .setParameter("code", codiArticle)
                    .getSingleResult();
        } catch (Exception e) {
            p = null;
        }

        return p;
    }

    @Override
    public boolean UpdateStock(String codiArticle, int increment) throws SQLException {
        boolean fet = false;

        try {
            tx = em.getTransaction();
            tx.begin();

            int updated = em.createNamedQuery("Product.updateStock")
                    .setParameter("code", codiArticle)
                    .setParameter("inc", increment)
                    .executeUpdate();

            tx.commit();
            fet = updated > 0;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
        }

        return fet;
    }

    @Override
    public List<Product> GetProductsFromProductLineLazy(String productLineCode) throws SQLException {
        List<Product> llista = null;

        ProductLine pl = em.find(ProductLine.class, productLineCode);

        if (pl != null) {
            llista = pl.getProducts();
        }

        return llista;
    }

    @Override
    public List<Product> GetProductsFromProductLineJoinFetch(String productLineCode) throws SQLException {
        List<Product> llista = null;

        ProductLine pl = em.createQuery(
                "SELECT pl FROM ProductLine pl LEFT JOIN FETCH pl.products WHERE pl.idProductLine = :id",
                ProductLine.class
        ).setParameter("id", productLineCode)
        .getResultList()
        .stream()
        .findFirst()
        .orElse(null);
        if (pl != null) {
            llista = pl.getProducts();
        }

        return llista;
    }

    @Override
    public ProductLine GetProductLineFromProductCode(String codiProducte) throws SQLException {
        ProductLine pl = null;

        Product p = GetProduct(codiProducte);

        if (p != null) {
            pl = p.getProductLine();
        }

        return pl;
    }

    @Override
    public int GetProductCountOfProductLine(String codiProductLine) throws SQLException {
        int total = -1;

        ProductLine pl = em.find(ProductLine.class, codiProductLine);

        if (pl != null) {
            total = pl.getProducts().size();
        }

        return total;
    }

    @Override
    public boolean AddProduct(Product p, ProductLine pl) throws SQLException {
        boolean fet = false;

        if (p != null && pl != null) {
            ProductLine managedPL = em.find(ProductLine.class, pl.getIdProductLine());

            if (managedPL != null && em.find(Product.class, p.getProductCode()) == null) {
                try {
                    tx = em.getTransaction();
                    tx.begin();

                    managedPL.addProduct(p);
                    em.persist(p);

                    tx.commit();
                    fet = true;
                } catch (Exception e) {
                    if (tx != null && tx.isActive()) {
                        tx.rollback();
                    }
                }
            }
        }

        return fet;
    }

    @Override
    public boolean DeleteProduct(ProductLine pl, Product p) throws SQLException {
        boolean fet = false;

        if (pl != null && p != null) {
            ProductLine managedPL = em.find(ProductLine.class, pl.getIdProductLine());
            Product managedP = em.find(Product.class, p.getProductCode());

            if (managedPL != null && managedP != null) {
                try {
                    tx = em.getTransaction();
                    tx.begin();

                    managedPL.removeProduct(managedP);

                    tx.commit();
                    fet = true;
                } catch (Exception e) {
                    if (tx != null && tx.isActive()) {
                        tx.rollback();
                    }
                }
            }
        }

        return fet;
    }

    @Override
    public boolean DeleteProduct(String productCode) throws SQLException {
        boolean fet = false;

        Product p = em.find(Product.class, productCode);

        if (p != null) {
            try {
                tx = em.getTransaction();
                tx.begin();

                ProductLine pl = p.getProductLine();
                if (pl != null) {
                    pl.removeProduct(p);
                }

                em.remove(p);

                tx.commit();
                fet = true;
            } catch (Exception e) {
                if (tx != null && tx.isActive()) {
                    tx.rollback();
                }
            }
        }

        return fet;
    }
}