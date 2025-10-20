package graphql;

import com.coxautodev.graphql.tools.GraphQLQueryResolver;
import com.coxautodev.graphql.tools.GraphQLRootResolver;
import entities.Module;
import entities.UniteEnseignement;
import repository.ModuleBusiness;
import repository.UniteEnseignementBusiness;

import java.util.List;

public class Queries implements GraphQLRootResolver {
    public static ModuleBusiness mb= new ModuleBusiness();
    public static UniteEnseignementBusiness ue= new UniteEnseignementBusiness();

    Queries(ModuleBusiness mb, UniteEnseignementBusiness ue){
        this.mb=mb;
        this.ue=ue;
    }

    public List<Module> getAllModules(){
        return mb.getAllModules();
    }
    public List<UniteEnseignement> getAllUniteEnseignements(){
        return ue.getListeUE();
    }
}
