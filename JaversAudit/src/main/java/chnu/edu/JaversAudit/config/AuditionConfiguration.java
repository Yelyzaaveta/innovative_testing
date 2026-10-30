package chnu.edu.JaversAudit.config;


/*
  @author  Orynchuk Yelyzaveta
  @project   JaversAudit
  @class  AuditionConfiguration
  @version  1.0.0 
  @since 30/10/2026 - 12.00
*/

import org.springframework.data.domain.AuditorAware;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.stereotype.Component;

import java.util.Optional;

// fills createdBy / lastModifiedBy of AuditMetadata
// (for simplicity a constant, in a real app the user must be taken from the token)
@Component
@EnableMongoAuditing
public class AuditionConfiguration implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("George");
    }
}
