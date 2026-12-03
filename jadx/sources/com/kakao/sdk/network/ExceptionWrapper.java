package com.kakao.sdk.network;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ExceptionWrapper extends IOException {
    public final Throwable a;

    public ExceptionWrapper(Throwable th) {
        this.a = th;
    }
}
