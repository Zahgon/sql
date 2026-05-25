/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.serde;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Base64;
import org.opensearch.sql.expression.Expression;

/**
 * Default serializer that (de-)serialize expressions by JDK serialization.
 */
public class DefaultExpressionSerializer implements ExpressionSerializer {

    @Override
    public String serialize(Expression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Expression deserialize(String code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
