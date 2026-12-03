package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityManager;
import defpackage.ex6;
import defpackage.h13;
import defpackage.iic;
import defpackage.jf3;
import defpackage.l78;
import defpackage.mwc;
import defpackage.n78;
import defpackage.oq3;
import defpackage.rg6;
import defpackage.tob;
import defpackage.wx3;
import defpackage.wye;
import defpackage.zh3;
import defpackage.zif;
import java.util.Timer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbb {
    public h13 zza;
    private final ex6 zzb;
    private zzbc zzc;
    private final ex6 zzd;
    private final ex6 zze;
    private long zzf;
    private final l78 zzg;
    private boolean zzh;

    public zzbb(long j) {
        int i = zzbj.zza;
        this.zzb = tob.d(zzav.zza);
        this.zzc = zzbc.zza;
        this.zzd = tob.d(zzaw.zza);
        this.zze = tob.d(zzax.zza);
        this.zzg = new n78();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzcc zzi() {
        return (zzcc) this.zzb.getValue();
    }

    private final zzfj zzj() {
        return (zzfj) this.zzd.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzk(jf3 jf3Var) {
        zzar zzarVar;
        if (jf3Var instanceof zzar) {
            zzarVar = (zzar) jf3Var;
            int i = zzarVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzarVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzarVar = new zzar(this, jf3Var);
            }
        } else {
            zzarVar = new zzar(this, jf3Var);
        }
        Object obj = zzarVar.zza;
        int i2 = zzarVar.zzc;
        if (i2 != 0) {
            if (i2 == 1) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        wx3 wx3VarZza = zzco.zza(((StandardIntegrityManager) this.zze.getValue()).prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.zzf).build()));
        zzarVar.zzc = 1;
        Object objAwait = wx3VarZza.await(zzarVar);
        zh3 zh3Var = zh3.a;
        return objAwait == zh3Var ? zh3Var : objAwait;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        if (r8 == r5) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzl(java.lang.String r7, defpackage.jf3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.google.android.recaptcha.internal.zzas
            if (r0 == 0) goto L13
            r0 = r8
            com.google.android.recaptcha.internal.zzas r0 = (com.google.android.recaptcha.internal.zzas) r0
            int r1 = r0.zzc
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzc = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzas r0 = new com.google.android.recaptcha.internal.zzas
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.zza
            int r1 = r0.zzc
            r2 = 0
            r3 = 2
            r4 = 1
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.mwc.g(r8)
            goto L6b
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r2
        L31:
            java.lang.String r7 = r0.zzd
            defpackage.mwc.g(r8)
            goto L4a
        L37:
            defpackage.mwc.g(r8)
            h13 r6 = r6.zzf()
            r0.zzd = r7
            r0.zzc = r4
            i13 r6 = (defpackage.i13) r6
            java.lang.Object r8 = r6.w(r0)
            if (r8 == r5) goto L72
        L4a:
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenProvider r8 = (com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenProvider) r8
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenRequest$Builder r6 = com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenRequest.builder()
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenRequest$Builder r6 = r6.setRequestHash(r7)
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenRequest r6 = r6.build()
            com.google.android.gms.tasks.Task r6 = r8.request(r6)
            wx3 r6 = com.google.android.recaptcha.internal.zzco.zza(r6)
            r0.zzd = r2
            r0.zzc = r3
            java.lang.Object r8 = r6.await(r0)
            if (r8 != r5) goto L6b
            goto L72
        L6b:
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityToken r8 = (com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityToken) r8
            java.lang.String r6 = r8.token()
            return r6
        L72:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzbb.zzl(java.lang.String, jf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        if (r10 != r6) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzd(java.lang.String r9, defpackage.jf3 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.google.android.recaptcha.internal.zzaq
            if (r0 == 0) goto L13
            r0 = r10
            com.google.android.recaptcha.internal.zzaq r0 = (com.google.android.recaptcha.internal.zzaq) r0
            int r1 = r0.zzc
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzc = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzaq r0 = new com.google.android.recaptcha.internal.zzaq
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.zza
            int r1 = r0.zzc
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            zh3 r6 = defpackage.zh3.a
            if (r1 == 0) goto L44
            if (r1 == r5) goto L3c
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            defpackage.mwc.g(r10)
            goto L73
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r8)
            return r2
        L34:
            java.lang.String r8 = r0.zze
            com.google.android.recaptcha.internal.zzbb r9 = r0.zzd
            defpackage.mwc.g(r10)
            goto L67
        L3c:
            java.lang.String r9 = r0.zze
            com.google.android.recaptcha.internal.zzbb r8 = r0.zzd
            defpackage.mwc.g(r10)     // Catch: java.lang.Exception -> L57
            goto L54
        L44:
            defpackage.mwc.g(r10)
            r0.zzd = r8     // Catch: java.lang.Exception -> L57
            r0.zze = r9     // Catch: java.lang.Exception -> L57
            r0.zzc = r5     // Catch: java.lang.Exception -> L57
            java.lang.Object r10 = r8.zzl(r9, r0)     // Catch: java.lang.Exception -> L57
            if (r10 != r6) goto L54
            goto L76
        L54:
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Exception -> L57
            return r10
        L57:
            r0.zzd = r8
            r0.zze = r9
            r0.zzc = r4
            java.lang.Object r10 = r8.zze(r0)
            if (r10 != r6) goto L64
            goto L76
        L64:
            r7 = r9
            r9 = r8
            r8 = r7
        L67:
            r0.zzd = r2
            r0.zze = r2
            r0.zzc = r3
            java.lang.Object r10 = r9.zzl(r8, r0)
            if (r10 == r6) goto L76
        L73:
            java.lang.String r10 = (java.lang.String) r10
            return r10
        L76:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzbb.zzd(java.lang.String, jf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zze(jf3 jf3Var) throws zzbr {
        zzay zzayVar;
        n78 n78Var;
        l78 l78Var;
        if (jf3Var instanceof zzay) {
            zzayVar = (zzay) jf3Var;
            int i = zzayVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzayVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzayVar = new zzay(this, jf3Var);
            }
        } else {
            zzayVar = new zzay(this, jf3Var);
        }
        Object obj = zzayVar.zzb;
        int i2 = zzayVar.zzd;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                l78 l78Var2 = this.zzg;
                zzayVar.zze = this;
                zzayVar.zza = l78Var2;
                zzayVar.zzd = 1;
                n78Var = (n78) l78Var2;
                if (n78Var.f(zzayVar) != zh3Var) {
                }
                l78Var = n78Var;
                return zh3Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l78 l78Var3 = (l78) zzayVar.zza;
            zzbb zzbbVar = zzayVar.zze;
            mwc.g(obj);
            l78Var = l78Var3;
            this = zzbbVar;
            l78Var = n78Var;
            if (!rg6.d(this.zzc, zzbc.zza)) {
                ((n78) l78Var).h(null);
                return iicVar;
            }
            this.zzc = zzbc.zzb;
            ((n78) l78Var).h(null);
            zzfi zzfiVarZza = this.zzj().zza();
            zzfiVarZza.zzc(this.zzj().zza().zzd());
            zzfiVarZza.zzb(2);
            zzfm zzfmVarZzf = zzfiVarZza.zzf(38);
            this.zza = zif.b();
            wye.e(this.zzi().zzc(), null, null, new zzba(this, zzfmVarZzf, null), 3);
            zzayVar.zze = null;
            zzayVar.zza = null;
            zzayVar.zzd = 2;
            if (!this.zzh) {
                new Timer().schedule(new zzat(this), 28800000L, 28800000L);
                this.zzh = true;
            }
            if (iicVar != zh3Var) {
                return iicVar;
            }
            l78Var = n78Var;
            return zh3Var;
        } catch (Throwable th) {
            ((n78) l78Var).h(null);
            throw th;
        }
    }

    public final h13 zzf() {
        h13 h13Var = this.zza;
        if (h13Var != null) {
            return h13Var;
        }
        return null;
    }

    public final void zzh(long j) {
        this.zzf = j;
    }

    public zzbb() {
        this(28800000L);
    }
}
