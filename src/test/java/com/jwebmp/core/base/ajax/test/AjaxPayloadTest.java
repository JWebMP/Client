package com.jwebmp.core.base.ajax.test;

import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AjaxPayloadTest {
    private static final JsonMapper JSON = JsonMapper.builder().build();

    @Test
    void copiesIncomingEventIdentityParametersAndExtensionFields() {
        var incoming = JSON.readValue("""
                {
                  "componentId": "quantity",
                  "eventClass": "fixture.events.Change",
                  "hashbang": "#quantity",
                  "parameters": {"value": "2"},
                  "traceId": "trace-123"
                }
                """, AjaxCall.class);
        var call = new AjaxCall<>();
        assertSame(call, call.fromCall(incoming));

        assertEquals("quantity", call.getComponentId());
        assertEquals("fixture.events.Change", call.getClassName());
        assertEquals("#quantity", call.getHashBang());
        assertEquals(Map.of("value", "2"), call.getParameters());
        assertEquals("trace-123", call.getUnknownFields().get("traceId"));

        call.setOtherField("traceId", "local-trace");
        assertEquals("trace-123", incoming.getUnknownFields().get("traceId"));
    }

    @Test
    void supportsAnIncomingCallWithOmittedOptionalFields() {
        var incoming = JSON.readValue("{\"componentId\":\"quantity\"}", AjaxCall.class);
        var call = new AjaxCall<>().fromCall(incoming);

        assertEquals("quantity", call.getComponentId());
        assertNull(call.getClassName());
        assertTrue(call.getParameters().isEmpty());
        assertTrue(call.getUnknownFields().isEmpty());
    }

    @Test
    void serializesNamedResponseDataAndFailureStatus() throws Exception {
        var response = new AjaxResponse<>().addDataResponse("quantity", Map.of("value", 2));
        assertTrue(JSON.valueToTree(response).path("success").asBoolean());

        response.setSuccess(false);
        var failed = JSON.valueToTree(response);
        assertTrue(failed.path("success").isBoolean());
        assertFalse(failed.path("success").asBoolean());
        assertEquals(2, failed.path("data").path("quantity").path("value").asInt());
    }
}
