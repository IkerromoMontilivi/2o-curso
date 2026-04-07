package implementations;

import java.sql.SQLException;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import interfaces.DAOCustomer;
import model.Customer;
import model.CustomerAddress;

public class DAOCustomerImpl implements DAOCustomer {

    private EntityManager em;
    private EntityTransaction tx;

    public DAOCustomerImpl(EntityManager em, EntityTransaction tx) {
        this.em = em;
        this.tx = tx;
    }

    @Override
    public Customer GetCustomer(int customerNumber) throws SQLException {
        Customer c = null;

        try {
            c = em.find(Customer.class, customerNumber);

            if (c != null && c.getAddress() != null) {
                c.getAddress().getAddressId();
            }
        } catch (Exception e) {
            c = null;
        }

        return c;
    }

    @Override
    public boolean InsertCustomer(Customer unCustomer, CustomerAddress unaAdresa) throws SQLException {
        boolean fet = false;

        if (unCustomer != null && unaAdresa != null && em.find(Customer.class, unCustomer.getCustomerNumber()) == null) {
            try {
                tx = em.getTransaction();
                tx.begin();

                em.persist(unCustomer);

                unaAdresa.setCustomer(unCustomer);
                unCustomer.setAddress(unaAdresa);

                em.persist(unaAdresa);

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
    public boolean UpdateCustomerContact(int customerNumber, String lastName, String firstName) throws SQLException {
        boolean fet = false;

        Customer c = em.find(Customer.class, customerNumber);

        if (c != null) {
            try {
                tx = em.getTransaction();
                tx.begin();

                c.setContactLastName(lastName);
                c.setContactFirstName(firstName);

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
    public boolean UpdateCustomerAddress(int customerNumber, CustomerAddress adr) throws SQLException {
        boolean fet = false;

        Customer c = em.find(Customer.class, customerNumber);

        if (c != null && adr != null) {
            try {
                tx = em.getTransaction();
                tx.begin();

                CustomerAddress antiga = c.getAddress();

                if (antiga != null) {
                    antiga.setAddressLine1(adr.getAddressLine1());
                    antiga.setAddressLine2(adr.getAddressLine2());
                    antiga.setCity(adr.getCity());
                    antiga.setState(adr.getState());
                    antiga.setCountry(adr.getCountry());
                    antiga.setPostalCode(adr.getPostalCode());
                } else {
                    adr.setCustomer(c);
                    c.setAddress(adr);
                    em.persist(adr);
                }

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
    public boolean DeleteCustomerAddress(int customerNumber) throws SQLException {
        boolean fet = false;

        Customer c = em.find(Customer.class, customerNumber);

        if (c != null && c.getAddress() != null) {
            try {
                tx = em.getTransaction();
                tx.begin();

                CustomerAddress adr = c.getAddress();
                c.setAddress(null);
                adr.setCustomer(null);

                em.remove(adr);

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
    public boolean DeleteCustomer(int customerNumber) throws SQLException {
        boolean fet = false;

        Customer c = em.find(Customer.class, customerNumber);

        if (c != null) {
            try {
                tx = em.getTransaction();
                tx.begin();

                if (c.getAddress() != null) {
                    CustomerAddress adr = c.getAddress();
                    c.setAddress(null);
                    adr.setCustomer(null);
                    em.remove(adr);
                }

                em.remove(c);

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