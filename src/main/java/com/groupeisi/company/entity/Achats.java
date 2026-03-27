package com.groupeisi.company.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.proxy.HibernateProxy;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "achats")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Achats implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_p", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date dateP;

    @Column(nullable = false)
    private Double quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    @ToString.Exclude
    private Produits product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    private UserAccount user;

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        
        Class<?> oEffectiveClass = o instanceof HibernateProxy hibernateProxy 
                ? hibernateProxy.getHibernateLazyInitializer().getPersistentClass() 
                : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy hibernateProxy 
                ? hibernateProxy.getHibernateLazyInitializer().getPersistentClass() 
                : this.getClass();
                
        if (thisEffectiveClass != oEffectiveClass) return false;
        
        Achats that = (Achats) (o instanceof HibernateProxy hibernateProxy 
                ? hibernateProxy.getHibernateLazyInitializer().getImplementation() 
                : o);
                
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy hibernateProxy 
                ? hibernateProxy.getHibernateLazyInitializer().getPersistentClass().hashCode() 
                : getClass().hashCode();
    }
}