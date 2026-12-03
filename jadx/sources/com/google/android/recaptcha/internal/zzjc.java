package com.google.android.recaptcha.internal;

import defpackage.bn4;
import defpackage.g8a;
import defpackage.jv2;
import defpackage.x40;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzjc {
    private List zza = bn4.a;

    public final long zza(long[] jArr) {
        Iterator it = jv2.e0(this.zza, x40.L(jArr)).iterator();
        if (!it.hasNext()) {
            g8a.r("Empty collection can't be reduced.");
            return 0L;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = Long.valueOf(((Number) it.next()).longValue() ^ ((Number) next).longValue());
        }
        return ((Number) next).longValue();
    }

    public final void zzb(long[] jArr) {
        this.zza = x40.L(jArr);
    }
}
