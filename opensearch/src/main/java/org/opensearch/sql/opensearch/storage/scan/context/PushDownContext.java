/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.scan.context;

import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import lombok.Getter;
import lombok.Setter;
import org.apache.calcite.rel.core.Aggregate;
import org.apache.calcite.rel.core.Project;
import org.jetbrains.annotations.NotNull;
import org.opensearch.sql.calcite.utils.PlanUtils;
import org.opensearch.sql.opensearch.request.OpenSearchRequestBuilder;
import org.opensearch.sql.opensearch.request.OpenSearchRequestBuilder.PushDownUnSupportedException;
import org.opensearch.sql.opensearch.storage.OpenSearchIndex;

/**
 * Push down context is used to store all the push down operations that are applied to the query
 */
@Getter
public class PushDownContext extends AbstractCollection<PushDownOperation> {

    private final OpenSearchIndex osIndex;

    private ArrayDeque<PushDownOperation> queue = new ArrayDeque<>();

    private ArrayDeque<PushDownOperation> operationsForRequestBuilder;

    private boolean isAggregatePushed = false;

    @Setter
    private AggSpec aggSpec;

    // Records the start pos of the query, which is updated by new added limit operations.
    private int startFrom = 0;

    private boolean isLimitPushed = false;

    private boolean isProjectPushed = false;

    private boolean isMeasureOrderPushed = false;

    private boolean isSortPushed = false;

    private boolean isSortExprPushed = false;

    private boolean isTopKPushed = false;

    private boolean isRareTopPushed = false;

    private boolean isScriptPushed = false;

    public PushDownContext(OpenSearchIndex osIndex) {
        this.osIndex = osIndex;
    }

    @Override
    public PushDownContext clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new {@link PushDownContext} without the collation action.
     *
     * @return A new push-down context without the collation action.
     */
    public PushDownContext cloneWithoutSort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Aggregation will eliminate all collations, thus we need to remove sort. Will also remove
     * project as sources is useless for aggregation, and remove filter if it's derived from the
     * aggregate.
     */
    public PushDownContext cloneForAggregate(Aggregate aggregate, @Nullable Project project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public Iterator<PushDownOperation> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addOperationForRequestBuilder(PushDownOperation operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean add(PushDownOperation operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(PushDownType type, Object digest, AbstractAction<?> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsDigest(Object digest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO check on adding
    public boolean containsDigestOnTop(Object digest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the digest of the first operation of a specific type.
     *
     * @param type The PushDownType to get the digest for
     * @return The digest object, or null if no operation of the specified type exists
     */
    public Object getDigestByType(PushDownType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OpenSearchRequestBuilder createRequestBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
