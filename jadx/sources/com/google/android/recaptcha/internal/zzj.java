package com.google.android.recaptcha.internal;

import defpackage.bb5;
import defpackage.ev9;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.utb;
import defpackage.wx3;
import defpackage.wye;
import defpackage.xh3;
import defpackage.xse;
import defpackage.zh3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzj extends utb implements bb5 {
    int zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzj(zzp zzpVar, String str, long j, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzpVar;
        this.zzc = str;
        this.zzd = j;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        zzj zzjVar = new zzj(this.zzb, this.zzc, this.zzd, jf3Var);
        zzjVar.zze = obj;
        return zzjVar;
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzj) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws zzbr {
        zzfm zzfmVarZzf;
        if (this.zza != 0) {
            zzfmVarZzf = (zzfm) this.zze;
            mwc.g(obj);
        } else {
            mwc.g(obj);
            xh3 xh3Var = (xh3) this.zze;
            zzfi zzfiVarZza = zzp.zza(this.zzb).zza();
            zzfiVarZza.zzc(this.zzc);
            zzfmVarZzf = zzfiVarZza.zzf(31);
            ArrayList arrayList = new ArrayList();
            for (zzf zzfVar : this.zzb.zzd()) {
                if (zzfVar.zzj()) {
                    arrayList.add(wye.a(xh3Var, null, null, new zzi(zzfVar, this.zzc, this.zzd, null), 3));
                }
            }
            wx3[] wx3VarArr = (wx3[]) arrayList.toArray(new wx3[0]);
            wx3[] wx3VarArr2 = (wx3[]) Arrays.copyOf(wx3VarArr, wx3VarArr.length);
            this.zze = zzfmVarZzf;
            this.zza = 1;
            obj = xse.d(wx3VarArr2, this);
            zh3 zh3Var = zh3.a;
            if (obj == zh3Var) {
                return zh3Var;
            }
        }
        String str = this.zzc;
        zztw zztwVarZzf = zztx.zzf();
        zztwVarZzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((gv9) it.next()).a;
            if (!(obj2 instanceof ev9)) {
                zztwVarZzf.zzh((zztx) obj2);
            }
        }
        zztx zztxVar = (zztx) zztwVarZzf.zzk();
        zzfmVarZzf.zza();
        return zztxVar;
    }
}
