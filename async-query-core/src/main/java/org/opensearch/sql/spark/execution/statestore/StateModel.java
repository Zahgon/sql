/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.execution.statestore;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;
import lombok.Builder.Default;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
public abstract class StateModel {

    @Getter
    @EqualsAndHashCode.Exclude
    @Default
    private final ImmutableMap<String, Object> metadata = ImmutableMap.of();

    public abstract String getId();

    public <T> Optional<T> getMetadataItem(String name, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
