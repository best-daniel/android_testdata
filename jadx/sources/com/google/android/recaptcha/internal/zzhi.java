package com.google.android.recaptcha.internal;

import defpackage.kv2;
import defpackage.omc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhi {
    private final Map zza = new LinkedHashMap();
    private final Set zzb = new LinkedHashSet();

    private final List zzh(List list) {
        ArrayList arrayList = new ArrayList(kv2.d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zza((zzvt) it.next()));
        }
        return arrayList;
    }

    public final Object zza(zzvt zzvtVar) throws zzcv {
        int iZzS = zzvtVar.zzS();
        int i = iZzS - 1;
        if (iZzS == 0) {
            throw null;
        }
        switch (i) {
            case 0:
                return this.zza.get(Integer.valueOf(zzvtVar.zzi()));
            case 1:
                return Boolean.valueOf(zzvtVar.zzQ());
            case 2:
                byte[] bArrZzo = zzvtVar.zzM().zzo();
                if (bArrZzo.length == 1) {
                    return Byte.valueOf(bArrZzo[0]);
                }
                omc.f(4, 6, null);
                return null;
            case 3:
                String strZzO = zzvtVar.zzO();
                if (strZzO.length() == 1) {
                    return Character.valueOf(strZzO.charAt(0));
                }
                omc.f(4, 6, null);
                return null;
            case 4:
                int iZzj = zzvtVar.zzj();
                if (iZzj >= -32768 && iZzj <= 32767) {
                    return Short.valueOf((short) iZzj);
                }
                omc.f(4, 6, null);
                return null;
            case 5:
                return Integer.valueOf(zzvtVar.zzk());
            case 6:
            case 8:
                omc.f(4, 6, null);
                return null;
            case 7:
                return Long.valueOf(zzvtVar.zzl());
            case 9:
                return Float.valueOf(zzvtVar.zzg());
            case 10:
                return Double.valueOf(zzvtVar.zzf());
            case 11:
                return zzvtVar.zzP();
            default:
                omc.f(4, 5, null);
            case 12:
                return null;
        }
    }

    public final Object zzb(int i) {
        return this.zza.remove(Integer.valueOf(i));
    }

    public final void zzc() {
        this.zza.clear();
    }

    public final void zzd(int i, Object obj) {
        zze(173, obj);
        this.zzb.add(173);
    }

    public final void zze(int i, Object obj) {
        this.zza.put(Integer.valueOf(i), obj);
    }

    public final Class[] zzf(List list) {
        List listZzh = zzh(list);
        ArrayList arrayList = new ArrayList(kv2.d(listZzh, 10));
        Iterator it = listZzh.iterator();
        while (it.hasNext()) {
            arrayList.add(zzhg.zza(it.next()));
        }
        return (Class[]) arrayList.toArray(new Class[0]);
    }

    public final Object[] zzg(List list) {
        return zzh(list).toArray(new Object[0]);
    }
}
