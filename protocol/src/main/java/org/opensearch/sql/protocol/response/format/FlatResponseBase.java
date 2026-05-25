/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.protocol.response.format;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;
import org.opensearch.sql.protocol.response.QueryResult;

@Getter
public class FlatResponseBase {

    protected static final String INTERLINE_SEPARATOR = System.lineSeparator();

    private final QueryResult response;

    protected final String separator;

    private final List<String> headers;

    private final List<List<String>> data;

    FlatResponseBase(QueryResult response, String separator) {
        this.response = response;
        this.separator = separator;
        this.headers = getOriginalHeaders(response);
        this.data = getOriginalData(response);
    }

    public String format() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getHeaderLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<String> getOriginalHeaders(QueryResult response) {
        ImmutableList.Builder<String> headers = ImmutableList.builder();
        response.columnNameTypes().forEach((column, type) -> headers.add(column));
        List<String> result = headers.build();
        return formatHeaders(result);
    }

    protected List<String> getDataLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<List<String>> getOriginalData(QueryResult response) {
        ImmutableList.Builder<List<String>> dataLines = new ImmutableList.Builder<>();
        response.iterator().forEachRemaining(row -> {
            ImmutableList.Builder<String> line = new ImmutableList.Builder<>();
            // replace null values with empty string
            Arrays.asList(row).forEach(val -> line.add(val == null ? "" : val.toString()));
            dataLines.add(line.build());
        });
        List<List<String>> result = dataLines.build();
        return formatData(result);
    }

    protected List<String> formatHeaders(List<String> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<List<String>> formatData(List<List<String>> lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String quoteIfRequired(String separator, String cell) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
