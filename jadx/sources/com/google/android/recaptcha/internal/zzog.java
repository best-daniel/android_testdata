package com.google.android.recaptcha.internal;

import defpackage.lb8;
import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzog implements zzpq {
    private static final zzog zza = new zzog();

    private zzog() {
    }

    public static zzog zza() {
        return zza;
    }

    @Override // com.google.android.recaptcha.internal.zzpq
    public final zzpp zzb(Class cls) {
        if (!zzon.class.isAssignableFrom(cls)) {
            oq3.n("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (zzpp) zzon.zzu(cls.asSubclass(zzon.class)).zzh(3, null, null);
        } catch (Exception e) {
            lb8.p("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpq
    public final boolean zzc(Class cls) {
        return zzon.class.isAssignableFrom(cls);
    }
}
