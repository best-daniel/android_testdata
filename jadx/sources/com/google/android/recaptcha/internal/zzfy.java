package com.google.android.recaptcha.internal;

import defpackage.tze;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfy {
    private final HttpURLConnection zza;

    public zzfy(HttpURLConnection httpURLConnection) {
        this.zza = httpURLConnection;
    }

    private final InputStream zzf() throws zzbr {
        try {
            return this.zza.getInputStream();
        } catch (UnknownServiceException e) {
            throw new zzbr(zzbp.zzc, zzbo.zzaf, e.getMessage());
        } catch (IOException e2) {
            throw new zzbr(zzbp.zzc, zzbo.zzae, e2.getMessage());
        } catch (Exception e3) {
            throw new zzbr(zzbp.zzc, zzbo.zzak, e3.getMessage());
        }
    }

    private final OutputStream zzg() throws zzbr {
        try {
            return this.zza.getOutputStream();
        } catch (UnknownServiceException e) {
            throw new zzbr(zzbp.zzc, zzbo.zzaf, e.getMessage());
        } catch (IOException e2) {
            throw new zzbr(zzbp.zzc, zzbo.zzae, e2.getMessage());
        } catch (Exception e3) {
            throw new zzbr(zzbp.zzc, zzbo.zzak, e3.getMessage());
        }
    }

    public final zzps zza(zzps zzpsVar) throws zzbr {
        try {
            int responseCode = this.zza.getResponseCode();
            if (responseCode != 200) {
                if (responseCode == 400) {
                    throw new zzbr(zzbp.zzc, zzbo.zzax, null);
                }
                if (responseCode != 503 && responseCode != 403) {
                    if (responseCode != 404) {
                        throw new zzbr(zzbp.zzc, zzbo.zzK, null);
                    }
                    throw new zzbr(zzbp.zzc, zzbo.zzi, null);
                }
                throw new zzbr(zzbp.zzi, zzbo.zzJ, null);
            }
            byte[] bArrO = tze.o(zzf());
            if (bArrO.length == 0) {
                throw new zzbr(zzbp.zzc, zzbo.zzaw, null);
            }
            try {
                Object objZzb = zzpsVar.zzD().zzb(bArrO);
                objZzb.getClass();
                return (zzps) objZzb;
            } catch (Exception e) {
                throw new zzbr(zzbp.zzc, zzbo.zzG, e.getMessage());
            }
        } catch (Exception e2) {
            throw new zzbr(zzbp.zzc, zzbo.zzah, e2.getMessage());
        }
    }

    public final HttpURLConnection zzb() {
        return this.zza;
    }

    public final void zzc() throws zzbr {
        try {
            this.zza.connect();
        } catch (SocketTimeoutException e) {
            throw new zzbr(zzbp.zzc, zzbo.zzac, e.getMessage());
        } catch (IOException e2) {
            throw new zzbr(zzbp.zzc, zzbo.zzad, e2.getMessage());
        } catch (Exception e3) {
            throw new zzbr(zzbp.zzc, zzbo.zzaj, e3.getMessage());
        }
    }

    public final void zzd() {
        this.zza.disconnect();
    }

    public final void zze(byte[] bArr) throws zzbr {
        try {
            zzg().write(bArr);
        } catch (zzbr e) {
            throw e;
        } catch (IOException e2) {
            throw new zzbr(zzbp.zzc, zzbo.zzag, e2.getMessage());
        } catch (Exception e3) {
            throw new zzbr(zzbp.zzc, zzbo.zzal, e3.getMessage());
        }
    }
}
