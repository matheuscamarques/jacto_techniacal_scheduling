package br.com.jacto.common.interceptor;

import br.com.jacto.common.util.TraceIdContext;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class TraceIdRequestInterceptor implements HandlerInterceptor {

    private static final String X_TRACE_ID = "X-Trace-ID";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String traceId = request.getHeader(X_TRACE_ID);
        if (traceId != null && !traceId.isEmpty()) {
            TraceIdContext.setTraceId(traceId);
        } else {
            TraceIdContext.setTraceId(TraceIdContext.generateNewTraceId()); // Generate if not present (e.g., direct access to service)
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        // Not used for this purpose
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        TraceIdContext.clearTraceId();
    }
}