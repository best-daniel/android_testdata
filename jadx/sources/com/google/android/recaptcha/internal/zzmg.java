package com.google.android.recaptcha.internal;

import defpackage.g8a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzmg extends zzmh {
    final /* synthetic */ zzmn zza;
    private int zzb = 0;
    private final int zzc;

    public zzmg(zzmn zzmnVar) {
        this.zza = zzmnVar;
        this.zzc = zzmnVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final byte zza() {
        int i = this.zzb;
        if (i < this.zzc) {
            this.zzb = i + 1;
            return this.zza.zzb(i);
        }
        g8a.t();
        return (byte) 0;
    }
}
