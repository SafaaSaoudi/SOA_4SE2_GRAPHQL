package graphql;

import com.coxautodev.graphql.tools.GraphQLMutationResolver;
import com.coxautodev.graphql.tools.GraphQLRootResolver;
import entities.UniteEnseignement;
import repository.ModuleBusiness;
import repository.UniteEnseignementBusiness;

public class Mutations implements GraphQLRootResolver {
    public static ModuleBusiness mb= new ModuleBusiness();
    public static UniteEnseignementBusiness ue= new UniteEnseignementBusiness();

    Mutations(ModuleBusiness mb, UniteEnseignementBusiness ue){
        this.mb=mb;
        this.ue=ue;
    }

    public Boolean addUniteEnseignement(int code, String domaine, String responsable, int credits, int semestre){

       UniteEnseignement unite = new UniteEnseignement( code,  domaine,  responsable,  credits,  semestre);

            return ue.addUniteEnseignement(unite);
    }
}
