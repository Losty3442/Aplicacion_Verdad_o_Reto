package com.parejas.verdadoreto.network;

import androidx.annotation.NonNull;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/**
 * OkHttp interceptor that injects Supabase authentication headers
 * into every outgoing request. Required for PostgREST API access.
 */
public class SupabaseInterceptor implements Interceptor {

    private static final String HEADER_API_KEY = "apikey";
    private static final String HEADER_AUTH = "Authorization";
    private static final String HEADER_CONTENT_TYPE = "Content-Type";
    private static final String HEADER_PREFER = "Prefer";

    private static final String BEARER_PREFIX = "Bearer ";
    private static final String JSON_TYPE = "application/json";
    private static final String PREFER_VALUE = "return=representation";

    private final String apiKey;

    /**
     * @param apiKey Supabase anon/service key for authentication
     */
    public SupabaseInterceptor(String apiKey) {
        this.apiKey = apiKey;
    }

    @NonNull
    @Override
    public Response intercept(@NonNull Chain chain) throws IOException {
        Request original = chain.request();

        Request authenticatedRequest = original.newBuilder()
                .header(HEADER_API_KEY, apiKey)
                .header(HEADER_AUTH, BEARER_PREFIX + apiKey)
                .header(HEADER_CONTENT_TYPE, JSON_TYPE)
                .header(HEADER_PREFER, PREFER_VALUE)
                .method(original.method(), original.body())
                .build();

        return chain.proceed(authenticatedRequest);
    }
}
