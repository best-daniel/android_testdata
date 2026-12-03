package com.google.android.libraries.places.api.model;

import android.text.TextUtils;
import defpackage.b66;
import defpackage.crf;
import defpackage.dm3;
import defpackage.nl9;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public final Place a() {
        C$AutoValue_Place c$AutoValue_Place = (C$AutoValue_Place) b();
        List list = c$AutoValue_Place.e;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                crf.c("Attributions must not contain null or empty values.", !TextUtils.isEmpty((String) it.next()));
            }
        }
        Integer num = c$AutoValue_Place.P1;
        if (num != null) {
            crf.g(nl9.a(0, 4).b(num), "Price Level must not be out-of-range: %s to %s, but was: %s.", 0, 4, num);
        }
        Double d = c$AutoValue_Place.U1;
        if (d != null) {
            Double dValueOf = Double.valueOf(1.0d);
            Double dValueOf2 = Double.valueOf(5.0d);
            crf.g(nl9.a(dValueOf, dValueOf2).b(d), "Rating must not be out-of-range: %s to %s, but was: %s.", dValueOf, dValueOf2, d);
        }
        Integer num2 = c$AutoValue_Place.g2;
        if (num2 != null) {
            nl9 nl9Var = nl9.c;
            crf.h(new nl9(new dm3(0, 2), dm3.c).b(num2), "User Ratings Total must not be < 0, but was: %s.", num2);
        }
        if (list != null) {
            ((r) this).e = b66.q(list);
        }
        List list2 = c$AutoValue_Place.L1;
        if (list2 != null) {
            ((r) this).x = b66.q(list2);
        }
        List list3 = c$AutoValue_Place.N1;
        if (list3 != null) {
            ((r) this).z = b66.q(list3);
        }
        List list4 = c$AutoValue_Place.W1;
        if (list4 != null) {
            ((r) this).I = b66.q(list4);
        }
        List list5 = c$AutoValue_Place.M1;
        if (list5 != null) {
            ((r) this).y = b66.q(list5);
        }
        List list6 = c$AutoValue_Place.I2;
        if (list6 != null) {
            ((r) this).u0 = b66.q(list6);
        }
        return b();
    }

    public abstract Place b();
}
