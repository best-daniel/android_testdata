package com.google.android.recaptcha.internal;

import defpackage.cf3;
import defpackage.ks4;
import defpackage.qkf;
import defpackage.ut3;
import defpackage.wye;
import defpackage.xh3;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbx implements zzcc {
    private final xh3 zza = qkf.b();
    private final xh3 zzb;
    private final xh3 zzc;
    private final xh3 zzd;

    public zzbx() {
        cf3 cf3VarA = qkf.a(new ks4(Executors.newSingleThreadExecutor()));
        wye.e(cf3VarA, null, null, new zzbw(null), 3);
        this.zzb = cf3VarA;
        this.zzc = qkf.a(ut3.c);
        cf3 cf3VarA2 = qkf.a(new ks4(Executors.newSingleThreadExecutor()));
        wye.e(cf3VarA2, null, null, new zzbv(null), 3);
        this.zzd = cf3VarA2;
        wye.e(qkf.a(new ks4(Executors.newSingleThreadExecutor())), null, null, new zzbu(null), 3);
    }

    @Override // com.google.android.recaptcha.internal.zzcc
    public final xh3 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcc
    public final xh3 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcc
    public final xh3 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcc
    public final xh3 zzd() {
        return this.zzb;
    }
}
