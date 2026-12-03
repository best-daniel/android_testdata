package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import defpackage.crf;
import defpackage.nl9;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class LocalDate implements Parcelable, Comparable<LocalDate> {
    public static LocalDate e(int i, int i2, int i3) {
        zzfh zzfhVar = new zzfh(i, i2, i3);
        nl9 nl9VarA = nl9.a(1, 12);
        Integer numValueOf = Integer.valueOf(i2);
        crf.d("Month must not be out of range of 1 to 12, but was: %s.", i2, nl9VarA.b(numValueOf));
        nl9 nl9VarA2 = nl9.a(1, 31);
        Integer numValueOf2 = Integer.valueOf(i3);
        crf.d("Day must not be out of range of 1 to 31, but was: %s.", i3, nl9VarA2.b(numValueOf2));
        if (Arrays.asList(4, 6, 9, 11).contains(numValueOf)) {
            crf.e("%s is not a valid day for month %s.", i3, nl9.a(1, 30).b(numValueOf2), i2);
        }
        if (i2 == 2) {
            crf.g(nl9.a(1, Integer.valueOf(i % 4 == 0 ? 29 : 28)).b(numValueOf2), "%s is not a valid day for month %s in year %s.", numValueOf2, 2, Integer.valueOf(i));
        }
        return zzfhVar;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(LocalDate localDate) {
        int iB;
        int iB2;
        crf.l(localDate, "dateToCompare must not be null.");
        if (this == localDate) {
            return 0;
        }
        if (d() != localDate.d()) {
            iB = d();
            iB2 = localDate.d();
        } else if (c() != localDate.c()) {
            iB = c();
            iB2 = localDate.c();
        } else {
            iB = b();
            iB2 = localDate.b();
        }
        return iB - iB2;
    }

    public abstract int b();

    public abstract int c();

    public abstract int d();

    public final String toString() {
        String str = String.format(Locale.getDefault(), "%02d", Integer.valueOf(c()));
        String str2 = String.format(Locale.getDefault(), "%02d", Integer.valueOf(b()));
        Locale.getDefault();
        return d() + "-" + str + "-" + str2;
    }
}
