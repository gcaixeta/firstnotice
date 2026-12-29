package io.github.gcaixeta;

import java.time.LocalDate;
import java.time.LocalTime;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class Claim extends PanacheEntity {
  public String reporterName;
  public String reporterEmail;
  @Enumerated(EnumType.STRING)
  public RelationToInsured relationToInsured;
  @Enumerated(EnumType.STRING)
  public PolicySearchType policySearchType;
  public String policySearchValue;
  public LocalDate lossDate;
  public LocalTime lossTime;
  public String lossLocation;
  @Column(length = 4000)
  public String description;

  public String insuredPlate;
  public String otherPlate;
  public String insuredCarDriver;
  public String otherCarDriver;
  public String witness;

  Claim() {
  }

  Claim(OpenClaimRequest claimReq) {
    this.reporterEmail = claimReq.reporterEmail();
    this.reporterName = claimReq.reporterName();
    this.relationToInsured = claimReq.relationToInsured();
    this.policySearchType = claimReq.policySearchType();
    this.policySearchValue = claimReq.policySearchValue();
    this.lossDate = claimReq.lossDate();
    this.lossTime = claimReq.lossTime();
    this.lossLocation = claimReq.lossLocation();
    this.description = claimReq.description();
    this.insuredPlate = claimReq.insuredPlate();
    this.otherPlate = claimReq.otherPlate();
    this.insuredCarDriver = claimReq.insuredCarDriver();
    this.otherCarDriver = claimReq.otherCarDriver();
    this.witness = claimReq.witness();
  }
}
