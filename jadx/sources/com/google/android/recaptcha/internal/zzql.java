package com.google.android.recaptcha.internal;

import defpackage.oq3;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzql implements Iterator {
    final /* synthetic */ zzqo zza;
    private int zzb = -1;
    private boolean zzc;
    private Iterator zzd;

    private final Iterator zza() {
        Iterator it = this.zzd;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.zza.zzc.entrySet().iterator();
        this.zzd = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.zzb + 1;
        zzqo zzqoVar = this.zza;
        if (i >= zzqoVar.zzb) {
            return !zzqoVar.zzc.isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i = this.zzb + 1;
        this.zzb = i;
        zzqo zzqoVar = this.zza;
        return i < zzqoVar.zzb ? (zzqk) zzqoVar.zza[i] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            oq3.j("remove() was called before next()");
            return;
        }
        this.zzc = false;
        this.zza.zzo();
        int i = this.zzb;
        zzqo zzqoVar = this.zza;
        if (i >= zzqoVar.zzb) {
            zza().remove();
        } else {
            this.zzb = i - 1;
            zzqoVar.zzm(i);
        }
    }
}
