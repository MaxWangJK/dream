package com.tradeflow.customer;
import com.tradeflow.common.BaseEntity;
import jakarta.persistence.*;
@Entity @Table(name="customers")
public class Customer extends BaseEntity {
 @Column(nullable=false) private String name; private String companyName; private String country; private String website; private String address; private String source;
 @Enumerated(EnumType.STRING) private CustomerLevel level = CustomerLevel.C;
 @Enumerated(EnumType.STRING) private CustomerStatus status = CustomerStatus.LEAD;
 private Long ownerId; @Column(length=2000) private String remark;
 public String getName(){return name;} public void setName(String name){this.name=name;} public String getCompanyName(){return companyName;} public void setCompanyName(String v){this.companyName=v;} public String getCountry(){return country;} public void setCountry(String v){this.country=v;} public String getWebsite(){return website;} public void setWebsite(String v){this.website=v;} public String getAddress(){return address;} public void setAddress(String v){this.address=v;} public String getSource(){return source;} public void setSource(String v){this.source=v;} public CustomerLevel getLevel(){return level;} public void setLevel(CustomerLevel v){this.level=v;} public CustomerStatus getStatus(){return status;} public void setStatus(CustomerStatus v){this.status=v;} public Long getOwnerId(){return ownerId;} public void setOwnerId(Long v){this.ownerId=v;} public String getRemark(){return remark;} public void setRemark(String v){this.remark=v;}
}
