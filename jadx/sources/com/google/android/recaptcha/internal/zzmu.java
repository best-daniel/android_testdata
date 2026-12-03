package com.google.android.recaptcha.internal;

import defpackage.oe9;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzmu extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public zzmu(long j, long j2, int i, Throwable th) {
        Locale locale = Locale.US;
        StringBuilder sbP = oe9.p(j, "Pos: ", ", limit: ");
        sbP.append(j2);
        sbP.append(", len: ");
        sbP.append(i);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbP.toString()), th);
    }

    public zzmu() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public zzmu(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
