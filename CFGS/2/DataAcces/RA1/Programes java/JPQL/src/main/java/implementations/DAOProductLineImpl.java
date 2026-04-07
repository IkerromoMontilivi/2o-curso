package implementations;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;

import interfaces.DAOProductLine;
import model.Product;
import model.ProductLine;

public class DAOProductLineImpl implements DAOProductLine {

    private EntityManager em;
    private EntityTransaction tx;

    public DAOProductLineImpl(EntityManager em, EntityTransaction tx) {
        this.em = em;
        this.tx = tx;
    }

    @Override
    public boolean CreateProductLine(ProductLine pl) {
        boolean fet = false;

        try {
            tx = em.getTransaction();
            tx.begin();

            em.persist(pl);

            tx.commit();
            fet = true;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
        }

        return fet;
    }

    @Override
    public boolean UpdateProductLine(ProductLine plInput) {
        boolean fet = false;

        try {
            tx = em.getTransaction();
            tx.begin();

            ProductLine plOutput = em.find(ProductLine.class, plInput.getIdProductLine());

            if (plOutput != null) {
                plOutput.setDescripcio(plInput.getDescripcio());
                tx.commit();
                fet = true;
            } else {
                tx.rollback();
            }
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
        }

        return fet;
    }

    @Override
    public boolean DeleteProductLine(ProductLine productLine) {
        boolean fet = false;

        try {
            tx = em.getTransaction();
            tx.begin();

            ProductLine plOutput = em.find(ProductLine.class, productLine.getIdProductLine());

            if (plOutput != null) {
                em.remove(plOutput);
                tx.commit();
                fet = true;
            } else {
                tx.rollback();
            }
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
        }

        return fet;
    }

    @Override
    public ProductLine FindById(String codi) {
        ProductLine pl = null;

        try {
            TypedQuery<ProductLine> query = em.createQuery(
                    "SELECT p FROM ProductLine p WHERE p.idProductLine = :id",
                    ProductLine.class
            );
            query.setParameter("id", codi);

            List<ProductLine> result = query.getResultList();
            pl = result.isEmpty() ? null : result.get(0);
        } catch (Exception e) {
            pl = null;
        }

        return pl;
    }

    @Override
    public boolean CreateProductLineWithProducts(ProductLine pl, List<Product> products) {
        boolean fet = false;

        if (pl != null && products != null) {
            try {
                tx = em.getTransaction();
                tx.begin();

                for (Product p : products) {
                    pl.addProduct(p);
                }

                em.persist(pl);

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