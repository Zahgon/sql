/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.api.spec;

import java.util.List;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.calcite.sql.parser.SqlParser;
import org.apache.calcite.sql.validate.SqlValidator;
import org.opensearch.sql.api.spec.datetime.DatetimeExtension;

/**
 * PPL language specification.
 *
 * <p>Note: PPL currently has its own parsing and analyzing pipeline, so only configuration and
 * extensions applied after RelNode construction are in use. The parser and validator configs
 * returned here are inert for the PPL path.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UnifiedPplSpec implements LanguageSpec {

    public static UnifiedPplSpec create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SqlParser.Config parserConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SqlValidator.Config validatorConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<LanguageExtension> extensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
