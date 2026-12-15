package ma.emsi.dodo.rest;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.emsi.dodo.llm.LlmClient;

/**
 * Classe de ressource du guide touristique.
 */
@Path("/guide")
public class GuideTouristiqueResource {

    @Inject
    private LlmClient llmClient;

    /**
     * Retourne, sous forme de document JSON, les principaux endroits à visiter
     * et le prix moyen d'un repas dans une ville ou un pays.
     *
     * @param villeOuPays le nom de la ville ou du pays
     * @return une réponse HTTP contenant le document JSON produit par le LLM
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response endroitsDeVisite(@PathParam("ville_ou_pays") String villeOuPays) {
        String reponseJson = llmClient.infosTouristiques(villeOuPays);
        return Response.ok(reponseJson).build();
    }
}