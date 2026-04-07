package implementations;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import interfaces.DAOOrderDetail;
import model.Order;
import model.OrderDetail;
import model.OrderDetailId;

public class DAOOrderDetailImpl implements DAOOrderDetail {
	EntityManager em;
	EntityTransaction tx;
	
	public DAOOrderDetailImpl(EntityManager manager, EntityTransaction tx) {
		this.em = manager;
		this.tx = tx;
	}

    public boolean IsDeliverable(int orderNumber) {
    	Order order = em.find(Order.class, orderNumber);
    	return order != null && "In Process".equals(order.getStatus());
    }
    
    @Override
    public OrderDetail GetOrderDetail(int orderNumber, String productCode) throws SQLException {
        return em.find(OrderDetail.class, new OrderDetailId(orderNumber, productCode));
    }

    @Override
    public List<OrderDetail> GetDetailsFromOrder(int orderNumber) throws SQLException {
    	List<OrderDetail> details = null;

    	Order order = em.find(Order.class, orderNumber);

    	if (order != null) {
    		details = em.createNamedQuery("OrderDetail.getDetailsFromOrder", OrderDetail.class)
                    .setParameter("orderId", orderNumber)
                    .getResultList();
    	}

        return details;
    }

    @Override
    public boolean InsertOrderDetail(OrderDetail od) throws SQLException {
    	boolean fet = false;

    	if (od != null && od.getId() != null) {
    		OrderDetail existent = GetOrderDetail(od.getId().getOrderId(), od.getId().getProductId());

    		if (existent == null && IsDeliverable(od.getId().getOrderId())) {
		        try {
			        tx = em.getTransaction();
			        tx.begin();

			        em.persist(od);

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
    public boolean DeleteOrderDetail(int orderNumber, String productCode) throws SQLException {
    	boolean fet = false;

        OrderDetail od = GetOrderDetail(orderNumber, productCode);

        if (od != null && IsDeliverable(orderNumber)) {
	        try {
		        tx = em.getTransaction();
		        tx.begin();

		        em.remove(od);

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

    @Override
    public boolean UpdatePriceFromOrderDetail(int orderNumber, String productCode, double newPrice) throws SQLException {
    	boolean fet = false;

        OrderDetail od = GetOrderDetail(orderNumber, productCode);

        if (od != null && IsDeliverable(orderNumber)) {
	        double oldPrice = od.getPrice();
	        double preuMaxim = oldPrice * 1.2;
	        double preuMinim = oldPrice * 0.8;

	        if (newPrice <= preuMaxim && newPrice >= preuMinim) {
		        try {
			        tx = em.getTransaction();
			        tx.begin();

			        od.setPrice(newPrice);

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