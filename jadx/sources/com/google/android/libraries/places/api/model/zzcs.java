package com.google.android.libraries.places.api.model;

import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzcs extends TimeOfWeek {
    public final LocalDate a;
    public final DayOfWeek b;
    public final LocalTime c;
    public final boolean d;

    public zzcs(LocalDate localDate, DayOfWeek dayOfWeek, LocalTime localTime, boolean z) {
        this.a = localDate;
        if (dayOfWeek == null) {
            s16.u("Null day");
            throw null;
        }
        this.b = dayOfWeek;
        if (localTime == null) {
            s16.u("Null time");
            throw null;
        }
        this.c = localTime;
        this.d = z;
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek
    public final LocalDate b() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek
    public final DayOfWeek c() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek
    public final LocalTime d() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek
    public final boolean e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimeOfWeek)) {
            return false;
        }
        TimeOfWeek timeOfWeek = (TimeOfWeek) obj;
        LocalDate localDate = this.a;
        if (localDate == null) {
            if (timeOfWeek.b() != null) {
                return false;
            }
        } else if (!localDate.equals(timeOfWeek.b())) {
            return false;
        }
        return this.b.equals(timeOfWeek.c()) && this.c.equals(timeOfWeek.d()) && this.d == timeOfWeek.e();
    }

    public final int hashCode() {
        LocalDate localDate = this.a;
        return (true != this.d ? 1237 : 1231) ^ (((((((localDate == null ? 0 : localDate.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String string = this.b.toString();
        String string2 = this.c.toString();
        int length = strValueOf.length();
        int length2 = string.length();
        int length3 = string2.length();
        boolean z = this.d;
        StringBuilder sb = new StringBuilder(length + 22 + length2 + 7 + length3 + 12 + String.valueOf(z).length() + 1);
        qq6.o(sb, "TimeOfWeek{date=", strValueOf, ", day=", string);
        sb.append(", time=");
        sb.append(string2);
        sb.append(", truncated=");
        sb.append(z);
        sb.append('}');
        return sb.toString();
    }
}
