package org.crudfeed.protocol.model;

public enum Role {
    USER,
    MODERATOR,
    ADMIN,
    OWNER;

    public boolean hasAtLeast(Role required) {
        return this.ordinal() >= required.ordinal();
    }
    public boolean hasHigherThan(Role required) {
        return this.ordinal() > required.ordinal();
    }
}