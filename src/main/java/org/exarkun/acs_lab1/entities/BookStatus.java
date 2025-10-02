package org.exarkun.acs_lab1.entities;

import lombok.Getter;

@Getter
public enum BookStatus {
    AVAILABLE("Available"), NOT_AVAILABLE("Not available");

    private final String name;

    BookStatus(String name) {
        this.name = name;
    }
}
