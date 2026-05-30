package com.flurry.org.codehaus.jackson.map.deser.std;

import com.facebook.android.R;
import com.flurry.org.codehaus.jackson.JsonNode;
import com.flurry.org.codehaus.jackson.JsonParser;
import com.flurry.org.codehaus.jackson.JsonToken;
import com.flurry.org.codehaus.jackson.map.DeserializationConfig;
import com.flurry.org.codehaus.jackson.map.DeserializationContext;
import com.flurry.org.codehaus.jackson.map.JsonMappingException;
import com.flurry.org.codehaus.jackson.map.TypeDeserializer;
import com.flurry.org.codehaus.jackson.node.JsonNodeFactory;
import com.flurry.org.codehaus.jackson.node.ObjectNode;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class BaseNodeDeserializer<N extends JsonNode> extends StdDeserializer<N> {
    public BaseNodeDeserializer(Class<N> cls) {
        super((Class<?>) cls);
    }

    @Override // com.flurry.org.codehaus.jackson.map.deser.std.StdDeserializer, com.flurry.org.codehaus.jackson.map.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return typeDeserializer.deserializeTypedFromAny(jsonParser, deserializationContext);
    }

    protected void _reportProblem(JsonParser jsonParser, String str) {
        throw new JsonMappingException(str, jsonParser.getTokenLocation());
    }

    protected void _handleDuplicateField(String str, ObjectNode objectNode, JsonNode jsonNode, JsonNode jsonNode2) {
    }

    protected final ObjectNode deserializeObject(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) {
        JsonNode textNode;
        ObjectNode objectNode = jsonNodeFactory.objectNode();
        JsonToken currentToken = jsonParser.getCurrentToken();
        if (currentToken == JsonToken.START_OBJECT) {
            currentToken = jsonParser.nextToken();
        }
        while (currentToken == JsonToken.FIELD_NAME) {
            String currentName = jsonParser.getCurrentName();
            switch (jsonParser.nextToken()) {
                case START_OBJECT:
                    textNode = deserializeObject(jsonParser, deserializationContext, jsonNodeFactory);
                    break;
                case START_ARRAY:
                    textNode = deserializeArray(jsonParser, deserializationContext, jsonNodeFactory);
                    break;
                case VALUE_STRING:
                    textNode = jsonNodeFactory.textNode(jsonParser.getText());
                    break;
                default:
                    textNode = deserializeAny(jsonParser, deserializationContext, jsonNodeFactory);
                    break;
            }
            JsonNode put = objectNode.put(currentName, textNode);
            if (put != null) {
                _handleDuplicateField(currentName, objectNode, put, textNode);
            }
            currentToken = jsonParser.nextToken();
        }
        return objectNode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final com.flurry.org.codehaus.jackson.node.ArrayNode deserializeArray(com.flurry.org.codehaus.jackson.JsonParser r4, com.flurry.org.codehaus.jackson.map.DeserializationContext r5, com.flurry.org.codehaus.jackson.node.JsonNodeFactory r6) {
        /*
            r3 = this;
            com.flurry.org.codehaus.jackson.node.ArrayNode r0 = r6.arrayNode()
        L4:
            int[] r1 = com.flurry.org.codehaus.jackson.map.deser.std.BaseNodeDeserializer.AnonymousClass1.$SwitchMap$org$codehaus$jackson$JsonToken
            com.flurry.org.codehaus.jackson.JsonToken r2 = r4.nextToken()
            int r2 = r2.ordinal()
            r1 = r1[r2]
            switch(r1) {
                case 1: goto L1b;
                case 2: goto L23;
                case 3: goto L2b;
                case 4: goto L37;
                default: goto L13;
            }
        L13:
            com.flurry.org.codehaus.jackson.JsonNode r1 = r3.deserializeAny(r4, r5, r6)
            r0.add(r1)
            goto L4
        L1b:
            com.flurry.org.codehaus.jackson.node.ObjectNode r1 = r3.deserializeObject(r4, r5, r6)
            r0.add(r1)
            goto L4
        L23:
            com.flurry.org.codehaus.jackson.node.ArrayNode r1 = r3.deserializeArray(r4, r5, r6)
            r0.add(r1)
            goto L4
        L2b:
            java.lang.String r1 = r4.getText()
            com.flurry.org.codehaus.jackson.node.TextNode r1 = r6.textNode(r1)
            r0.add(r1)
            goto L4
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.org.codehaus.jackson.map.deser.std.BaseNodeDeserializer.deserializeArray(com.flurry.org.codehaus.jackson.JsonParser, com.flurry.org.codehaus.jackson.map.DeserializationContext, com.flurry.org.codehaus.jackson.node.JsonNodeFactory):com.flurry.org.codehaus.jackson.node.ArrayNode");
    }

    protected final JsonNode deserializeAny(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) {
        switch (AnonymousClass1.$SwitchMap$org$codehaus$jackson$JsonToken[jsonParser.getCurrentToken().ordinal()]) {
            case 1:
                return deserializeObject(jsonParser, deserializationContext, jsonNodeFactory);
            case 2:
                return deserializeArray(jsonParser, deserializationContext, jsonNodeFactory);
            case 3:
                return jsonNodeFactory.textNode(jsonParser.getText());
            case 4:
            default:
                throw deserializationContext.mappingException(getValueClass());
            case 5:
                return deserializeObject(jsonParser, deserializationContext, jsonNodeFactory);
            case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                Object embeddedObject = jsonParser.getEmbeddedObject();
                if (embeddedObject == null) {
                    return jsonNodeFactory.nullNode();
                }
                if (embeddedObject.getClass() == byte[].class) {
                    return jsonNodeFactory.binaryNode((byte[]) embeddedObject);
                }
                return jsonNodeFactory.POJONode(embeddedObject);
            case 7:
                JsonParser.NumberType numberType = jsonParser.getNumberType();
                if (numberType == JsonParser.NumberType.BIG_INTEGER || deserializationContext.isEnabled(DeserializationConfig.Feature.USE_BIG_INTEGER_FOR_INTS)) {
                    return jsonNodeFactory.numberNode(jsonParser.getBigIntegerValue());
                }
                if (numberType == JsonParser.NumberType.INT) {
                    return jsonNodeFactory.numberNode(jsonParser.getIntValue());
                }
                return jsonNodeFactory.numberNode(jsonParser.getLongValue());
            case 8:
                if (jsonParser.getNumberType() == JsonParser.NumberType.BIG_DECIMAL || deserializationContext.isEnabled(DeserializationConfig.Feature.USE_BIG_DECIMAL_FOR_FLOATS)) {
                    return jsonNodeFactory.numberNode(jsonParser.getDecimalValue());
                }
                return jsonNodeFactory.numberNode(jsonParser.getDoubleValue());
            case 9:
                return jsonNodeFactory.booleanNode(true);
            case 10:
                return jsonNodeFactory.booleanNode(false);
            case 11:
                return jsonNodeFactory.nullNode();
        }
    }
}
