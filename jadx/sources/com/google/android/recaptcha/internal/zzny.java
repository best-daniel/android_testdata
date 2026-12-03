package com.google.android.recaptcha.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzny {
    static final zzny zza = new zzny(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private final Map zzd;

    public zzny() {
        this.zzd = new HashMap();
    }

    public final zzom zza(zzps zzpsVar, int i) {
        return (zzom) this.zzd.get(new zznx(zzpsVar, i));
    }

    public zzny(boolean z) {
        this.zzd = Collections.EMPTY_MAP;
    }
}
