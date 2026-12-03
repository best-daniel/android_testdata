package com.google.android.libraries.places.api.model;

import android.text.TextUtils;
import defpackage.b66;
import defpackage.crf;
import defpackage.s16;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public final OpeningHours a() {
        C$AutoValue_OpeningHours c$AutoValue_OpeningHours = (C$AutoValue_OpeningHours) b();
        List list = c$AutoValue_OpeningHours.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            crf.c("WeekdayText must not contain null or empty values.", !TextUtils.isEmpty((String) it.next()));
        }
        b66 b66VarQ = b66.q(c$AutoValue_OpeningHours.b);
        m mVar = (m) this;
        if (b66VarQ == null) {
            s16.u("Null periods");
            return null;
        }
        mVar.b = b66VarQ;
        b66 b66VarQ2 = b66.q(list);
        m mVar2 = (m) this;
        if (b66VarQ2 == null) {
            s16.u("Null weekdayText");
            return null;
        }
        mVar2.d = b66VarQ2;
        b66 b66VarQ3 = b66.q(c$AutoValue_OpeningHours.c);
        if (b66VarQ3 != null) {
            mVar2.c = b66VarQ3;
            return b();
        }
        s16.u("Null specialDays");
        return null;
    }

    public abstract OpeningHours b();
}
