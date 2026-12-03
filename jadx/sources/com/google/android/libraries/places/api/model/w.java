package com.google.android.libraries.places.api.model;

import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class w {
    public LocalDate a;
    public DayOfWeek b;
    public LocalTime c;
    public boolean d;
    public byte e;

    public final TimeOfWeek a() {
        DayOfWeek dayOfWeek;
        LocalTime localTime;
        if (this.e == 1 && (dayOfWeek = this.b) != null && (localTime = this.c) != null) {
            return new zzhf(this.a, dayOfWeek, localTime, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" day");
        }
        if (this.c == null) {
            sb.append(" time");
        }
        if (this.e == 0) {
            sb.append(" truncated");
        }
        oq3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
