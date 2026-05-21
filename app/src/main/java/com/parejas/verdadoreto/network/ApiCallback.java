package com.parejas.verdadoreto.network;

/**
 * Generic callback interface for asynchronous network operations.
 *
 * <p>Used by the network layer to communicate results back to
 * the caller without coupling to specific Android components.</p>
 *
 * @param <T> the type of data returned on success
 * @author Verdad o Reto para Parejas
 */
public interface ApiCallback<T> {

    /**
     * Called when the network request completes successfully.
     *
     * @param data the response data
     */
    void onSuccess(T data);

    /**
     * Called when the network request fails.
     *
     * @param errorMessage a description of what went wrong
     */
    void onError(String errorMessage);
}
