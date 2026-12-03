package com.google.android.recaptcha.internal;

import android.content.ContentValues;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jv2;
import defpackage.mwc;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzfs extends utb implements bb5 {
    final /* synthetic */ zzft zza;
    final /* synthetic */ zzvm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzft zzftVar, zzvm zzvmVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zza = zzftVar;
        this.zzb = zzvmVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzfs(this.zza, this.zzb, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        mwc.g(obj);
        zzvm zzvmVar = this.zzb;
        zzft zzftVar = this.zza;
        synchronized (zzfn.class) {
            try {
                if (zzftVar.zzc != null) {
                    byte[] bArrZzd = zzvmVar.zzd();
                    zzfh zzfhVar = new zzfh(zzlq.zzg().zzi(bArrZzd, 0, bArrZzd.length), System.currentTimeMillis(), 0);
                    zzfg zzfgVar = zzftVar.zzc;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("ss", zzfhVar.zzc());
                    contentValues.put("ts", Long.valueOf(zzfhVar.zzb()));
                    zzfgVar.getWritableDatabase().insert("ce", null, contentValues);
                    int iZzb = zzftVar.zzc.zzb() - 500;
                    if (iZzb > 0) {
                        zzftVar.zzc.zza(jv2.n0(zzftVar.zzc.zzd(), iZzb));
                    }
                    if (zzftVar.zzc.zzb() >= 20) {
                        zzftVar.zzh();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iic.a;
    }
}
