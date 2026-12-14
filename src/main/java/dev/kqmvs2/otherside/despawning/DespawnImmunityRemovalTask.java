package dev.kqmvs2.otherside.despawning;

import org.bukkit.entity.Mob;

import java.time.Instant;

public class DespawnImmunityRemovalTask {
    private final Mob entity;
    private final Instant dueTimestamp;

    public DespawnImmunityRemovalTask(Mob entity, Instant dueTimestamp) {
        this.entity = entity;
        this.dueTimestamp = dueTimestamp;
    }

    public boolean isDue() {
        return Instant.now().isAfter(dueTimestamp);
    }

    public Mob getEntity() {
        return entity;
    }
}