/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatefulEjbClass.java to edit this template
 */
package ejb;

import Entity.PageVisits;
import jakarta.ejb.Stateful;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author root
 */
@Stateful
public class VisitBean implements VisitBeanLocal {

   @PersistenceContext(unitName="visitjpu")
    EntityManager em;
    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")

   @Override
    public int recordVisit(String ip) {

        PageVisits visit = null;

        try {
            // IMPORTANT: Use correct entity class name here
            visit = em.createQuery(
                    "SELECT p FROM PageVisits p WHERE p.ipAddress = :ip",
                    PageVisits.class)
                    .setParameter("ip", ip)
                    .getSingleResult();

            // Increase count
            visit.setVisitCount(visit.getVisitCount() + 1);

        } catch (NoResultException e) {

            // If IP not found → create new record
            visit = new PageVisits();
            visit.setIpAddress(ip);
            visit.setVisitCount(1);

            em.persist(visit);
        }

        return visit.getVisitCount();
    }
}