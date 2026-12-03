package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.oo9;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzaz extends utb implements bb5 {
    long zza;
    boolean zzb;
    int zzc;
    final /* synthetic */ zzbb zzd;
    final /* synthetic */ zzfm zze;
    final /* synthetic */ oo9 zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaz(zzbb zzbbVar, zzfm zzfmVar, oo9 oo9Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzd = zzbbVar;
        this.zze = zzfmVar;
        this.zzf = oo9Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzaz(this.zzd, this.zze, this.zzf, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaz) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if (r8 != r3) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
    
        if (defpackage.zmf.d(r4, r7) != r3) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0081, code lost:
    
        return r3;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0049 -> B:13:0x0022). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x007c -> B:6:0x0011). Please report as a decompilation issue!!! */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Exception {
        /*
            r7 = this;
            int r0 = r7.zzc
            r1 = 0
            r2 = 1
            zh3 r3 = defpackage.zh3.a
            if (r0 == 0) goto L1c
            if (r0 == r2) goto L14
            boolean r0 = r7.zzb
            long r4 = r7.zza
            defpackage.mwc.g(r8)
        L11:
            r8 = r0
            goto L7f
        L14:
            long r4 = r7.zza
            defpackage.mwc.g(r8)     // Catch: java.lang.Exception -> L1a
            goto L30
        L1a:
            r8 = move-exception
            goto L4b
        L1c:
            defpackage.mwc.g(r8)
            r4 = 1000(0x3e8, double:4.94E-321)
            r8 = r2
        L22:
            if (r8 == 0) goto L83
            com.google.android.recaptcha.internal.zzbb r8 = r7.zzd     // Catch: java.lang.Exception -> L1a
            r7.zza = r4     // Catch: java.lang.Exception -> L1a
            r7.zzc = r2     // Catch: java.lang.Exception -> L1a
            java.lang.Object r8 = com.google.android.recaptcha.internal.zzbb.zzb(r8, r7)     // Catch: java.lang.Exception -> L1a
            if (r8 == r3) goto L81
        L30:
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenProvider r8 = (com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenProvider) r8     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzbb r0 = r7.zzd     // Catch: java.lang.Exception -> L1a
            h13 r0 = r0.zzf()     // Catch: java.lang.Exception -> L1a
            i13 r0 = (defpackage.i13) r0     // Catch: java.lang.Exception -> L1a
            r0.S(r8)     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzbb r8 = r7.zzd     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzbc r0 = com.google.android.recaptcha.internal.zzbc.zzc     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzbb.zzg(r8, r0)     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.zzfm r8 = r7.zze     // Catch: java.lang.Exception -> L1a
            r8.zza()     // Catch: java.lang.Exception -> L1a
            r8 = r1
            goto L22
        L4b:
            oo9 r0 = r7.zzf
            r0.a = r8
            boolean r0 = r8 instanceof com.google.android.play.core.integrity.StandardIntegrityException
            if (r0 == 0) goto L6c
            r0 = r8
            com.google.android.play.core.integrity.StandardIntegrityException r0 = (com.google.android.play.core.integrity.StandardIntegrityException) r0
            int r0 = r0.getErrorCode()
            r6 = -100
            if (r0 == r6) goto L6e
            r6 = -18
            if (r0 == r6) goto L6e
            r6 = -12
            if (r0 == r6) goto L6e
            r6 = -8
            if (r0 == r6) goto L6e
            r6 = -3
            if (r0 == r6) goto L6e
        L6c:
            r0 = r1
            goto L6f
        L6e:
            r0 = r2
        L6f:
            if (r0 == 0) goto L82
            r7.zza = r4
            r7.zzb = r2
            r8 = 2
            r7.zzc = r8
            java.lang.Object r8 = defpackage.zmf.d(r4, r7)
            if (r8 == r3) goto L81
            goto L11
        L7f:
            long r4 = r4 + r4
            goto L22
        L81:
            return r3
        L82:
            throw r8
        L83:
            iic r7 = defpackage.iic.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzaz.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
