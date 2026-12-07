package com.jamal.audit;

import jakarta.persistence.*;
import org.hibernate.Session;
import java.sql.PreparedStatement;
import java.time.Instant;
import java.util.UUID;

/**
 * Writes the audit row through the same Hibernate JDBC connection and transaction.
 * JDBC is used here to avoid recursively triggering entity callbacks while persisting AuditLog.
 */
public class AuditListener {
    @PrePersist
    public void beforeInsert(Object entity) { write(entity, "INSERT"); }

    @PreUpdate
    public void beforeUpdate(Object entity) { write(entity, "UPDATE"); }

    @PreRemove
    public void beforeDelete(Object entity) { write(entity, "DELETE"); }

    private void write(Object entity, String action) {
        if (entity instanceof AuditLog) return;
        String entityName = entity.getClass().getSimpleName();
        String entityId = extractId(entity);
        String username = CurrentUser.get();
        Instant now = Instant.now();

        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        session.doWork(connection -> {
            String sql = "INSERT INTO audit_logs (id, entity_name, entity_id, action, timestamp, username) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, UUID.randomUUID().toString());
                ps.setString(2, entityName);
                ps.setString(3, entityId);
                ps.setString(4, action);
                ps.setObject(5, now);
                ps.setString(6, username);
                ps.executeUpdate();
            }
        });
    }

    private String extractId(Object entity) {
        try {
            Object id = entity.getClass().getMethod("getId").invoke(entity);
            return String.valueOf(id);
        } catch (ReflectiveOperationException ex) {
            throw new IllegalStateException("Audited entities must expose a public getId() method", ex);
        }
    }
}
