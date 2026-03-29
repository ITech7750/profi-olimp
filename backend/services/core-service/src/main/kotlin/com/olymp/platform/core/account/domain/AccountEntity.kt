package com.olymp.platform.core.account.domain

import com.olymp.platform.core.bank.domain.BankEntity
import com.olymp.platform.core.organization.domain.OrganizationEntity
import com.olymp.platform.starter.db.entity.BaseActorAuditEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "bank_account")
class AccountEntity(
    @Id
    @Column(name = "account_id", nullable = false)
    var accountId: UUID = UUID.randomUUID(),
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bank_id", nullable = false)
    var bank: BankEntity? = null,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    var organization: OrganizationEntity? = null,
    @Column(name = "account_number", nullable = false)
    var accountNumber: String = "",
    @Column(name = "owner_name", nullable = false)
    var ownerName: String = "",
    @Column(name = "status", nullable = false)
    var status: String = "ACTIVE",
) : BaseActorAuditEntity()
