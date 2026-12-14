package com.pluralsight.models;

public class Supplier {

    private int supplierId;
    private String companyName;
    private String contactName;
    private String country;

    public Supplier(int supplierId, String companyName,
                    String contactName, String country) {

        this.supplierId = supplierId;
        this.companyName = companyName;
        this.contactName = contactName;
        this.country = country;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
    @Override
    public String toString() {
        return "Supplier ID: " + supplierId +
                "\nCompany Name: " + companyName +
                "\nContact Name: " + contactName +
                "\nCountry: " + country;
    }
}