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
final class zzm extends utb implements bb5 {
    int zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zztn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(zzp zzpVar, long j, zztn zztnVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzb = zzpVar;
        this.zzc = j;
        this.zzd = zztnVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        zzm zzmVar = new zzm(this.zzb, this.zzc, this.zzd, jf3Var);
        zzmVar.zze = obj;
        return zzmVar;
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzm) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws zzbr {
        zzfm zzfmVar;
        Object ev9Var;
        if (this.zza != 0) {
            zzfmVar = (zzfm) this.zze;
            mwc.g(obj);
        } else {
            mwc.g(obj);
            xh3 xh3Var = (xh3) this.zze;
            zzfi zzfiVarZza = zzp.zza(this.zzb).zza();
            zzfiVarZza.zzc(zzp.zza(this.zzb).zza().zzd());
            zzfm zzfmVarZzf = zzfiVarZza.zzf(30);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(wye.a(xh3Var, null, null, new zzl((zzf) it.next(), this.zzc, this.zzd, null), 3));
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
            zzfmVar = zzfmVarZzf;
        }
        List list = (List) obj;
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((gv9) it2.next()).a instanceof ev9)) {
                    zzfmVar.zza();
                    ev9Var = iic.a;
                }
            }
            zzbr zzbrVar = new zzbr(zzbp.zzb, zzbo.zzY, null);
            zzfmVar.zzb(zzbrVar);
            ev9Var = new ev9(zzbrVar);
        } else {
            zzbr zzbrVar2 = new zzbr(zzbp.zzb, zzbo.zzY, null);
            zzfmVar.zzb(zzbrVar2);
            ev9Var = new ev9(zzbrVar2);
        }
        return new gv9(ev9Var);
    }
}
