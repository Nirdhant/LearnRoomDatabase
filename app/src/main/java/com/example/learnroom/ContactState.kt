package com.example.learnroom

data class ContactState(
    val contacts: List<Contact> = emptyList(),
    val firstName: String = "",
    val lastName: String = "",
    val phoneNumber: String = "",
    val isAddingContact: Boolean = false,
    val sortType: SortType = SortType.FIRST_NAME
)


enum class SortType {
    FIRST_NAME,
    LAST_NAME,
    PHONE_NUMBER
}