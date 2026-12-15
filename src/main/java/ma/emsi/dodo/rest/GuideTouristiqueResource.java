package ma.emsi.dodo.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 * Classe de ressource du guide touristique.
 */
@Path("/guide")
public class GuideTouristiqueResource {

    /**
     * Retourne des informations touristiques sur une ville ou un pays.
     * Pour l'instant, retourne seulement un tableau JSON dont l'unique
     * élément est le nom du lieu passé en paramètre.
     *
     * @param villeOuPays le nom de la ville ou du pays
     * @return un tableau de String, converti en JSON par JAX-RS
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public String[] endroitsDeVisite(@PathParam("ville_ou_pays") String villeOuPays) {
        return new String[]{villeOuPays};
    }
}