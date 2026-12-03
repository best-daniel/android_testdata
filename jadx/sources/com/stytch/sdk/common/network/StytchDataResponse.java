package com.stytch.sdk.common.network;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class StytchDataResponse<T> {
    public static final int $stable = 0;
    private final T data;

    public StytchDataResponse(T t) {
        this.data = t;
    }

    public final T getData$sdk_release() {
        return this.data;
    }
}
