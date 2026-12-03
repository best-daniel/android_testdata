package com.google.android.recaptcha.internal;

import defpackage.ex6;
import defpackage.tob;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgq {
    private final ex6 zza;

    public zzgq() {
        int i = zzbj.zza;
        this.zza = tob.d(zzgp.zza);
    }

    public final HttpURLConnection zza(String str) throws zzbr, IOException {
        if (!((zzgo) this.zza.getValue()).zzb(str)) {
            throw new zzbr(zzbp.zzc, zzbo.zzQ, null);
        }
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        uRLConnectionOpenConnection.getClass();
        return (HttpURLConnection) uRLConnectionOpenConnection;
    }
}
