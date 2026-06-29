package org.jurassic.server.repository

import org.jurassic.server.entity.QuickBooksMerchantTokens
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface QuickBooksMerchantRepository : JpaRepository<QuickBooksMerchantTokens, Long> {
    fun findByRealmId(realmId: String): QuickBooksMerchantTokens?
    fun deleteByRealmId(realmId: String)
}
