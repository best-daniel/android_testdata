package com.google.android.recaptcha.internal;

import defpackage.oq3;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzkr extends zzkv implements Serializable {
    final int zza;
    private final Queue zzb;

    private zzkr(int i) {
        if (i < 0) {
            oq3.n(zzko.zza("maxSize (%s) must >= 0", Integer.valueOf(i)));
            throw null;
        }
        this.zzb = new ArrayDeque(i);
        this.zza = i;
    }

    public static zzkr zza(int i) {
        return new zzkr(i);
    }

    @Override // com.google.android.recaptcha.internal.zzkt, java.util.Collection, java.util.Queue
    public final boolean add(Object obj) {
        obj.getClass();
        if (this.zza == 0) {
            return true;
        }
        if (size() == this.zza) {
            this.zzb.remove();
        }
        this.zzb.add(obj);
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzkt, java.util.Collection
    public final boolean addAll(Collection collection) {
        int size = collection.size();
        if (size < this.zza) {
            return zzky.zza(this, collection.iterator());
        }
        clear();
        int i = size - this.zza;
        zzkl.zzb(i >= 0, "number to skip cannot be negative");
        return zzky.zza(this, new zzkx(collection, i).iterator());
    }

    @Override // com.google.android.recaptcha.internal.zzkv, java.util.Queue
    public final boolean offer(Object obj) {
        add(obj);
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzkt, com.google.android.recaptcha.internal.zzku
    public final /* synthetic */ Object zzb() {
        return this.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzkv, com.google.android.recaptcha.internal.zzkt
    public final /* synthetic */ Collection zzc() {
        return this.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzkv
    public final Queue zzd() {
        return this.zzb;
    }
}
