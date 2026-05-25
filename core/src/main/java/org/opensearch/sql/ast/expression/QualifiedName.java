/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.expression;

import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toList;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.opensearch.sql.ast.AbstractNodeVisitor;

@Getter
@EqualsAndHashCode(callSuper = false)
public class QualifiedName extends UnresolvedExpression {

    public static final String DELIMITER = ".";

    private final List<String> parts;

    public QualifiedName(String name) {
        this.parts = Collections.singletonList(name);
    }

    /**
     * QualifiedName Constructor.
     */
    public QualifiedName(Iterable<String> parts) {
        List<String> partsList = StreamSupport.stream(parts.spliterator(), false).collect(toList());
        if (partsList.isEmpty()) {
            throw new IllegalArgumentException("parts is empty");
        }
        this.parts = partsList;
    }

    /**
     * Construct {@link QualifiedName} from list of string.
     */
    public static QualifiedName of(String first, String... rest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static QualifiedName of(Iterable<String> parts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get Prefix of {@link QualifiedName}.
     */
    public Optional<QualifiedName> getPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSuffix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get first part of the qualified name.
     *
     * @return first part
     */
    public Optional<String> first() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <pre>
     * Get rest parts of the qualified name. Assume that there must be remaining parts so caller is
     * responsible for the check (first() or size() must be called first).
     * For example:
     * {@code
     * QualifiedName name = ...
     * Optional<String> first = name.first();
     * if (first.isPresent()) {
     *    name.rest() ...
     * }
     * }
     * @return rest part(s)
     * </pre>
     */
    public QualifiedName rest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<UnresolvedExpression> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R, C> R accept(AbstractNodeVisitor<R, C> nodeVisitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
