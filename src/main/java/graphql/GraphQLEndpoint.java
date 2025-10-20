package graphql;

import com.coxautodev.graphql.tools.SchemaParser;
import entities.UniteEnseignement;
import graphql.schema.GraphQLSchema;
import graphql.servlet.SimpleGraphQLServlet;
import repository.ModuleBusiness;
import repository.UniteEnseignementBusiness;

import javax.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = "/graphql")
public class GraphQLEndpoint extends SimpleGraphQLServlet {

    public GraphQLEndpoint() {
        super(buildSchema());
    }

    private static GraphQLSchema buildSchema() {
        ModuleBusiness mb = new ModuleBusiness();
        UniteEnseignementBusiness ue = new UniteEnseignementBusiness();
        return SchemaParser.newParser()
                .file("schema.graphql")
                .resolvers(new Queries(mb,ue), new Mutations(mb,ue))
                .build()
                .makeExecutableSchema();

    }

}
