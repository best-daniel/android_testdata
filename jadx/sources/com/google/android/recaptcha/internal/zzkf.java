package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzkf extends utb implements bb5 {
    Object zza;
    int zzb;
    final /* synthetic */ zzkg zzc;
    final /* synthetic */ zzfm zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzkf(zzkg zzkgVar, zzfm zzfmVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzc = zzkgVar;
        this.zzd = zzfmVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzkf(this.zzc, this.zzd, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzkf) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (defpackage.sbf.f(20000, r6, r5) == r3) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        if (r6.zzc(r1, r5) == r3) goto L20;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = r5.zzb
            r1 = 2
            r2 = 1
            zh3 r3 = defpackage.zh3.a
            if (r0 == 0) goto L1e
            if (r0 == r2) goto L1a
            if (r0 == r1) goto L14
            java.lang.Object r0 = r5.zza
            com.google.android.recaptcha.internal.zzbr r0 = (com.google.android.recaptcha.internal.zzbr) r0
            defpackage.mwc.g(r6)
            goto L68
        L14:
            defpackage.mwc.g(r6)     // Catch: java.lang.Exception -> L18
            goto L6d
        L18:
            r6 = move-exception
            goto L40
        L1a:
            defpackage.mwc.g(r6)     // Catch: java.lang.Exception -> L18
            goto L2b
        L1e:
            defpackage.mwc.g(r6)
            com.google.android.recaptcha.internal.zzkg r6 = r5.zzc     // Catch: java.lang.Exception -> L18
            r5.zzb = r2     // Catch: java.lang.Exception -> L18
            java.lang.Object r6 = r6.zzx(r5)     // Catch: java.lang.Exception -> L18
            if (r6 == r3) goto L67
        L2b:
            com.google.android.recaptcha.internal.zzke r6 = new com.google.android.recaptcha.internal.zzke     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzkg r0 = r5.zzc     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzfm r2 = r5.zzd     // Catch: java.lang.Exception -> L18
            r4 = 0
            r6.<init>(r0, r2, r4)     // Catch: java.lang.Exception -> L18
            r5.zzb = r1     // Catch: java.lang.Exception -> L18
            r0 = 20000(0x4e20, double:9.8813E-320)
            java.lang.Object r5 = defpackage.sbf.f(r0, r6, r5)     // Catch: java.lang.Exception -> L18
            if (r5 != r3) goto L6d
            goto L67
        L40:
            r6.getMessage()
            com.google.android.recaptcha.internal.zzbr r0 = new com.google.android.recaptcha.internal.zzbr
            com.google.android.recaptcha.internal.zzbp r1 = com.google.android.recaptcha.internal.zzbp.zzb
            com.google.android.recaptcha.internal.zzbo r2 = com.google.android.recaptcha.internal.zzbo.zzV
            java.lang.String r4 = r6.getMessage()
            r0.<init>(r1, r2, r4)
            com.google.android.recaptcha.internal.zzbr r0 = com.google.android.recaptcha.internal.zzg.zza(r6, r0)
            com.google.android.recaptcha.internal.zzkg r6 = r5.zzc
            com.google.android.recaptcha.internal.zzcs r6 = r6.zzm()
            com.google.android.recaptcha.internal.zzkk r1 = com.google.android.recaptcha.internal.zzkk.zza
            r5.zza = r0
            r2 = 3
            r5.zzb = r2
            java.lang.Object r6 = r6.zzc(r1, r5)
            if (r6 != r3) goto L68
        L67:
            return r3
        L68:
            com.google.android.recaptcha.internal.zzfm r5 = r5.zzd
            r5.zzb(r0)
        L6d:
            iic r5 = defpackage.iic.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzkf.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
