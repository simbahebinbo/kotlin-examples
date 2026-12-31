package com.example

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
class Customer(
		val firstName: String,
		val lastName: String,
		@Id @GeneratedValue(strategy = GenerationType.AUTO)
		val id: Long = 0) {

	override fun toString(): String {
		return "Customer(id=$id, firstName='$firstName', lastName='$lastName')"
	}
}
