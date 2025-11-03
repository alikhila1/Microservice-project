package org.example;
import com.mongodb.client.MongoCollection;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.core.Response;
import org.bson.Document;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.ArrayList;
import java.util.List;

@Path("/pcs")
public class PcPortableService {

    private final MongoCollection<Document> collection = MongoDBUtil.getCollection("pc_portable");

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addPC(Document pc) {
        collection.insertOne(pc);
        return Response.status(Response.Status.CREATED).entity(pc).build();
    }

    @GET
    @Path("/getall")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllPCs() {
        List<Document> pcs = new ArrayList<>();
        collection.find().iterator().forEachRemaining(pcs::add);
        return Response.ok(pcs).build();
    }

    @GET
    @Path("/status")
    @Produces(MediaType.TEXT_PLAIN)
    public String getStatus() {
        return "PcService is running!";


    }













/*
    public static Map<Integer, Compte> cpts = new HashMap<>();

    @PUT
    @Path("/Comptes/{code}")
    @Produces(MediaType.APPLICATION_JSON)
    public Compte update(Compte cp, @PathParam("code") int code) {
        cpts.put(code, cp);
        System.out.println(cpts);
        return cp;
    }

    @POST
    @Path("/Comptes")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Compte save(Compte cp) {
        cpts.put(cp.getID(), cp);
        System.out.println(cpts);
        return cp;
    }

    @DELETE
    @Path("/Comptes/{code}")
    @Produces(MediaType.APPLICATION_JSON)
    public boolean delete(@PathParam("code")int code) {
        cpts.remove(code);
        return true;
    }
    @GET
    @Path("/Convert/{montant}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public DoubleWrapper convert(@PathParam("montant") double montant) {
        double convertedAmount = montant * 0.3;
        return new DoubleWrapper(convertedAmount);
    }

    @GET
    @Path("/Comptes")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Compte> consulterComptes() {
        List<Compte> comptes = new ArrayList<>(Arrays.asList(
                new Compte(1, Math.random() * 1000, new Date()),
                new Compte(2, Math.random() * 1000, new Date()),
                new Compte(3, Math.random() * 1000, new Date())
        ));
        //return comptes;
        //List<Compte> comptes = new ArrayList<>(cpts.values());
        System.out.println(comptes);
        return comptes;
        //return new ArrayList<>(cpts.values());
    }

    @GET
    @Path("/Comptes/{id}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Compte recupererCompte(@PathParam("id") int id) {
        Compte compte = new Compte(id, Math.random() * 1000, new Date());
        return compte;
    }

 */


}


