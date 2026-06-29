package org.jurassic.server.service

import org.jurassic.server.dto.*
import org.jurassic.server.entity.Enquiry
import org.jurassic.server.entity.EnquiryStatus
import org.jurassic.server.repository.EnquiryRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class EnquiryService(
    private val enquiryRepository: EnquiryRepository
) {
    
    @Transactional
    fun createEnquiry(request: CreateEnquiryRequest): EnquiryResponse {
        val enquiry = Enquiry(
            firstName = request.firstName,
            lastName = request.lastName,
            email = request.email,
            phone = request.phone,
            country = request.country,
            message = request.message,
            status = EnquiryStatus.NEW,
            createdAt = LocalDateTime.now()
        )
        
        val savedEnquiry = enquiryRepository.save(enquiry)
        return mapToResponse(savedEnquiry)
    }
    
    @Transactional(readOnly = true)
    fun getAllEnquiries(page: Int = 0, size: Int = 20): Page<AdminEnquiryResponse> {
        val pageable: Pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"))
        val enquiries = enquiryRepository.findAllOrderByCreatedAtDesc(pageable)
        return enquiries.map { mapToAdminResponse(it) }
    }
    
    @Transactional(readOnly = true)
    fun getEnquiryById(id: Long): EnquiryResponse? {
        return enquiryRepository.findById(id).map { mapToResponse(it) }.orElse(null)
    }
    
    @Transactional(readOnly = true)
    fun getEnquiriesByStatus(status: String): List<AdminEnquiryResponse> {
        val enquiryStatus = try {
            EnquiryStatus.valueOf(status.uppercase())
        } catch (e: IllegalArgumentException) {
            throw IllegalArgumentException("Invalid status: $status")
        }
        
        val enquiries = enquiryRepository.findByStatusOrderByCreatedAtDesc(enquiryStatus)
        return enquiries.map { mapToAdminResponse(it) }
    }
    
    @Transactional
    fun updateEnquiryStatus(id: Long, request: UpdateEnquiryStatusRequest): AdminEnquiryResponse {
        val enquiry = enquiryRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Enquiry not found with id: $id") }
        
        val enquiryStatus = try {
            EnquiryStatus.valueOf(request.status.uppercase())
        } catch (e: IllegalArgumentException) {
            throw IllegalArgumentException("Invalid status: ${request.status}")
        }
        
        val updatedEnquiry = enquiry.copy(
            status = enquiryStatus,
            adminNotes = request.adminNotes,
            updatedAt = LocalDateTime.now(),
            respondedAt = if (enquiryStatus == EnquiryStatus.RESPONDED) LocalDateTime.now() else enquiry.respondedAt
        )
        
        val savedEnquiry = enquiryRepository.save(updatedEnquiry)
        return mapToAdminResponse(savedEnquiry)
    }
    
    @Transactional(readOnly = true)
    fun searchEnquiries(searchTerm: String, page: Int = 0, size: Int = 20): Page<AdminEnquiryResponse> {
        val pageable: Pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"))
        val enquiries = enquiryRepository.searchEnquiries(searchTerm, pageable)
        return enquiries.map { mapToAdminResponse(it) }
    }
    
    @Transactional(readOnly = true)
    fun getEnquiryStats(): EnquiryStats {
        return EnquiryStats(
            totalEnquiries = enquiryRepository.count(),
            newEnquiries = enquiryRepository.countByStatus(EnquiryStatus.NEW),
            inProgressEnquiries = enquiryRepository.countByStatus(EnquiryStatus.IN_PROGRESS),
            respondedEnquiries = enquiryRepository.countByStatus(EnquiryStatus.RESPONDED),
            closedEnquiries = enquiryRepository.countByStatus(EnquiryStatus.CLOSED),
            spamEnquiries = enquiryRepository.countByStatus(EnquiryStatus.SPAM)
        )
    }
    
    private fun mapToResponse(enquiry: Enquiry): EnquiryResponse {
        return EnquiryResponse(
            id = enquiry.id!!,
            firstName = enquiry.firstName,
            lastName = enquiry.lastName,
            email = enquiry.email,
            phone = enquiry.phone,
            country = enquiry.country,
            message = enquiry.message,
            status = enquiry.status.name,
            adminNotes = enquiry.adminNotes,
            createdAt = enquiry.createdAt,
            updatedAt = enquiry.updatedAt,
            respondedAt = enquiry.respondedAt
        )
    }
    
    private fun mapToAdminResponse(enquiry: Enquiry): AdminEnquiryResponse {
        return AdminEnquiryResponse(
            id = enquiry.id!!,
            firstName = enquiry.firstName,
            lastName = enquiry.lastName,
            email = enquiry.email,
            phone = enquiry.phone,
            country = enquiry.country,
            message = enquiry.message,
            status = enquiry.status.name,
            adminNotes = enquiry.adminNotes,
            createdAt = enquiry.createdAt,
            updatedAt = enquiry.updatedAt,
            respondedAt = enquiry.respondedAt,
            fullName = "${enquiry.firstName} ${enquiry.lastName}"
        )
    }
}

