package chnu.edu.JaversAudit.model;


/*
  @author  Orynchuk Yelyzaveta
  @project   JaversAudit
  @class  AuditMetadata
  @version  1.0.0 
  @since 30/10/2026 - 12.00
*/

import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

// Spring Data auditing: keeps only WHO and WHEN created / last modified the document.
// The full history of changes is kept by JaVers.
@Data
public abstract class AuditMetadata {
    @CreatedDate
    private LocalDateTime createdDate;
    @CreatedBy
    private String createdBy;
    @LastModifiedDate
    private LocalDateTime lastModifiedDate;
    @LastModifiedBy
    private String lastModifiedBy;
}
