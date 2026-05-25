/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.parser.ChildrenType;
import org.opensearch.sql.legacy.parser.NestedType;
import org.opensearch.sql.legacy.utils.StringUtils;

/**
 * @author ansj
 */
public class Condition extends Where {

    public enum OPERATOR {

        EQ,
        GT,
        LT,
        GTE,
        LTE,
        N,
        LIKE,
        NLIKE,
        REGEXP,
        IS,
        ISN,
        IN,
        NIN,
        BETWEEN,
        NBETWEEN,
        GEO_INTERSECTS,
        GEO_BOUNDING_BOX,
        GEO_DISTANCE,
        GEO_POLYGON,
        IN_TERMS,
        TERM,
        IDS_QUERY,
        NESTED_COMPLEX,
        NOT_EXISTS_NESTED_COMPLEX,
        CHILDREN_COMPLEX,
        SCRIPT,
        NIN_TERMS,
        NTERM,
        NREGEXP;

        public static final Map<String, OPERATOR> methodNameToOpear;

        public static final Map<String, OPERATOR> operStringToOpear;

        public static final Map<String, OPERATOR> simpleOperStringToOpear;

        private static final BiMap<OPERATOR, OPERATOR> negatives;

        private static final BiMap<OPERATOR, OPERATOR> simpleReverses;

        static {
            methodNameToOpear = new HashMap<>();
            methodNameToOpear.put("term", TERM);
            methodNameToOpear.put("matchterm", TERM);
            methodNameToOpear.put("match_term", TERM);
            methodNameToOpear.put("terms", IN_TERMS);
            methodNameToOpear.put("in_terms", IN_TERMS);
            methodNameToOpear.put("ids", IDS_QUERY);
            methodNameToOpear.put("ids_query", IDS_QUERY);
            methodNameToOpear.put("regexp", REGEXP);
            methodNameToOpear.put("regexp_query", REGEXP);
        }

        static {
            operStringToOpear = new HashMap<>();
            operStringToOpear.put("=", EQ);
            operStringToOpear.put(">", GT);
            operStringToOpear.put("<", LT);
            operStringToOpear.put(">=", GTE);
            operStringToOpear.put("<=", LTE);
            operStringToOpear.put("<>", N);
            operStringToOpear.put("LIKE", LIKE);
            operStringToOpear.put("NOT", N);
            operStringToOpear.put("NOT LIKE", NLIKE);
            operStringToOpear.put("IS", IS);
            operStringToOpear.put("IS NOT", ISN);
            operStringToOpear.put("IN", IN);
            operStringToOpear.put("NOT IN", NIN);
            operStringToOpear.put("BETWEEN", BETWEEN);
            operStringToOpear.put("NOT BETWEEN", NBETWEEN);
            operStringToOpear.put("GEO_INTERSECTS", GEO_INTERSECTS);
            operStringToOpear.put("GEO_BOUNDING_BOX", GEO_BOUNDING_BOX);
            operStringToOpear.put("GEO_DISTANCE", GEO_DISTANCE);
            operStringToOpear.put("GEO_POLYGON", GEO_POLYGON);
            operStringToOpear.put("NESTED", NESTED_COMPLEX);
            operStringToOpear.put("CHILDREN", CHILDREN_COMPLEX);
            operStringToOpear.put("SCRIPT", SCRIPT);
        }

        static {
            simpleOperStringToOpear = new HashMap<>();
            simpleOperStringToOpear.put("=", EQ);
            simpleOperStringToOpear.put(">", GT);
            simpleOperStringToOpear.put("<", LT);
            simpleOperStringToOpear.put(">=", GTE);
            simpleOperStringToOpear.put("<=", LTE);
            simpleOperStringToOpear.put("<>", N);
        }

        static {
            negatives = HashBiMap.create(7);
            negatives.put(EQ, N);
            negatives.put(IN_TERMS, NIN_TERMS);
            negatives.put(TERM, NTERM);
            negatives.put(GT, LTE);
            negatives.put(LT, GTE);
            negatives.put(LIKE, NLIKE);
            negatives.put(IS, ISN);
            negatives.put(IN, NIN);
            negatives.put(BETWEEN, NBETWEEN);
            negatives.put(NESTED_COMPLEX, NOT_EXISTS_NESTED_COMPLEX);
            negatives.put(REGEXP, NREGEXP);
        }

