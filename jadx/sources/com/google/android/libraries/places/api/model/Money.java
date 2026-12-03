package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import defpackage.crf;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Money implements Parcelable {
    public static Money d(Long l, String str, Integer num) {
        if (str == null) {
            s16.u("Null currencyCode");
            return null;
        }
        long jLongValue = l.longValue();
        if (jLongValue > 0) {
            crf.h(num.intValue() >= 0, "Unit is positive and nano must be positive or zero, but was: %s.", num);
        } else if (jLongValue < 0) {
            crf.h(num.intValue() <= 0, "Unit is negative and nano must be negative or zero, but was: %s.", num);
        }
        return new zzfn(l, str, num);
    }

    public abstract String a();

    public abstract Integer b();

    public abstract Long c();
}
