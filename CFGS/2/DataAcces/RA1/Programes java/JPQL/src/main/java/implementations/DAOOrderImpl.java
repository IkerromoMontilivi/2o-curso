package implementations;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import interfaces.DAOOrder;
import model.Order;
import model.OrderDetail;

public class DAOOrderImpl implements DAOOrder {
	EntityManager em;
	EntityTransaction tx;
	
	public DAOOrderImpl(EntityManager manager, EntityTransaction tx) {
		this.em = manager;
		this.tx = tx;
	}
	
    @Override
    public Order GetOrder(int orderNumber) {
        Order order = null;

        try {
            order = em.createNamedQuery("Order.getOrder", Order.class)
                    .setParameter("id", orderNumber)
                    .getSingleResult();
        } catch (Exception e) {
            order = null;
        }

        return order;
    }

    @Override
    public boolean IsDeliverable(int orderNumber) {
        boolean entregable = false;

        Order o = GetOrder(orderNumber);

        if (o != null && "In Process".equals(o.getStatus())) {
            entregable = true;
        }

        return entregable;
    }

    @Override
    public boolean ChangeStatus(int orderNumber, String newStatus) throws SQLException {
        boolean fet = false;

        if (IsDeliverable(orderNumber) && "Shipped".equals(newStatus)) {

            DAOOrderDetailImpl daoDetail = new DAOOrderDetailImpl(em, tx);
            List<OrderDetail> details = daoDetail.GetDetailsFromOrder(orderNumber);

            if (details != null) {
                try {
                    tx = em.getTransaction();
                    tx.begin();

                    for (OrderDetail od : details) {
                        em.createNamedQuery("Product.updateStock")
                                .setParameter("code", od.getId().getProductId())
                                .setParameter("inc", -od.getQuantity())
                                .executeUpdate();
                    }

                    em.createQuery("UPDATE Order o SET o.status = :status WHERE o.orderNumber = :id")
                            .setParameter("status", "Shipped")
                            .setParameter("id", orderNumber)
                            .executeUpdate();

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
}