        static {
            simpleReverses = HashBiMap.create(4);
            simpleReverses.put(EQ, EQ);
            simpleReverses.put(GT, LT);
            simpleReverses.put(GTE, LTE);
            simpleReverses.put(N, N);
        }

        public OPERATOR negative() throws SqlParseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public OPERATOR simpleReverse() throws SqlParseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Boolean isSimpleOperator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private String name;

    private final SQLExpr nameExpr;

    private Object value;

    public SQLExpr getNameExpr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLExpr getValueExpr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final SQLExpr valueExpr;

    private OPERATOR OPERATOR;

    private Object relationshipType;

    private boolean isNested;

    private String nestedPath;

    private boolean isChildren;

    private String childType;

    public Condition(CONN conn, String field, SQLExpr nameExpr, String condition, Object obj, SQLExpr valueExpr) throws SqlParseException {
        this(conn, field, nameExpr, condition, obj, valueExpr, null);
    }

    public Condition(CONN conn, String field, SQLExpr nameExpr, OPERATOR condition, Object obj, SQLExpr valueExpr) throws SqlParseException {
        this(conn, field, nameExpr, condition, obj, valueExpr, null);
    }

    public Condition(CONN conn, String name, SQLExpr nameExpr, String oper, Object value, SQLExpr valueExpr, Object relationshipType) throws SqlParseException {
        super(conn);
        this.OPERATOR = null;
        this.name = name;
        this.value = value;
        this.nameExpr = nameExpr;
        this.valueExpr = valueExpr;
        this.relationshipType = relationshipType;
        if (this.relationshipType != null) {
            if (this.relationshipType instanceof NestedType) {
                NestedType nestedType = (NestedType) relationshipType;
                this.isNested = true;
                this.nestedPath = nestedType.path;
                this.isChildren = false;
                this.childType = "";
            } else if (relationshipType instanceof ChildrenType) {
                ChildrenType childrenType = (ChildrenType) relationshipType;
                this.isNested = false;
                this.nestedPath = "";
                this.isChildren = true;
                this.childType = childrenType.childType;
            }
        } else {
            this.isNested = false;
            this.nestedPath = "";
            this.isChildren = false;
            this.childType = "";
        }
        if (OPERATOR.operStringToOpear.containsKey(oper)) {
            this.OPERATOR = OPERATOR.operStringToOpear.get(oper);
        } else {
            throw new SqlParseException("Unsupported operation: " + oper);
        }
    }

    public Condition(CONN conn, String name, SQLExpr nameExpr, OPERATOR oper, Object value, SQLExpr valueExpr, Object relationshipType) throws SqlParseException {
        super(conn);
        this.OPERATOR = null;
        this.nameExpr = nameExpr;
        this.valueExpr = valueExpr;
        this.name = name;
        this.value = value;
        this.OPERATOR = oper;
        this.relationshipType = relationshipType;
        if (this.relationshipType != null) {
            if (this.relationshipType instanceof NestedType) {
                NestedType nestedType = (NestedType) relationshipType;
                this.isNested = true;
                this.nestedPath = nestedType.path;
                this.isChildren = false;
                this.childType = "";
            } else if (relationshipType instanceof ChildrenType) {
                ChildrenType childrenType = (ChildrenType) relationshipType;
                this.isNested = false;
                this.nestedPath = "";
                this.isChildren = true;
                this.childType = childrenType.childType;
            }
        } else {
            this.isNested = false;
            this.nestedPath = "";
            this.isChildren = false;
            this.childType = "";
        }
    }

    public String getOpertatorSymbol() throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OPERATOR getOPERATOR() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOPERATOR(OPERATOR OPERATOR) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getRelationshipType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRelationshipType(Object relationshipType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNested(boolean isNested) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNestedPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNestedPath(String nestedPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChildren(boolean isChildren) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getChildType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChildType(String childType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return true if the opear is {@link OPERATOR#NESTED_COMPLEX}<br>
     * For example, the opear is {@link OPERATOR#NESTED_COMPLEX} when condition is nested('projects',
     * projects.started_year > 2000 OR projects.name LIKE '%security%')
     */
    public boolean isNestedComplex() {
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
