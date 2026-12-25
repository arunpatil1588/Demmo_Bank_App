package com.example.bankapp.domain.usecase

import com.example.bankapp.domain.model.Account
import com.example.bankapp.domain.model.User
import com.example.bankapp.domain.repository.UserRepository
import com.example.bankapp.domain.util.Resource

data class CustomerSummary(
    val user: User,
    val accounts: List<Account>
)

class GetCustomerProfileUseCase(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(): Resource<CustomerSummary> {
        return when (val userResult = userRepository.fetchCustomerInfo()) {
            is Resource.Success -> {
                val accounts = userRepository.getMockBankingAccounts()
                Resource.Success(
                    CustomerSummary(
                        user = userResult.data,
                        accounts = accounts
                    )
                )
            }
            is Resource.Error -> Resource.Error(userResult.message, userResult.throwable)
            is Resource.Loading -> Resource.Loading
        }
    }
}
