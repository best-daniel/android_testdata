package com.google.android.recaptcha.internal;

import defpackage.jv2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhd {
    private final zzkr zza;

    public zzhd(int i) {
        this.zza = zzkr.zza(i);
    }

    public final List zwk() {
        return zza();
    }

    public final List zza() {
        return jv2.v0(this.zza);
    }

    public final boolean zzb(List list) {
        this.zza.add(list);
        return true;
    }

    public zzhd() {
        this(1);
    }
}
