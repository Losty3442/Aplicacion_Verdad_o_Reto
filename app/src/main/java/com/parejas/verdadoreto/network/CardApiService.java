package com.parejas.verdadoreto.network;

import com.parejas.verdadoreto.model.Card;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/**
 * Retrofit service interface for the Supabase 'cards' table.
 * Uses PostgREST query syntax for filtering (e.g. "eq.INOCENTE").
 */
public interface CardApiService {

    /**
     * Fetches cards filtered by intensity level.
     *
     * @param levelQuery PostgREST filter, e.g. "eq.INOCENTE"
     * @return Retrofit Call wrapping a list of cards
     */
    @GET("retos_pareja")
    Call<List<Card>> getCardsByLevel(@Query("nivel_intensidad") String levelQuery);

    /**
     * Fetches all cards from the database.
     *
     * @return Retrofit Call wrapping the complete list of cards
     */
    @GET("retos_pareja")
    Call<List<Card>> getAllCards();
}
