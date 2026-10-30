package chnu.edu.JaversAudit.config;


/*
  @author  Orynchuk Yelyzaveta
  @project   JaversAudit
  @class  JaversConfiguration
  @version  1.0.0 
  @since 30/10/2026 - 12.00
*/

import org.javers.spring.auditable.AuthorProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JaversConfiguration {

    // author of every JaVers commit
    // (for simplicity a constant, in a real app the user must be taken from the token)
    @Bean
    public AuthorProvider authorProvider() {
        return () -> "Admin";
    }
}
