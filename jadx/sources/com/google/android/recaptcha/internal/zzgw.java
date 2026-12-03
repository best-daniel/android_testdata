package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzgw extends utb implements bb5 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzhh zzd;
    final /* synthetic */ zzgx zze;
    final /* synthetic */ String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgw(zzhh zzhhVar, zzgx zzgxVar, String str, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzd = zzhhVar;
        this.zze = zzgxVar;
        this.zzf = str;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzgw(this.zzd, this.zze, this.zzf, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007f, code lost:
    
        if (r0.zzh(r7, r1, r6) == r2) goto L19;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.zzc
            r1 = 1
            zh3 r2 = defpackage.zh3.a
            if (r0 == 0) goto L1c
            if (r0 == r1) goto Le
            defpackage.mwc.g(r7)
            goto L82
        Le:
            java.lang.Object r0 = r6.zzb
            com.google.android.recaptcha.internal.zzkn r0 = (com.google.android.recaptcha.internal.zzkn) r0
            java.lang.Object r1 = r6.zza
            com.google.android.recaptcha.internal.zzvq r1 = (com.google.android.recaptcha.internal.zzvq) r1
            defpackage.mwc.g(r7)     // Catch: java.lang.Exception -> L1a
            goto L5d
        L1a:
            r7 = move-exception
            goto L6f
        L1c:
            defpackage.mwc.g(r7)
            com.google.android.recaptcha.internal.zzhh r7 = r6.zzd
            com.google.android.recaptcha.internal.zzcd r0 = new com.google.android.recaptcha.internal.zzcd
            r0.<init>()
            r7.zza = r0
            java.lang.String r7 = r6.zzf     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzlq r0 = com.google.android.recaptcha.internal.zzlq.zzh()     // Catch: java.lang.Exception -> L1a
            byte[] r7 = r0.zzj(r7)     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzvq r7 = com.google.android.recaptcha.internal.zzvq.zzi(r7)     // Catch: java.lang.Exception -> L1a
            r7.zzf()     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzgx r0 = r6.zze     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzjb r0 = com.google.android.recaptcha.internal.zzgx.zzb(r0)     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzvo r0 = r0.zza(r7)     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzkn r3 = com.google.android.recaptcha.internal.zzkn.zzb()     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzgx r4 = r6.zze     // Catch: java.lang.Exception -> L1a
            java.util.List r0 = r0.zzi()     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzhh r5 = r6.zzd     // Catch: java.lang.Exception -> L1a
            r6.zza = r7     // Catch: java.lang.Exception -> L1a
            r6.zzb = r3     // Catch: java.lang.Exception -> L1a
            r6.zzc = r1     // Catch: java.lang.Exception -> L1a
            java.lang.Object r0 = com.google.android.recaptcha.internal.zzgx.zzc(r4, r0, r5, r6)     // Catch: java.lang.Exception -> L1a
            if (r0 == r2) goto L81
            r1 = r7
            r0 = r3
        L5d:
            r0.zzf()     // Catch: java.lang.Exception -> L1a
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MICROSECONDS     // Catch: java.lang.Exception -> L1a
            long r3 = r0.zza(r7)     // Catch: java.lang.Exception -> L1a
            java.lang.Long r7 = new java.lang.Long     // Catch: java.lang.Exception -> L1a
            r7.<init>(r3)     // Catch: java.lang.Exception -> L1a
            r1.zzf()     // Catch: java.lang.Exception -> L1a
            goto L82
        L6f:
            com.google.android.recaptcha.internal.zzgx r0 = r6.zze
            com.google.android.recaptcha.internal.zzhh r1 = r6.zzd
            r3 = 0
            r6.zza = r3
            r6.zzb = r3
            r3 = 2
            r6.zzc = r3
            java.lang.Object r6 = com.google.android.recaptcha.internal.zzgx.zzd(r0, r7, r1, r6)
            if (r6 != r2) goto L82
        L81:
            return r2
        L82:
            iic r6 = defpackage.iic.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzgw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
