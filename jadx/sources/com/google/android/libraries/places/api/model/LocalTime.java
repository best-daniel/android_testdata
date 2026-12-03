package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import defpackage.crf;
import defpackage.nl9;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class LocalTime implements Parcelable, Comparable<LocalTime> {
    public static LocalTime c(int i, int i2) {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        try {
            if (b != 3) {
                StringBuilder sb = new StringBuilder();
                if ((b & 1) == 0) {
                    sb.append(" hours");
                }
                if ((b & 2) == 0) {
                    sb.append(" minutes");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
            zzfj zzfjVar = new zzfj(i, i2);
            int i3 = zzfjVar.a;
            crf.p("Hours must not be out-of-range: 0 to 23, but was: %s.", i3, nl9.a(0, 23).b(Integer.valueOf(i3)));
            int i4 = zzfjVar.b;
            crf.p("Minutes must not be out-of-range: 0 to 59, but was: %s.", i4, nl9.a(0, 59).b(Integer.valueOf(i4)));
            return zzfjVar;
        } catch (IllegalStateException e) {
            s16.t(e);
            return null;
        }
    }

    public abstract int a();

    public abstract int b();

    @Override // java.lang.Comparable
    public final int compareTo(LocalTime localTime) {
        int iA;
        int iA2;
        LocalTime localTime2 = localTime;
        crf.l(localTime2, "compare must not be null.");
        if (this == localTime2) {
            return 0;
        }
        if (a() == localTime2.a()) {
            iA = b();
            iA2 = localTime2.b();
        } else {
            iA = a();
            iA2 = localTime2.a();
        }
        return iA - iA2;
    }
}
