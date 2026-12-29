package io.github.gcaixeta;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Claim extends PanacheEntity {
  public String reporterName;
  public String reporterEmail;
  public RelationToInsured relationToInsured;
  public PolicySearchType policySearchType;
  public String policySearchValue;
  public String lossDate;
  public String lossTime;
  public String lossLocation;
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
