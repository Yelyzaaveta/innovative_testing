package chnu.edu.JaversAudit.controller;


/*
  @author  Orynchuk Yelyzaveta
  @project   JaversAudit
  @class  AuditController
  @version  1.0.0 
  @since 30/10/2026 - 12.00
*/

import chnu.edu.JaversAudit.model.Item;
import lombok.AllArgsConstructor;
import org.javers.core.Javers;
import org.javers.repository.jql.QueryBuilder;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping(value = "api/v1/audit/items", produces = MediaType.APPLICATION_JSON_VALUE)
public class AuditController {

    private final Javers javers;

    @GetMapping("/changes")
    public String getAllChanges() {
        return javers.getJsonConverter().toJson(
                javers.findChanges(QueryBuilder.byClass(Item.class).withNewObjectChanges().build()));
    }

    @GetMapping("/snapshots")
    public String getAllSnapshots() {
        return javers.getJsonConverter().toJson(
                javers.findSnapshots(QueryBuilder.byClass(Item.class).build()));
    }

    @GetMapping("/shadows")
    public String getAllShadows() {
        return javers.getJsonConverter().toJson(
                javers.findShadows(QueryBuilder.byClass(Item.class).build()));
    }

    @GetMapping("/{id}/snapshots")
    public String getItemSnapshots(@PathVariable String id) {
        return javers.getJsonConverter().toJson(
                javers.findSnapshots(QueryBuilder.byInstanceId(id, Item.class).build()));
    }

    @GetMapping("/{id}/shadows")
    public String getItemShadows(@PathVariable String id) {
        return javers.getJsonConverter().toJson(
                javers.findShadows(QueryBuilder.byInstanceId(id, Item.class).build()));
    }

    @GetMapping("/{id}/changes")
    public String getItemChanges(@PathVariable String id) {
        return javers.getJsonConverter().toJson(
                javers.findChanges(QueryBuilder.byInstanceId(id, Item.class).withNewObjectChanges().build()));
    }
}
