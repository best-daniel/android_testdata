package com.bumptech.glide.load;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class HttpException extends IOException {
    public HttpException(int i, IOException iOException, String str) {
        super(str + ", status code: " + i, iOException);
    }
}
