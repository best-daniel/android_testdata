package com.kakao.sdk.common.util;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import com.kakao.sdk.common.model.KakaoSdkError;
import defpackage.bka;
import defpackage.g8a;
import defpackage.gze;
import defpackage.k5;
import defpackage.mv6;
import defpackage.mvd;
import defpackage.oe9;
import defpackage.xub;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseResultReceiver<T, E> extends ResultReceiver {
    public mv6 a;

    public abstract boolean a(Uri uri);

    public abstract void b(Throwable th);

    public abstract void c(Object obj);

    public abstract Throwable d(Uri uri);

    public abstract Object e(Uri uri);

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        Serializable serializable;
        bundle.getClass();
        xub xubVar = bka.d;
        mvd.c("***** Auth Code Status: " + bundle);
        if (i == -1) {
            Uri uri = (Uri) gze.e(bundle, "key.url", Uri.class);
            if (uri == null) {
                g8a.p();
                return;
            }
            if (a(uri)) {
                b(d(uri));
            } else {
                Object objE = e(uri);
                if (objE == null) {
                    b(new ClientError(ClientErrorCause.Unknown, "Failed to parse response\n" + uri));
                } else {
                    c(objE);
                }
            }
        } else if (i != 0) {
            b(new IllegalStateException(oe9.m("Unknown resultCode in ", getClass().getSimpleName(), "#onReceivedResult()")));
        } else {
            if (Build.VERSION.SDK_INT >= 34) {
                serializable = k5.g(bundle, "key.exception", KakaoSdkError.class);
            } else {
                serializable = bundle.getSerializable("key.exception");
                if (!KakaoSdkError.class.isInstance(serializable)) {
                    serializable = null;
                }
            }
            KakaoSdkError kakaoSdkError = (KakaoSdkError) serializable;
            if (kakaoSdkError != null) {
                b(kakaoSdkError);
            }
        }
        this.a = null;
    }
}
