package com.olymp.platform.starter.crudjpa.service

import com.olymp.platform.starter.crudjpa.repository.deleteRequired
import com.olymp.platform.starter.crudjpa.repository.getRequired
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.transaction.annotation.Transactional

abstract class CrudServiceSupport<E : Any, ID : Any, CREATE, UPDATE>(
    private val repository: JpaRepository<E, ID>,
) {
    protected abstract val entityName: String

    protected abstract fun newEntity(request: CREATE): E

    protected abstract fun applyUpdate(
        current: E,
        request: UPDATE,
    ): E

    @Transactional
    open fun create(request: CREATE): E = repository.save(newEntity(request))

    @Transactional(readOnly = true)
    open fun get(id: ID): E = repository.getRequired(id, entityName)

    @Transactional(readOnly = true)
    open fun list(pageable: Pageable): Page<E> = repository.findAll(pageable)

    @Transactional
    open fun update(
        id: ID,
        request: UPDATE,
    ): E {
        val current = repository.getRequired(id, entityName)
        return repository.save(applyUpdate(current, request))
    }

    @Transactional
    open fun delete(id: ID) {
        repository.deleteRequired(id, entityName)
    }
}
