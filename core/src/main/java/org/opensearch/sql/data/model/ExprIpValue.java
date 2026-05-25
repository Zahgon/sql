/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import inet.ipaddr.IPAddress;
import lombok.EqualsAndHashCode;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.utils.IPUtils;

/**
 * Expression IP Address Value.
 */
@EqualsAndHashCode(callSuper = false)
public class ExprIpValue extends AbstractExprValue {

    private final IPAddress value;

    public ExprIpValue(String addressString) {
        value = IPUtils.toAddress(addressString);
    }

    @Override
    public String value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprIpValue valueForCalcite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compare(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equal(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IPAddress ipValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
