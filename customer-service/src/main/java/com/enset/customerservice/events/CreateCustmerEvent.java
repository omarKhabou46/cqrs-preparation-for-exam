package com.enset.customerservice.events;

public record CreateCustmerEvent(String id, String name, String adresse, String email, String tel) {
}
