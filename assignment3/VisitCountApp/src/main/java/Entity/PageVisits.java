/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author root
 */
@Entity
@Table(name = "page_visits")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PageVisits.findAll", query = "SELECT p FROM PageVisits p"),
    @NamedQuery(name = "PageVisits.findById", query = "SELECT p FROM PageVisits p WHERE p.id = :id"),
    @NamedQuery(name = "PageVisits.findByIpAddress", query = "SELECT p FROM PageVisits p WHERE p.ipAddress = :ipAddress"),
    @NamedQuery(name = "PageVisits.findByVisitCount", query = "SELECT p FROM PageVisits p WHERE p.visitCount = :visitCount")})
public class PageVisits implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "ip_address")
    private String ipAddress;
    @Basic(optional = false)
    @NotNull
    @Column(name = "visit_count")
    private int visitCount;

    public PageVisits() {
    }

    public PageVisits(Integer id) {
        this.id = id;
    }

    public PageVisits(Integer id, String ipAddress, int visitCount) {
        this.id = id;
        this.ipAddress = ipAddress;
        this.visitCount = visitCount;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public int getVisitCount() {
        return visitCount;
    }

    public void setVisitCount(int visitCount) {
        this.visitCount = visitCount;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PageVisits)) {
            return false;
        }
        PageVisits other = (PageVisits) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entity.PageVisits[ id=" + id + " ]";
    }
    
}
