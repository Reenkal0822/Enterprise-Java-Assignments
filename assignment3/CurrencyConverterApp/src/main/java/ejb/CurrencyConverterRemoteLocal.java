/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejb;

import Entity.CurrencyRate;
import jakarta.ejb.Local;
import java.util.Collection;

/**
 *
 * @author root
 */
@Local
public interface CurrencyConverterRemoteLocal {
    double convert(String from, String to, double amount);
    Collection<CurrencyRate> getcurrencydata();
}
