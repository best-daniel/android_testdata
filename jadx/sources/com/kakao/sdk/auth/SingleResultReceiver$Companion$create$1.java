package com.kakao.sdk.auth;

import android.net.Uri;
import defpackage.jg0;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class SingleResultReceiver$Companion$create$1 extends SingleResultReceiver<Object> {
    @Override // com.kakao.sdk.common.util.BaseResultReceiver
    public final boolean a(Uri uri) {
        String queryParameter = uri.getQueryParameter("code");
        return queryParameter == null || queryParameter.length() == 0;
    }

    @Override // com.kakao.sdk.common.util.BaseResultReceiver
    public final Throwable d(Uri uri) {
        return (Throwable) jg0.a.invoke(uri);
    }

    @Override // com.kakao.sdk.common.util.BaseResultReceiver
    public final Object e(Uri uri) {
        return uri.getQueryParameter("code");
    }
}
