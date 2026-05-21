package com.parejas.verdadoreto.network;

import com.parejas.verdadoreto.BuildConfig;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Thread-safe singleton providing a configured Retrofit instance
 * pointed at the Supabase PostgREST endpoint.
 */
public final class SupabaseClient {

    private static final String BASE_URL_SUFFIX = "/rest/v1/";

    private static volatile SupabaseClient instance;

    private final CardApiService cardApiService;

    private SupabaseClient() {
        OkHttpClient httpClient = buildHttpClient();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BuildConfig.SUPABASE_URL + BASE_URL_SUFFIX)
                .client(httpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        cardApiService = retrofit.create(CardApiService.class);
    }

    /**
     * Returns the singleton instance, creating it if needed (double-checked locking).
     */
    public static SupabaseClient getInstance() {
        if (instance == null) {
            synchronized (SupabaseClient.class) {
                if (instance == null) {
                    instance = new SupabaseClient();
                }
            }
        }
        return instance;
    }

    /**
     * @return the Retrofit-backed service for the cards table
     */
    public CardApiService getCardApiService() {
        return cardApiService;
    }

    private OkHttpClient buildHttpClient() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder()
                .addInterceptor(new SupabaseInterceptor(BuildConfig.SUPABASE_ANON_KEY));

        if (BuildConfig.DEBUG) {
            HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
            loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
            builder.addInterceptor(loggingInterceptor);
        }

        return builder.build();
    }
}
