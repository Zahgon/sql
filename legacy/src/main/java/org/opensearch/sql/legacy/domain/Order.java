/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain;

/**
 * @author ansj
 */
public class Order {

    private String nestedPath;

    private String name;

    private String type;

    private final Field sortField;

    public boolean isScript() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Order(String nestedPath, String name, String type, Field sortField) {
        this.nestedPath = nestedPath;
        this.name = name;
        this.type = type;
        this.sortField = sortField;
    }

    public String getNestedPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNestedPath(String nestedPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Field getSortField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
