package com.google.android.recaptcha.internal;

import android.app.Application;
import android.webkit.WebView;
import defpackage.ex6;
import defpackage.h13;
import defpackage.i13;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jv2;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.rg6;
import defpackage.tob;
import defpackage.wye;
import defpackage.zh3;
import defpackage.zif;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzkg extends zzf {
    public h13 zza;
    public zzgs zzb;
    private zztn zze;
    private final ex6 zzi;
    private final ex6 zzj;
    private final ex6 zzk;
    private final ex6 zzl;
    private final ex6 zzm;
    private final ex6 zzn;
    private final ex6 zzo;
    private zzfm zzp;
    private final Map zzc = zzkh.zza();
    private final Map zzd = new LinkedHashMap();
    private final zzcs zzf = new zzcs(zzkk.zza);
    private final zzkn zzg = zzkn.zzc();
    private final zzjn zzh = new zzjn(this);

    public zzkg() {
        int i = zzbj.zza;
        this.zzi = tob.d(zzjw.zza);
        this.zzj = tob.d(zzjx.zza);
        this.zzk = tob.d(zzjy.zza);
        this.zzl = tob.d(zzjz.zza);
        this.zzm = tob.d(zzka.zza);
        this.zzn = tob.d(zzkb.zza);
        this.zzo = tob.d(zzkc.zza);
    }

    private final Application zzD() {
        return (Application) this.zzm.getValue();
    }

    private final zzcc zzE() {
        return (zzcc) this.zzn.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzfi zzF() {
        zzfi zzfiVarZza = zzG().zza().zza();
        zzfiVarZza.zzc(zzfiVarZza.zzd());
        return zzfiVarZza;
    }

    private final zzfj zzG() {
        return (zzfj) this.zzo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzH(zztn zztnVar, jf3 jf3Var) {
        zzjq zzjqVar;
        if (jf3Var instanceof zzjq) {
            zzjqVar = (zzjq) jf3Var;
            int i = zzjqVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzjqVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzjqVar = new zzjq(this, jf3Var);
            }
        } else {
            zzjqVar = new zzjq(this, jf3Var);
        }
        Object objZza = zzjqVar.zza;
        int i2 = zzjqVar.zzc;
        try {
            if (i2 == 0) {
                mwc.g(objZza);
                zzgj zzgjVar = (zzgj) this.zzl.getValue();
                zzfi zzfiVarZzF = zzF();
                zzjqVar.zzd = this;
                zzjqVar.zzc = 1;
                objZza = zzgjVar.zza(zztnVar, zzfiVarZzF, zzjqVar);
                zh3 zh3Var = zh3.a;
                if (objZza == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = zzjqVar.zzd;
                mwc.g(objZza);
            }
            wye.e(this.zzE().zzb(), null, null, new zzjr(this, (String) objZza, null), 3);
        } catch (zzbr e) {
            ((i13) this.zzA()).g0(e);
        }
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzI(String str, jf3 jf3Var) {
        zzjs zzjsVar;
        String str2;
        Exception exc;
        zzkg zzkgVar;
        zzbr zzbrVar;
        zzfm zzfmVar;
        if (jf3Var instanceof zzjs) {
            zzjsVar = (zzjs) jf3Var;
            int i = zzjsVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzjsVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzjsVar = new zzjs(this, jf3Var);
            }
        } else {
            zzjsVar = new zzjs(this, jf3Var);
        }
        Object obj = zzjsVar.zza;
        int i2 = zzjsVar.zzc;
        if (i2 == 0) {
            mwc.g(obj);
            this.zzp = zzF().zzf(26);
            try {
                String strZza = ((zzch) this.zzj.getValue()).zza();
                zzjsVar.zzd = this;
                zzjsVar.zze = str;
                zzjsVar.zzf = strZza;
                zzjsVar.zzc = 1;
                Object objZzw = zzw(zzjsVar);
                zh3 zh3Var = zh3.a;
                if (objZzw == zh3Var) {
                    return zh3Var;
                }
                str2 = strZza;
                obj = objZzw;
            } catch (Exception e) {
                zzkgVar = this;
                exc = e;
                zzbrVar = new zzbr(zzbp.zzb, zzbo.zzU, exc.getMessage());
                zzfmVar = zzkgVar.zzp;
                if (zzfmVar != null) {
                    zzfmVar.zzb(zzbrVar);
                }
                zzkgVar.zzp = null;
                ((i13) zzkgVar.zzA()).g0(zzbrVar);
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str3 = zzjsVar.zzf;
            str = zzjsVar.zze;
            zzkgVar = zzjsVar.zzd;
            try {
                mwc.g(obj);
                str2 = str3;
                this = zzkgVar;
            } catch (Exception e2) {
                exc = e2;
                zzbrVar = new zzbr(zzbp.zzb, zzbo.zzU, exc.getMessage());
                zzfmVar = zzkgVar.zzp;
                if (zzfmVar != null) {
                    zzfmVar.zzb(zzbrVar);
                }
                zzkgVar.zzp = null;
                ((i13) zzkgVar.zzA()).g0(zzbrVar);
            }
        }
        ((WebView) obj).loadDataWithBaseURL(str2, str, "text/html", "utf-8", null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzJ(String str, jf3 jf3Var) {
        zzkd zzkdVar;
        zzkg zzkgVar;
        String str2;
        if (jf3Var instanceof zzkd) {
            zzkdVar = (zzkd) jf3Var;
            int i = zzkdVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzkdVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzkdVar = new zzkd(this, jf3Var);
            }
        } else {
            zzkdVar = new zzkd(this, jf3Var);
        }
        Object objZzb = zzkdVar.zza;
        int i2 = zzkdVar.zzc;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(objZzb);
            zzcs zzcsVar = this.zzf;
            zzkk[] zzkkVarArr = {zzkk.zzd, zzkk.zzc, zzkk.zzb};
            zzkdVar.zzd = this;
            zzkdVar.zze = str;
            zzkdVar.zzc = 1;
            objZzb = zzcsVar.zzb(zzkkVarArr, zzkdVar);
            if (objZzb != zh3Var) {
            }
            return zh3Var;
        }
        if (i2 == 1) {
            str = zzkdVar.zze;
            this = zzkdVar.zzd;
            mwc.g(objZzb);
        } else {
            if (i2 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = zzkdVar.zze;
            zzkgVar = zzkdVar.zzd;
            mwc.g(objZzb);
        }
        zzkgVar.zza = zif.b();
        zzfi zzfiVarZzF = zzkgVar.zzF();
        zzfiVarZzF.zzc(str2);
        wye.e(zzkgVar.zzE().zza(), null, null, new zzkf(zzkgVar, zzfiVarZzF.zzf(42), null), 3);
        return iicVar;
        if (((Boolean) objZzb).booleanValue()) {
            return iicVar;
        }
        zzcs zzcsVar2 = this.zzf;
        zzkk zzkkVar = zzkk.zzb;
        zzkdVar.zzd = this;
        zzkdVar.zze = str;
        zzkdVar.zzc = 2;
        if (zzcsVar2.zzc(zzkkVar, zzkdVar) != zh3Var) {
            String str3 = str;
            zzkgVar = this;
            str2 = str3;
            zzkgVar.zza = zif.b();
            zzfi zzfiVarZzF2 = zzkgVar.zzF();
            zzfiVarZzF2.zzc(str2);
            wye.e(zzkgVar.zzE().zza(), null, null, new zzkf(zzkgVar, zzfiVarZzF2.zzf(42), null), 3);
            return iicVar;
        }
        return zh3Var;
    }

    public static final /* synthetic */ zzgo zzp(zzkg zzkgVar) {
        return (zzgo) zzkgVar.zzk.getValue();
    }

    public final h13 zzA() {
        h13 h13Var = this.zza;
        if (h13Var != null) {
            return h13Var;
        }
        return null;
    }

    public final zzgx zzC(zztn zztnVar, zzcx zzcxVar, WebView webView) {
        zzha zzhaVar = new zzha(webView, zzE().zzb());
        zzjc zzjcVar = new zzjc();
        zzjcVar.zzb(jv2.w0(zztnVar.zzQ()));
        zzhj zzhjVar = new zzhj(zzhaVar, zzcxVar, new zzce());
        zzjd zzjdVar = new zzjd(zzjcVar, new zzja());
        zzhjVar.zze(3, zzD());
        zzhjVar.zze(5, zzjk.zza());
        zzhjVar.zze(6, new zzje(zzD()));
        zzhjVar.zze(7, new zzjg());
        zzhjVar.zze(8, new zzjm(zzD()));
        zzhjVar.zze(9, new zzjh(zzD()));
        zzhjVar.zze(10, new zzjf(zzD()));
        return new zzgx(zzE().zzd(), zzhjVar, zzjdVar, zzgr.zza());
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final Object zzb(String str, jf3 jf3Var) {
        zztw zztwVarZzf = zztx.zzf();
        zztwVarZzf.zze(str);
        return zztwVarZzf.zzk();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4 A[Catch: Exception -> 0x0039, PHI: r10 r11
      0x00b4: PHI (r10v10 ??) = (r10v24 ??), (r10v25 ??), (r10v26 ??) binds: [B:38:0x00a6, B:40:0x00b2, B:25:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r11v8 ??) = (r11v20 ??), (r11v21 ??), (r11v22 ??) binds: [B:38:0x00a6, B:40:0x00b2, B:25:0x004b] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {Exception -> 0x0039, blocks: (B:16:0x0034, B:45:0x0106, B:23:0x0046, B:43:0x00c6, B:41:0x00b4), top: B:53:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6 A[Catch: Exception -> 0x0039, PHI: r10 r11
      0x00c6: PHI (r10v11 ??) = (r10v22 ??), (r10v23 ??) binds: [B:42:0x00c4, B:23:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r11v9 ??) = (r11v18 ??), (r11v19 ??) binds: [B:42:0x00c4, B:23:0x0046] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0039, blocks: (B:16:0x0034, B:45:0x0106, B:23:0x0046, B:43:0x00c6, B:41:0x00b4), top: B:53:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0104, code lost:
    
        if (r12 != r8) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.recaptcha.internal.zzoh, com.google.android.recaptcha.internal.zztw] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.google.android.recaptcha.internal.zzkg] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [com.google.android.recaptcha.internal.zzkg] */
    /* JADX WARN: Type inference failed for: r11v8, types: [com.google.android.recaptcha.internal.zzkg] */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.google.android.recaptcha.internal.zzkg] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.google.android.recaptcha.internal.zzoh, com.google.android.recaptcha.internal.zzve] */
    /* JADX WARN: Type inference failed for: r9v0 */
    @Override // com.google.android.recaptcha.internal.zzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzd(java.lang.String r11, defpackage.jf3 r12) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzkg.zzd(java.lang.String, jf3):java.lang.Object");
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final Object zze(zzbr zzbrVar, jf3 jf3Var) {
        if (rg6.d(zzbrVar.zza(), zzbo.zzb)) {
            zzfm zzfmVar = this.zzp;
            if (zzfmVar != null) {
                zzfmVar.zzb(zzbrVar);
            }
            this.zzp = null;
        }
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        if (zzJ(r6, r0) != r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        if (r5.zzc(r6, r0) == r1) goto L29;
     */
    @Override // com.google.android.recaptcha.internal.zzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzf(com.google.android.recaptcha.internal.zztn r6, defpackage.jf3 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.google.android.recaptcha.internal.zzjv
            if (r0 == 0) goto L13
            r0 = r7
            com.google.android.recaptcha.internal.zzjv r0 = (com.google.android.recaptcha.internal.zzjv) r0
            int r1 = r0.zzc
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzc = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzjv r0 = new com.google.android.recaptcha.internal.zzjv
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.zza
            int r1 = r0.zzc
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L33
            if (r1 == r4) goto L2f
            if (r1 != r3) goto L29
            defpackage.mwc.g(r7)
            goto L61
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r5)
            return r2
        L2f:
            defpackage.mwc.g(r7)
            goto L71
        L33:
            defpackage.mwc.g(r7)
            boolean r7 = r6.zzV()
            zh3 r1 = defpackage.zh3.a
            if (r7 == 0) goto L64
            boolean r7 = r6.zzT()
            if (r7 == 0) goto L64
            boolean r7 = r6.zzS()
            if (r7 != 0) goto L4b
            goto L64
        L4b:
            r5.zze = r6
            com.google.android.recaptcha.internal.zzfj r6 = r5.zzG()
            com.google.android.recaptcha.internal.zzfi r6 = r6.zza()
            java.lang.String r6 = r6.zzd()
            r0.zzc = r3
            java.lang.Object r5 = r5.zzJ(r6, r0)
            if (r5 == r1) goto L70
        L61:
            iic r5 = defpackage.iic.a
            return r5
        L64:
            com.google.android.recaptcha.internal.zzcs r5 = r5.zzf
            com.google.android.recaptcha.internal.zzkk r6 = com.google.android.recaptcha.internal.zzkk.zzd
            r0.zzc = r4
            java.lang.Object r5 = r5.zzc(r6, r0)
            if (r5 != r1) goto L71
        L70:
            return r1
        L71:
            com.google.android.recaptcha.internal.zzbr r5 = new com.google.android.recaptcha.internal.zzbr
            com.google.android.recaptcha.internal.zzbp r6 = com.google.android.recaptcha.internal.zzbp.zzb
            com.google.android.recaptcha.internal.zzbo r7 = com.google.android.recaptcha.internal.zzbo.zzay
            r5.<init>(r6, r7, r2)
            ev9 r6 = new ev9
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzkg.zzf(com.google.android.recaptcha.internal.zztn, jf3):java.lang.Object");
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final Object zzg(String str, long j, Exception exc, jf3 jf3Var) {
        exc.getMessage();
        h13 h13Var = (h13) this.zzd.remove(str);
        if (h13Var != null) {
            ((i13) h13Var).g0(exc);
        }
        return iic.a;
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final Object zzh(Exception exc, jf3 jf3Var) {
        return ((exc instanceof TimeoutCancellationException) && this.zzh.zza() == null) ? new zzbr(zzbp.zzc, zzbo.zzH, null) : zzg.zza(exc, new zzbr(zzbp.zzb, zzbo.zzV, exc.getMessage()));
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final int zzk() {
        return 33;
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final int zzl() {
        return 32;
    }

    public final zzcs zzm() {
        return this.zzf;
    }

    public final zzjn zzq() {
        return this.zzh;
    }

    public final Object zzw(jf3 jf3Var) {
        return wye.g(zzE().zzb().t(), new zzki((zzkj) this.zzi.getValue(), zzD(), null), jf3Var);
    }

    public final Object zzx(jf3 jf3Var) {
        Object objG = wye.g(zzE().zzb().t(), new zzjp(this, null), jf3Var);
        return objG == zh3.a ? objG : iic.a;
    }
}
