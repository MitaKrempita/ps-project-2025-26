package main.interfaces.repositories.spring;

import main.interfaces.persistance.InvoiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface SpringInvoiceJpaRepository extends JpaRepository<InvoiceEntity,Integer> {

    @Transactional
    @Modifying
    @Query("UPDATE InvoiceEntity i SET i.subtotal = :subtotal, i.totalAmount = :totalAmount, i.status = :status WHERE i.id = :id")
    int updateInvoice(@Param("id") Integer id,
                      @Param("subtotal") Double subtotal,
                      @Param("totalAmount") Double totalAmount,
                      @Param("status") String status);
}
