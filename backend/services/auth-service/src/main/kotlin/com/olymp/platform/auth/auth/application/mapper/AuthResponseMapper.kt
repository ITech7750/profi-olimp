package com.olymp.platform.auth.auth.application.mapper

import com.olymp.platform.auth.auth.domain.model.AuthTokenPair
import com.olymp.platform.auth.auth.domain.model.UserAccount
import com.olymp.platform.contracts.auth.model.AuthTokenResponse
import com.olymp.platform.contracts.auth.model.CurrentUserResponse
import com.olymp.platform.starter.mapping.config.PlatformMapperConfig
import org.mapstruct.Mapper
import org.mapstruct.Mapping

@Mapper(config = PlatformMapperConfig::class)
abstract class AuthResponseMapper {

    @Mapping(target = "tokenType", constant = "Bearer")
    abstract fun toResponse(authTokenPair: AuthTokenPair): AuthTokenResponse

    fun toCurrentUserResponse(userAccount: UserAccount): CurrentUserResponse = CurrentUserResponse(
        userId = userAccount.userId,
        username = userAccount.username,
        fullName = userAccount.fullName,
        email = userAccount.email,
        roles = userAccount.roles.sorted(),
    )
}
