/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.parser;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import com.alibaba.druid.sql.ast.expr.SQLMethodInvokeExpr;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.opensearch.script.ScriptType;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.utils.Util;

/**
 * Created by Eliran on 11/12/2015.
 */
public class ScriptFilter {

    private String script;

    private Map<String, Object> args;

    private ScriptType scriptType;

    public ScriptFilter() {
        args = null;
        scriptType = ScriptType.INLINE;
    }

    public ScriptFilter(String script, Map<String, Object> args, ScriptType scriptType) {
        this.script = script;
        this.args = args;
        this.scriptType = scriptType;
    }

    public boolean tryParseFromMethodExpr(SQLMethodInvokeExpr expr) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void parseAndUpdateScriptType(String scriptType) {
        String scriptTypeUpper = scriptType.toUpperCase();
        switch(scriptTypeUpper) {
            case "INLINE":
                this.scriptType = ScriptType.INLINE;
                break;
            case "INDEXED":
            case "STORED":
                this.scriptType = ScriptType.STORED;
                break;
        }
    }

    public boolean containsParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getScript() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScriptType getScriptType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setArgs(Map<String, Object> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
