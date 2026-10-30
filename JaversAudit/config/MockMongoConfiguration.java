package chnu.edu.JaversAudit.config;


/*
  @author  Orynchuk Yelyzaveta
  @project   JaversAudit
  @class  MockMongoConfiguration
  @version  1.0.0 
  @since 30/10/2026 - 12.00
*/

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import de.bwaldvogel.mongo.MongoServer;
import de.bwaldvogel.mongo.backend.memory.MemoryBackend;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.InetSocketAddress;

// Mock MongoDB: an in-memory Mongo server started inside the application,
// so no real MongoDB is needed. Items and the JaVers history live until the app stops.
@Configuration
public class MockMongoConfiguration {

    @Bean(destroyMethod = "shutdown")
    public MongoServer mongoServer() {
        MongoServer server = new MongoServer(new MemoryBackend());
        server.bind();
        return server;
    }

    @Bean(destroyMethod = "close")
    public MongoClient mongoClient(MongoServer mongoServer) {
        InetSocketAddress address = mongoServer.getLocalAddress();
        return MongoClients.create("mongodb://" + address.getHostString() + ":" + address.getPort());
    }
}
