package io.github.gcaixeta;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

/**
 * ClaimService
 */
@ApplicationScoped
public class ClaimService {

  @Transactional
  public Claim createNew(OpenClaimRequest request) {
    Claim newClaim = new Claim(request);
    newClaim.persist();
    return newClaim;
  }

  public List<Claim> findAll() {
    return Claim.findAll().list();
  }

}
