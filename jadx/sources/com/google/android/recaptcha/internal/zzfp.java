package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;
import java.util.Timer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzfp extends utb implements bb5 {
    final /* synthetic */ zzft zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfp(zzft zzftVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zza = zzftVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzfp(this.zza, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfp) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        mwc.g(obj);
        zzft zzftVar = this.zza;
        synchronized (zzfn.class) {
            try {
                zzfg zzfgVar = zzftVar.zzc;
                if (zzfgVar != null && zzfgVar.zzb() == 0) {
                    Timer timer = zzft.zza;
                    if (timer != null) {
                        timer.cancel();
                    }
                    zzft.zza = null;
                }
                zzftVar.zzh();
            } catch (Throwable th) {
                throw th;
            }
        }
        return iic.a;
    }
}
