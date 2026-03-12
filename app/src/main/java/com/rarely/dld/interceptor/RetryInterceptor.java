package com.rarely.dld.interceptor;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class RetryInterceptor implements Interceptor {
    private final int maxRetries;
    private final long retryDelayMs;
    private int retryCount;

    public RetryInterceptor(int maxRetries, long retryDelayMs) {
        this.maxRetries = maxRetries;
        this.retryDelayMs = retryDelayMs;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        retryCount = 0;

        Response response = null;
        boolean retry = false;
        do {
            response = chain.proceed(request);

            if (!response.isSuccessful() && retryCount < maxRetries) {
                retry = true;
                retryCount++;
                sleep(retryDelayMs);
                continue;
            }

            retry = false;
        } while (retry);

        return response;
    }

    private void sleep(long mills) {
        try {
            Thread.sleep(mills);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
