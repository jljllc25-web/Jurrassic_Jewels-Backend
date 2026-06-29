/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.data.domain.Page
 *  org.springframework.data.domain.Pageable
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.data.jpa.repository.Query
 *  org.springframework.data.repository.query.Param
 *  org.springframework.stereotype.Repository
 */
package org.jurassic.server.repository;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.entity.Enquiry;
import org.jurassic.server.entity.EnquiryStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0012\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\t\u001a\u00020\nH'J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH'J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\b\u0001\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH'J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\b\u0001\u0010\u0013\u001a\u00020\u000e2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH'\u00a8\u0006\u0015"}, d2={"Lorg/jurassic/server/repository/EnquiryRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lorg/jurassic/server/entity/Enquiry;", "", "countByStatus", "status", "Lorg/jurassic/server/entity/EnquiryStatus;", "findAllOrderByCreatedAtDesc", "Lorg/springframework/data/domain/Page;", "pageable", "Lorg/springframework/data/domain/Pageable;", "findByEmail", "", "email", "", "findByStatus", "findByStatusOrderByCreatedAtDesc", "findByStatusPaged", "searchEnquiries", "searchTerm", "searchEnquiriesByStatus", "server"})
public interface EnquiryRepository
extends JpaRepository<Enquiry, Long> {
    @NotNull
    public List<Enquiry> findByStatus(@NotNull EnquiryStatus var1);

    @NotNull
    public List<Enquiry> findByEmail(@NotNull String var1);

    @Query(value="SELECT e FROM Enquiry e WHERE e.status = :status ORDER BY e.createdAt DESC")
    @NotNull
    public List<Enquiry> findByStatusOrderByCreatedAtDesc(@Param(value="status") @NotNull EnquiryStatus var1);

    @Query(value="SELECT e FROM Enquiry e ORDER BY e.createdAt DESC")
    @NotNull
    public Page<Enquiry> findAllOrderByCreatedAtDesc(@NotNull Pageable var1);

    @Query(value="SELECT COUNT(e) FROM Enquiry e WHERE e.status = :status")
    public long countByStatus(@Param(value="status") @NotNull EnquiryStatus var1);

    @Query(value="SELECT e FROM Enquiry e WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(e.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(e.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(e.phone) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(e.country) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    @NotNull
    public Page<Enquiry> searchEnquiries(@Param(value="searchTerm") @NotNull String var1, @NotNull Pageable var2);

    @Query(value="SELECT e FROM Enquiry e WHERE e.status = :status ORDER BY e.createdAt DESC")
    @NotNull
    public Page<Enquiry> findByStatusPaged(@Param(value="status") @NotNull EnquiryStatus var1, @NotNull Pageable var2);

    @Query(value="\n        SELECT e FROM Enquiry e WHERE e.status = :status AND (\n            LOWER(e.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR\n            LOWER(e.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR\n            LOWER(e.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR\n            LOWER(e.phone) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR\n            LOWER(e.country) LIKE LOWER(CONCAT('%', :searchTerm, '%')))\n        ORDER BY e.createdAt DESC\n    ")
    @NotNull
    public Page<Enquiry> searchEnquiriesByStatus(@Param(value="searchTerm") @NotNull String var1, @Param(value="status") @NotNull EnquiryStatus var2, @NotNull Pageable var3);
}

