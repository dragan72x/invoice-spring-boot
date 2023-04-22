package com.nonya.invoice.dto;

@ApiModel()
public class IssuerDto extends AbstractDto<long> {
    private long serialVersionUID;
    private Long id;
    private String companyname;
    private String vatnumber;
    private String name;
    private String companyaddress;
    private String companyaddress2;
    private String companycountry;
    @CheckEmail
    private String email;
    @CheckMobile
    private String phone;
    private String web;
    private String bankgiro;
    private String swish;
    private String clearingnummer;
    private String kontonummer;
    private String reference;
    private Boolean active;
    @CheckDate
    private Date created;

    public IssuerDto() {
    }

    public void setSerialVersionUID(long serialVersionUID) {
        this.serialVersionUID = serialVersionUID;
    }

    public long getSerialVersionUID() {
        return this.serialVersionUID;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return this.id;
    }

    public void setCompanyname(String companyname) {
        this.companyname = companyname;
    }

    public String getCompanyname() {
        return this.companyname;
    }

    public void setVatnumber(String vatnumber) {
        this.vatnumber = vatnumber;
    }

    public String getVatnumber() {
        return this.vatnumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setCompanyaddress(String companyaddress) {
        this.companyaddress = companyaddress;
    }

    public String getCompanyaddress() {
        return this.companyaddress;
    }

    public void setCompanyaddress2(String companyaddress2) {
        this.companyaddress2 = companyaddress2;
    }

    public String getCompanyaddress2() {
        return this.companyaddress2;
    }

    public void setCompanycountry(String companycountry) {
        this.companycountry = companycountry;
    }

    public String getCompanycountry() {
        return this.companycountry;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return this.email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public String getWeb() {
        return this.web;
    }

    public void setBankgiro(String bankgiro) {
        this.bankgiro = bankgiro;
    }

    public String getBankgiro() {
        return this.bankgiro;
    }

    public void setSwish(String swish) {
        this.swish = swish;
    }

    public String getSwish() {
        return this.swish;
    }

    public void setClearingnummer(String clearingnummer) {
        this.clearingnummer = clearingnummer;
    }

    public String getClearingnummer() {
        return this.clearingnummer;
    }

    public void setKontonummer(String kontonummer) {
        this.kontonummer = kontonummer;
    }

    public String getKontonummer() {
        return this.kontonummer;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getReference() {
        return this.reference;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Boolean getActive() {
        return this.active;
    }

    public void setCreated(java.sql.Date created) {
        this.created = created;
    }

    public java.sql.Date getCreated() {
        return this.created;
    }
}