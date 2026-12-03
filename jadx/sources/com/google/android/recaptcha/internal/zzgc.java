package com.google.android.recaptcha.internal;

import defpackage.ex6;
import defpackage.kaf;
import defpackage.rg6;
import defpackage.tob;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgc implements zzga {
    private final ex6 zza;

    public zzgc() {
        int i = zzbj.zza;
        this.zza = tob.d(zzgb.zza);
    }

    @Override // com.google.android.recaptcha.internal.zzga
    public final zztn zza(String str, zzvd zzvdVar) throws zzbr {
        zzfy zzfyVarZza = null;
        try {
            try {
                zzfyVarZza = ((zzfz) this.zza.getValue()).zza(str);
                zzfyVarZza.zzc();
                zzfyVarZza.zze(zzvdVar.zzd());
                zzps zzpsVarZza = zzfyVarZza.zza(zztn.zzj());
                zzpsVarZza.getClass();
                zztn zztnVar = (zztn) zzpsVarZza;
                zzfyVarZza.zzd();
                return zztnVar;
            } catch (zzbr e) {
                if (zzfyVarZza == null || !rg6.d(e.zza(), zzbo.zzax)) {
                    throw e;
                }
                try {
                    throw zzbq.zza(zzvj.zzg(zzfyVarZza.zzb().getErrorStream()).zzi());
                } catch (Exception e2) {
                    throw new zzbr(zzbp.zzc, zzbo.zzG, e2.getMessage());
                }
            } catch (Exception e3) {
                throw new zzbr(zzbp.zzc, zzbo.zzF, e3.getMessage());
            }
        } catch (Throwable th) {
            if (zzfyVarZza != null) {
                zzfyVarZza.zzd();
            }
            throw th;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzga
    public final String zzb(String str) throws zzbr {
        try {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
                uRLConnectionOpenConnection.getClass();
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestProperty("Accept", "application/x-protobuffer");
                httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() != 200) {
                    throw new zzbr(zzbp.zzc, new zzbo(httpURLConnection.getResponseCode()), null);
                }
                try {
                    return kaf.c("gzip".equals(httpURLConnection.getContentEncoding()) ? new InputStreamReader(new GZIPInputStream(httpURLConnection.getInputStream())) : new InputStreamReader(httpURLConnection.getInputStream()));
                } catch (Exception unused) {
                    throw new zzbr(zzbp.zzc, zzbo.zzP, null);
                }
            } catch (Exception unused2) {
                throw new zzbr(zzbp.zzc, zzbo.zzO, null);
            }
        } catch (Exception unused3) {
            throw new zzbr(zzbp.zzb, zzbo.zzN, null);
        }
    }
}
