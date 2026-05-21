package com.parejas.verdadoreto.network;

import androidx.annotation.NonNull;

import com.parejas.verdadoreto.model.Card;
import com.parejas.verdadoreto.model.IntensityLevel;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;

/**
 * Repository that abstracts Retrofit calls behind a clean callback API.
 * All network calls use {@link Call#enqueue} to avoid blocking the UI thread.
 */
public class CardRepository {

    private static final String POSTGREST_EQ_PREFIX = "eq.";

    private final CardApiService apiService;

    public CardRepository(CardApiService apiService) {
        this.apiService = apiService;
    }

    /**
     * Fetches every card in the database.
     */
    public void fetchAllCards(ApiCallback<List<Card>> callback) {
        apiService.getAllCards().enqueue(createRetrofitCallback(callback));
    }

    /**
     * Fetches cards whose level matches the given intensity.
     */
    public void fetchCardsByLevel(IntensityLevel level,
                                  ApiCallback<List<Card>> callback) {
        String query = POSTGREST_EQ_PREFIX + level.getApiValue();
        apiService.getCardsByLevel(query).enqueue(createRetrofitCallback(callback));
    }

    /* ── Private helper ─────────────────────────────────────── */

    private Callback<List<Card>> createRetrofitCallback(
            ApiCallback<List<Card>> callback) {

        return new Callback<List<Card>>() {
            @Override
            public void onResponse(@NonNull Call<List<Card>> call,
                                   @NonNull Response<List<Card>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                    return;
                }
                callback.onError("Error del servidor: código " + response.code());
            }

            @Override
            public void onFailure(@NonNull Call<List<Card>> call,
                                  @NonNull Throwable t) {
                if (t instanceof IOException) {
                    callback.onError("Error de conexión: " + t.getMessage());
                    return;
                }
                if (t instanceof HttpException) {
                    callback.onError("Error HTTP: " + t.getMessage());
                    return;
                }
                callback.onError("Error inesperado: " + t.getMessage());
            }
        };
    }
}
