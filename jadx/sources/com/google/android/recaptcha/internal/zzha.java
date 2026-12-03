package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import defpackage.wye;
import defpackage.xh3;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzha {
    private final WebView zza;
    private final xh3 zzb;

    public zzha(WebView webView, xh3 xh3Var) {
        this.zza = webView;
        this.zzb = xh3Var;
    }

    public final void zzb(String str, String... strArr) {
        wye.e(this.zzb, null, null, new zzgz((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null), 3);
    }
}
