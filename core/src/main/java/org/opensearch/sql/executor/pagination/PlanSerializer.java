/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.executor.pagination;

import com.google.common.hash.HashCode;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.exception.NoCursorException;
import org.opensearch.sql.planner.SerializablePlan;
import org.opensearch.sql.planner.physical.PhysicalPlan;
import org.opensearch.sql.storage.StorageEngine;

/**
 * This class is entry point to paged requests. It is responsible to cursor serialization and
 * deserialization.
 */
@RequiredArgsConstructor
public class PlanSerializer {

    public static final String CURSOR_PREFIX = "n:";

    private final StorageEngine engine;

    /**
     * Converts a physical plan tree to a cursor.
     */
    public Cursor convertToCursor(PhysicalPlan plan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes and compresses the object.
     *
     * @param object The object.
     * @return Encoded binary data.
     */
    protected String serialize(Serializable object) throws NotSerializableException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Decompresses and deserializes the binary data.
     *
     * @param code Encoded binary data.
     * @return An object.
     */
    protected Serializable deserialize(String code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a cursor to a physical plan tree.
     */
    public PhysicalPlan convertToPlan(String cursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This function is used in testing only, to get access to {@link CursorDeserializationStream}.
     */
    public CursorDeserializationStream getCursorDeserializationStream(InputStream in) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public class CursorDeserializationStream extends ObjectInputStream {

        public CursorDeserializationStream(InputStream in) throws IOException {
            super(in);
        }

        @Override
        public Object resolveObject(Object obj) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
