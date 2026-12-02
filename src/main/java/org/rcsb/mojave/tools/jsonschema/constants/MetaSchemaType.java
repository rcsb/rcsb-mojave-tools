package org.rcsb.mojave.tools.jsonschema.constants;

/**
 * Defines a range of possible values of instance data model types.
 *
 * Created on 2/26/19.
 *
 * @author Yana Valasatava
 * @since 1.0.0
 */
public class MetaSchemaType {

    private MetaSchemaType() {}

    public static final String ANY = "any";
    public static final String ARRAY = "array";
    public static final String BOOLEAN = "boolean";
    public static final String INTEGER = "integer";
    public static final String NULL = "null";
    public static final String NUMBER = "number";
    public static final String OBJECT = "object";
    public static final String STRING = "string";
    public static final String DATE = "date";
    public static final String DATE_TIME = "date-time";
    public static final String TIME = "time";
    public static final String BINARY = "binary";
    public static final String BIN_DATA = "binData";
}
