package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.internal.zzlw;
import com.google.android.recaptcha.internal.zzlx;
import defpackage.oq3;
import defpackage.qq6;
import defpackage.s16;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzlw<MessageType extends zzlx<MessageType, BuilderType>, BuilderType extends zzlw<MessageType, BuilderType>> implements zzpr {
    public static void zzd(Iterable iterable, List list) {
        byte[] bArr = zzov.zzb;
        iterable.getClass();
        if (iterable instanceof zzpe) {
            List listZza = ((zzpe) iterable).zza();
            zzpe zzpeVar = (zzpe) list;
            int size = list.size();
            for (Object obj : listZza) {
                if (obj == null) {
                    String strF = qq6.f(zzpeVar.size() - size, "Element at index ", " is null.");
                    int size2 = zzpeVar.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            s16.u(strF);
                            return;
                        }
                        zzpeVar.remove(size2);
                    }
                } else if (obj instanceof zzmn) {
                    zzpeVar.zzb();
                } else if (obj instanceof byte[]) {
                    byte[] bArr2 = (byte[]) obj;
                    zzmn.zzl(bArr2, 0, bArr2.length);
                    zzpeVar.zzb();
                } else {
                    zzpeVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzqb) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size3 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size3);
            } else if (list instanceof zzqd) {
                ((zzqd) list).zzf(list.size() + size3);
            }
        }
        int size4 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    zze(list, size4);
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size5 = list2.size();
        for (int i = 0; i < size5; i++) {
            Object obj3 = list2.get(i);
            if (obj3 == null) {
                zze(list, size4);
            }
            list.add(obj3);
        }
    }

    private static void zze(List list, int i) {
        String strF = qq6.f(list.size() - i, "Element at index ", " is null.");
        int size = list.size();
        while (true) {
            size--;
            if (size < i) {
                throw new NullPointerException(strF);
            }
            list.remove(size);
        }
    }

    @Override // 
    public abstract zzlw zza();

    public abstract zzlw zzb(zzlx zzlxVar);

    @Override // com.google.android.recaptcha.internal.zzpr
    public final /* bridge */ /* synthetic */ zzpr zzc(zzps zzpsVar) {
        if (zzm().getClass().isInstance(zzpsVar)) {
            return zzb((zzlx) zzpsVar);
        }
        oq3.n("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
