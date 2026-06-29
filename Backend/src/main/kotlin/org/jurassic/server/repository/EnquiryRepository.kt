package org.jurassic.server.repository

import org.jurassic.server.entity.Enquiry
import org.jurassic.server.entity.EnquiryStatus
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface EnquiryRepository : JpaRepository<Enquiry, Long> {
    
    fun findByStatus(status: EnquiryStatus): List<Enquiry>
    
    fun findByEmail(email: String): List<Enquiry>
    
    @Query("SELECT e FROM Enquiry e WHERE e.status = :status ORDER BY e.createdAt DESC")
    fun findByStatusOrderByCreatedAtDesc(@Param("status") status: EnquiryStatus): List<Enquiry>
    
    @Query("SELECT e FROM Enquiry e ORDER BY e.createdAt DESC")
    fun findAllOrderByCreatedAtDesc(pageable: Pageable): Page<Enquiry>
    
    @Query("SELECT COUNT(e) FROM Enquiry e WHERE e.status = :status")
    fun countByStatus(@Param("status") status: EnquiryStatus): Long
    
    @Query("SELECT e FROM Enquiry e WHERE " +
           "LOWER(e.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(e.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(e.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(e.phone) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(e.country) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    fun searchEnquiries(@Param("searchTerm") searchTerm: String, pageable: Pageable): Page<Enquiry>
}

