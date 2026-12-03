package com.google.android.recaptcha.internal;

import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public enum zzsl implements zzop {
    UNKNOWN_API_TYPE(0),
    API_TYPE_GET_CLIENT(1),
    API_TYPE_FETCH_CLIENT(2),
    UNRECOGNIZED(-1);

    private final int zzf;

    zzsl(int i) {
        this.zzf = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(zza());
    }

    @Override // com.google.android.recaptcha.internal.zzop
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzf;
        }
        oq3.n("Can't get the number of an unknown enum value.");
        return 0;
    }
}
