package com.google.android.recaptcha.internal;

import java.net.HttpURLConnection;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfz {
    private final zzgq zza;

    public /* synthetic */ zzfz(zzgq zzgqVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = new zzgq();
    }

    public final zzfy zza(String str) throws zzbr {
        try {
            HttpURLConnection httpURLConnectionZza = this.zza.zza(str);
            httpURLConnectionZza.setRequestMethod("POST");
            httpURLConnectionZza.setDoOutput(true);
            httpURLConnectionZza.setRequestProperty("Content-Type", "application/x-protobuffer");
            return new zzfy(httpURLConnectionZza);
        } catch (zzbr e) {
            throw e;
        } catch (Exception e2) {
            throw new zzbr(zzbp.zzc, zzbo.zzai, e2.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzfz() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
