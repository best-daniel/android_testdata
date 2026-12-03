package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class TimeOfWeek implements Parcelable {
    public static w a(DayOfWeek dayOfWeek, LocalTime localTime) {
        w wVar = new w();
        if (dayOfWeek == null) {
            s16.u("Null day");
            return null;
        }
        wVar.b = dayOfWeek;
        wVar.c = localTime;
        wVar.d = false;
        wVar.e = (byte) 1;
        return wVar;
    }

    public abstract LocalDate b();

    public abstract DayOfWeek c();

    public abstract LocalTime d();

    public abstract boolean e();
}
