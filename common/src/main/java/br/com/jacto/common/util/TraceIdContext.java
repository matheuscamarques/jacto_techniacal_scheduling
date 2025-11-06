package br.com.jacto.common.util;

import org.slf4j.MDC;

import java.util.UUID;

public class TraceIdContext {

    private static final String X_TRACE_ID = "X-Trace-ID";

    public static String getTraceId() {
        return MDC.get(X_TRACE_ID);
    }

    public static void setTraceId(String traceId) {
        if (traceId != null && !traceId.isEmpty()) {
            MDC.put(X_TRACE_ID, traceId);
        } else {
            MDC.remove(X_TRACE_ID);
        }
    }

    public static String generateNewTraceId() {
        return UUID.randomUUID().toString();
    }

    public static void clearTraceId() {
        MDC.remove(X_TRACE_ID);
    }
}