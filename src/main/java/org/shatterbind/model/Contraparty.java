package org.shatterbind.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.List;

@JsonPropertyOrder({ "company", "region", "inn", "phone", "contactPerson", "email" })
public class Contraparty {

    @JsonProperty("КОНТРАГЕНТ")
    private String company;

    @JsonProperty("РЕГИОН")
    private String region;

    @JsonProperty("ИНН")
    private String inn;

    @JsonProperty("КОНТАКТНЫЙ НОМЕР")
    private String phone;

    @JsonProperty("Контактное лицо")
    private String contactPerson;

    @JsonProperty("ЭЛ. ПОЧТА")
    private String email;

    public String getCompany() {
        return company;
    }

    public Contraparty setCompany(String company) {
        this.company = company;
        return this;
    }

    public String getRegion() {
        return region;
    }

    public Contraparty setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getInn() {
        return inn;
    }

    public Contraparty setInn(String inn) {
        this.inn = inn;
        return this;
    }

    public String getPhone() {
        return phone;
    }

    public Contraparty setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public Contraparty setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
        return this;
    }

    public List<String> getEmails() {
        return List.of(email.trim().split("[\\s\\r\\n]+"));
    }

    public Contraparty setEmail(String email) {
        this.email = email;
        return this;
    }
}