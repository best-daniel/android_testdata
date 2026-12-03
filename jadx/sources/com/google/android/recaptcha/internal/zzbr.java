package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaErrorCode;
import com.google.android.recaptcha.RecaptchaException;
import defpackage.jq7;
import defpackage.lr8;
import defpackage.rg6;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbr extends Exception {
    public static final /* synthetic */ int zza = 0;
    private static final Map zzb;
    private final zzbp zzc;
    private final zzbo zzd;
    private final String zze;
    private final Map zzf;

    static {
        lr8 lr8Var = new lr8(zzvk.JS_NETWORK_ERROR, new zzbr(zzbp.zzc, zzbo.zzd, null));
        zzvk zzvkVar = zzvk.JS_INTERNAL_ERROR;
        zzbp zzbpVar = zzbp.zzb;
        zzb = jq7.g(lr8Var, new lr8(zzvkVar, new zzbr(zzbpVar, zzbo.zzc, null)), new lr8(zzvk.JS_INVALID_SITE_KEY, new zzbr(zzbp.zzd, zzbo.zze, null)), new lr8(zzvk.JS_INVALID_SITE_KEY_TYPE, new zzbr(zzbp.zze, zzbo.zzf, null)), new lr8(zzvk.JS_THIRD_PARTY_APP_PACKAGE_NAME_NOT_ALLOWED, new zzbr(zzbp.zzf, zzbo.zzg, null)), new lr8(zzvk.JS_INVALID_ACTION, new zzbr(zzbp.zzg, zzbo.zzh, null)), new lr8(zzvk.JS_PROGRAM_ERROR, new zzbr(zzbpVar, zzbo.zzj, null)));
    }

    public zzbr(zzbp zzbpVar, zzbo zzboVar, String str) {
        this.zzc = zzbpVar;
        this.zzd = zzboVar;
        this.zze = str;
        zzbp zzbpVar2 = zzbp.zzc;
        RecaptchaErrorCode recaptchaErrorCode = RecaptchaErrorCode.NETWORK_ERROR;
        this.zzf = jq7.g(new lr8(zzbpVar2, new RecaptchaException(recaptchaErrorCode, null, 2, null)), new lr8(zzbp.zzh, new RecaptchaException(recaptchaErrorCode, null, 2, null)), new lr8(zzbp.zzi, new RecaptchaException(recaptchaErrorCode, null, 2, null)), new lr8(zzbp.zzd, new RecaptchaException(RecaptchaErrorCode.INVALID_SITEKEY, null, 2, null)), new lr8(zzbp.zze, new RecaptchaException(RecaptchaErrorCode.INVALID_KEYTYPE, null, 2, null)), new lr8(zzbp.zzf, new RecaptchaException(RecaptchaErrorCode.INVALID_PACKAGE_NAME, null, 2, null)), new lr8(zzbp.zzg, new RecaptchaException(RecaptchaErrorCode.INVALID_ACTION, null, 2, null)), new lr8(zzbp.zzb, new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, null, 2, null)), new lr8(zzbp.zzj, new RecaptchaException(RecaptchaErrorCode.INVALID_TIMEOUT, null, 2, null)));
    }

    public final zzbo zza() {
        return this.zzd;
    }

    public final zzbp zzb() {
        return this.zzc;
    }

    public final RecaptchaException zzc() {
        zzbo zzboVar = this.zzd;
        if (rg6.d(zzboVar, zzbo.zzI)) {
            return new RecaptchaException(RecaptchaErrorCode.INVALID_TIMEOUT, null, 2, null);
        }
        if (rg6.d(zzboVar, zzbo.zzao)) {
            return new RecaptchaException(RecaptchaErrorCode.NO_NETWORK_FOUND, null, 2, null);
        }
        RecaptchaException recaptchaException = (RecaptchaException) this.zzf.get(this.zzc);
        return recaptchaException == null ? new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, null, 2, null) : recaptchaException;
    }

    public final String zzd() {
        return this.zze;
    }
}
