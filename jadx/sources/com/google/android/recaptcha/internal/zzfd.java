package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.rg6;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfd implements zzdf {
    private final zzer zza;
    private zzde zzb = zzde.zza;
    private zztn zzc;

    public zzfd(zzer zzerVar) {
        this.zza = zzerVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.google.android.recaptcha.internal.zzdf
    public final Object zza(String str, RecaptchaAction recaptchaAction, long j, jf3 jf3Var) throws zzbr {
        zzfb zzfbVar;
        RecaptchaAction recaptchaAction2;
        double d;
        zzfd zzfdVar;
        String str2;
        zzfd zzfdVar2 = this;
        String str3 = str;
        if (jf3Var instanceof zzfb) {
            zzfbVar = (zzfb) jf3Var;
            int i = zzfbVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfbVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzfbVar = new zzfb(zzfdVar2, jf3Var);
            }
        } else {
            zzfbVar = new zzfb(zzfdVar2, jf3Var);
        }
        Object objZzm = zzfbVar.zzb;
        int i2 = zzfbVar.zzd;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objZzm);
                if (!rg6.d(zzfdVar2.zzb, zzde.zzb)) {
                    throw new zzbr(zzbp.zzb, zzbo.zzas, null);
                }
                double d2 = j;
                zzer zzerVar = zzfdVar2.zza;
                double d3 = 0.45d * d2;
                zzfbVar.zze = zzfdVar2;
                zzfbVar.zzf = str3;
                recaptchaAction2 = recaptchaAction;
                zzfbVar.zzg = recaptchaAction2;
                d = d2 * 0.55d;
                zzfbVar.zza = d;
                zzfbVar.zzd = 1;
                objZzm = zzerVar.zzm(str3, (long) d3, zzfbVar);
                if (objZzm != zh3Var) {
                }
                return zh3Var;
            }
            if (i2 == 1) {
                double d4 = zzfbVar.zza;
                recaptchaAction2 = zzfbVar.zzg;
                String str4 = zzfbVar.zzf;
                zzfd zzfdVar3 = zzfbVar.zze;
                mwc.g(objZzm);
                zzfdVar2 = zzfdVar3;
                d = d4;
                str3 = str4;
            } else {
                if (i2 != 2) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = zzfbVar.zzf;
                zzfdVar = zzfbVar.zze;
                mwc.g(objZzm);
            }
            zzug zzugVar = (zzug) objZzm;
            zzfdVar.zza.zzr(str2, zzugVar);
            String strZzj = zzugVar.zzj();
            strZzj.getClass();
            return strZzj;
            zztx zztxVar = (zztx) objZzm;
            zzer zzerVar2 = zzfdVar2.zza;
            zztn zztnVar = zzfdVar2.zzc;
            if (zztnVar == null) {
                zztnVar = null;
            }
            zzue zzueVarZzj = zzerVar2.zzj(recaptchaAction2, zztxVar, zztnVar);
            zzfbVar.zze = zzfdVar2;
            zzfbVar.zzf = str3;
            zzfbVar.zzg = null;
            zzfbVar.zzd = 2;
            String str5 = str3;
            objZzm = zzfdVar2.zza.zzn(zzueVarZzj, str5, (long) d, zzfbVar);
            if (objZzm != zh3Var) {
                zzfdVar = zzfdVar2;
                str2 = str5;
                zzug zzugVar2 = (zzug) objZzm;
                zzfdVar.zza.zzr(str2, zzugVar2);
                String strZzj2 = zzugVar2.zzj();
                strZzj2.getClass();
                return strZzj2;
            }
            return zh3Var;
        } catch (zzbr e) {
            throw e;
        } catch (Exception e2) {
            throw new zzbr(zzbp.zzb, zzbo.zzaC, e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0093, code lost:
    
        if (r12.zza.zzo(r15, (long) r13, r0) != r5) goto L34;
     */
    @Override // com.google.android.recaptcha.internal.zzdf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzb(long r13, defpackage.jf3 r15) throws com.google.android.recaptcha.internal.zzbr {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.google.android.recaptcha.internal.zzfc
            if (r0 == 0) goto L13
            r0 = r15
            com.google.android.recaptcha.internal.zzfc r0 = (com.google.android.recaptcha.internal.zzfc) r0
            int r1 = r0.zzd
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzd = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzfc r0 = new com.google.android.recaptcha.internal.zzfc
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.zzb
            int r1 = r0.zzd
            iic r2 = defpackage.iic.a
            r3 = 2
            r4 = 1
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L46
            if (r1 == r4) goto L38
            if (r1 != r3) goto L31
            com.google.android.recaptcha.internal.zzfd r12 = r0.zze
            defpackage.mwc.g(r15)     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            goto L95
        L2e:
            r13 = move-exception
            goto L9d
        L31:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r12)
            r12 = 0
            return r12
        L38:
            double r12 = r0.zza
            com.google.android.recaptcha.internal.zzfd r14 = r0.zze
            defpackage.mwc.g(r15)     // Catch: com.google.android.recaptcha.internal.zzbr -> L43
            r10 = r12
            r12 = r14
            r13 = r10
            goto L84
        L43:
            r13 = move-exception
            r12 = r14
            goto L9d
        L46:
            defpackage.mwc.g(r15)
            com.google.android.recaptcha.internal.zzde r15 = r12.zzb
            com.google.android.recaptcha.internal.zzdb r1 = com.google.android.recaptcha.internal.zzde.zzb()
            boolean r15 = defpackage.rg6.d(r15, r1)
            if (r15 != 0) goto La4
            com.google.android.recaptcha.internal.zzde r15 = r12.zzb
            com.google.android.recaptcha.internal.zzda r1 = com.google.android.recaptcha.internal.zzde.zza()
            boolean r15 = defpackage.rg6.d(r15, r1)
            if (r15 == 0) goto L62
            goto La4
        L62:
            com.google.android.recaptcha.internal.zzdc r15 = com.google.android.recaptcha.internal.zzde.zzc()
            r12.zzb = r15
            double r13 = (double) r13
            com.google.android.recaptcha.internal.zzer r15 = r12.zza     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            r6 = 4603579539098121011(0x3fe3333333333333, double:0.6)
            double r6 = r6 * r13
            r0.zze = r12     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            r8 = 4600877379321698714(0x3fd999999999999a, double:0.4)
            double r13 = r13 * r8
            r0.zza = r13     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            r0.zzd = r4     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            long r6 = (long) r6     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            java.lang.Object r15 = r15.zzp(r6, r0)     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            if (r15 == r5) goto L9c
        L84:
            com.google.android.recaptcha.internal.zztn r15 = (com.google.android.recaptcha.internal.zztn) r15     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            r12.zzc = r15     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            com.google.android.recaptcha.internal.zzer r1 = r12.zza     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            long r13 = (long) r13     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            r0.zze = r12     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            r0.zzd = r3     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            java.lang.Object r13 = r1.zzo(r15, r13, r0)     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            if (r13 == r5) goto L9c
        L95:
            com.google.android.recaptcha.internal.zzdb r13 = com.google.android.recaptcha.internal.zzde.zzb()     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            r12.zzb = r13     // Catch: com.google.android.recaptcha.internal.zzbr -> L2e
            return r2
        L9c:
            return r5
        L9d:
            com.google.android.recaptcha.internal.zzda r14 = com.google.android.recaptcha.internal.zzde.zza()
            r12.zzb = r14
            throw r13
        La4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzfd.zzb(long, jf3):java.lang.Object");
    }
}
