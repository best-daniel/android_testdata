package com.google.android.recaptcha.internal;

import defpackage.cn4;
import defpackage.gv9;
import defpackage.jf3;
import defpackage.kq7;
import defpackage.kv2;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.qkf;
import defpackage.x21;
import defpackage.zh3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzad extends zzf {
    private final List zza;
    private zzmn zzb;
    private final Map zzc;

    public /* synthetic */ zzad(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = kv2.n(new zzal(), new zzx(), new zzu(), new zzv(), new zzap(null, null, 3, null));
        this.zzc = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zztx zzq(String str) {
        Map linkedHashMap;
        List<zzak> list = (List) this.zzc.remove(str);
        if (list != null) {
            int iD = kq7.d(kv2.d(list, 10));
            if (iD < 16) {
                iD = 16;
            }
            linkedHashMap = new LinkedHashMap(iD);
            for (zzak zzakVar : list) {
                linkedHashMap.put(Integer.valueOf(zzakVar.zzb()), zzakVar);
            }
        } else {
            linkedHashMap = cn4.a;
        }
        zzuo zzuoVarZzs = zzs(linkedHashMap, str);
        zztw zztwVarZzf = zztx.zzf();
        zztwVarZzf.zze(str);
        zztq zztqVarZzf = zztr.zzf();
        byte[] bArrZzd = zzuoVarZzs.zzd();
        zztqVarZzf.zze(zzlq.zzh().zzi(bArrZzd, 0, bArrZzd.length));
        zztwVarZzf.zzq(zztqVarZzf);
        return (zztx) zztwVarZzf.zzk();
    }

    private final zzum zzr(zzak zzakVar) {
        zzmn zzmnVar;
        zzuk zzukVarZzf = zzum.zzf();
        zzukVarZzf.zzq(3);
        if (zzakVar instanceof zzaf) {
            zzux zzuxVarZza = ((zzaf) zzakVar).zza();
            zzmn zzmnVar2 = this.zzb;
            zzmnVar = zzmnVar2 != null ? zzmnVar2 : null;
            byte[] bArrZzd = zzuxVarZza.zzd();
            zzukVarZzf.zzf(zzcw.zza(zzlq.zzh().zzi(bArrZzd, 0, bArrZzd.length), zzmnVar));
        } else {
            if (!(zzakVar instanceof zzae)) {
                x21.d();
                return null;
            }
            zzut zzutVarZza = ((zzae) zzakVar).zza();
            zzmn zzmnVar3 = this.zzb;
            zzmnVar = zzmnVar3 != null ? zzmnVar3 : null;
            byte[] bArrZzd2 = zzutVarZza.zzd();
            zzukVarZzf.zze(zzcw.zza(zzlq.zzh().zzi(bArrZzd2, 0, bArrZzd2.length), zzmnVar));
        }
        return (zzum) zzukVarZzf.zzk();
    }

    private final zzuo zzs(Map map, String str) {
        zzun zzunVarZzf = zzuo.zzf();
        zzunVarZzf.zzq(str);
        List list = this.zza;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((zzai) obj).zzf()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            zzai zzaiVar = (zzai) obj2;
            if (!map.containsKey(Integer.valueOf(zzaiVar.zza()))) {
                int iZza = zzaiVar.zza();
                zzus zzusVarZzf = zzut.zzf();
                zzusVarZzf.zzf(iZza);
                zzusVarZzf.zzr(13);
                zzusVarZzf.zzq(27);
                zzunVarZzf.zzf(zzr(new zzae(iZza, (zzut) zzusVarZzf.zzk())));
            }
        }
        Collection collectionValues = map.values();
        ArrayList arrayList2 = new ArrayList(kv2.d(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList2.add(zzr((zzak) it.next()));
        }
        zzunVarZzf.zze(arrayList2);
        return (zzuo) zzunVarZzf.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final Object zzb(String str, jf3 jf3Var) {
        return zzq(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.internal.zzf
    public final Object zzd(String str, jf3 jf3Var) {
        zzy zzyVar;
        if (jf3Var instanceof zzy) {
            zzyVar = (zzy) jf3Var;
            int i = zzyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzyVar = new zzy(this, jf3Var);
            }
        } else {
            zzyVar = new zzy(this, jf3Var);
        }
        Object objD = zzyVar.zza;
        int i2 = zzyVar.zzc;
        if (i2 == 0) {
            mwc.g(objD);
            zzaa zzaaVar = new zzaa(this, str, null);
            zzyVar.zzc = 1;
            objD = qkf.d(zzaaVar, zzyVar);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objD);
        }
        return ((gv9) objD).a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.internal.zzf
    public final Object zzf(zztn zztnVar, jf3 jf3Var) {
        zzab zzabVar;
        if (jf3Var instanceof zzab) {
            zzabVar = (zzab) jf3Var;
            int i = zzabVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzabVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzabVar = new zzab(this, jf3Var);
            }
        } else {
            zzabVar = new zzab(this, jf3Var);
        }
        Object objD = zzabVar.zza;
        int i2 = zzabVar.zzc;
        if (i2 == 0) {
            mwc.g(objD);
            zzac zzacVar = new zzac(zztnVar, this, null);
            zzabVar.zzc = 1;
            objD = qkf.d(zzacVar, zzabVar);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objD);
        }
        return ((gv9) objD).a;
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final void zzi(zzug zzugVar) {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zzai) it.next()).zze(zzugVar);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final int zzk() {
        return 35;
    }

    @Override // com.google.android.recaptcha.internal.zzf
    public final int zzl() {
        return 34;
    }

    public final Map zzo() {
        return this.zzc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzad() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
