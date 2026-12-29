package io.github.gcaixeta;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;

@Path("/api/claim")
public class ClaimResources {

  @Inject
  private ClaimService claims;

  @POST
  @Consumes("application/json")
  @Produces("application/json")
  public Response openNewClaim(@Valid OpenClaimRequest req) {
    // criar claim
    Claim claim = claims.createNew(req);

    if (claim == null) {
      return Response
          .status(Response.Status.BAD_REQUEST)
          .build();
    }

    return Response.ok(claim).build();

  }

  @GET
  @Produces("application/json")
  public List<Claim> listClaims() {
    return claims.findAll();
  }

}
