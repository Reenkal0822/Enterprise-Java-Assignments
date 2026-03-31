/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejb;

import Entity.CurrencyRate;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Collection;

/**
 *
 * @author root
 */
@Stateless
public class CurrencyConverterRemote implements CurrencyConverterRemoteLocal {
    @PersistenceContext(unitName="currency_pbu")
    EntityManager em;
   
    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
     @Override
    public double convert(String from, String to, double amount) {
        
         CurrencyRate rate = em.createQuery(
            "SELECT c FROM CurrencyRate c WHERE c.fromCurrency = :from AND c.toCurrency = :to",
            CurrencyRate.class)
            .setParameter("from", from)
            .setParameter("to", to)
            .getSingleResult();

    return amount * rate.getRate();

    }

    @Override
    public Collection<CurrencyRate> getcurrencydata() {
        return em.createNamedQuery("CurrencyRate.findAll", CurrencyRate.class)
                 .getResultList();
    }
    
}
