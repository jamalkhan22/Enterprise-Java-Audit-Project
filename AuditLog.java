package com.jamal.audit;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "audit_logs")
public class AuditLog {
    @Id @Column(length = 36)
    private String id;
    @Column(name="entity_name", nullable=false, length=150)
    private String entityName;
    @Column(name="entity_id", nullable=false, length=100)
    private String entityId;
    @Column(nullable=false, length=20)
    private String action;
    @Column(nullable=false)
    private Instant timestamp;
    @Column(name="username", nullable=false, length=100)
    private String username;

    protected AuditLog() {}
    public AuditLog(String id, String entityName, String entityId, String action, Instant timestamp, String username) {
        this.id=id; this.entityName=entityName; this.entityId=entityId;
        this.action=action; this.timestamp=timestamp; this.username=username;
    }
    public String getId(){return id;}
    public String getEntityName(){return entityName;}
    public String getEntityId(){return entityId;}
    public String getAction(){return action;}
    public Instant getTimestamp(){return timestamp;}
    public String getUsername(){return username;}
}
