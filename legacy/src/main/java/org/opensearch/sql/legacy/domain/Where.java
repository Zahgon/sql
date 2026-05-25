/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain;

import java.util.LinkedList;

public class Where implements Cloneable {

    public enum CONN {

        AND, OR;

        public CONN negative() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Where newInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final LinkedList<Where> wheres = new LinkedList<>();

    protected CONN conn;

    public Where(String connStr) {
        this.conn = CONN.valueOf(connStr.toUpperCase());
    }

    public Where(CONN conn) {
        this.conn = conn;
    }

    public void addWhere(Where where) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CONN getConn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConn(CONN conn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinkedList<Where> getWheres() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
