package com.google.android.libraries.places.api.model;

import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbn extends Period {
    public final TimeOfWeek a;
    public final TimeOfWeek b;

    public zzbn(TimeOfWeek timeOfWeek, TimeOfWeek timeOfWeek2) {
        this.a = timeOfWeek;
        this.b = timeOfWeek2;
    }

    @Override // com.google.android.libraries.places.api.model.Period
    public final TimeOfWeek a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.Period
    public final TimeOfWeek b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Period)) {
            return false;
        }
        Period period = (Period) obj;
        TimeOfWeek timeOfWeek = this.a;
        if (timeOfWeek == null) {
            if (period.b() != null) {
                return false;
            }
        } else if (!timeOfWeek.equals(period.b())) {
            return false;
        }
        TimeOfWeek timeOfWeek2 = this.b;
        if (timeOfWeek2 == null) {
            return period.a() == null;
        }
        return timeOfWeek2.equals(period.a());
    }

    public final int hashCode() {
        TimeOfWeek timeOfWeek = this.a;
        int iHashCode = timeOfWeek == null ? 0 : timeOfWeek.hashCode();
        TimeOfWeek timeOfWeek2 = this.b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (timeOfWeek2 != null ? timeOfWeek2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 20 + strValueOf2.length() + 1);
        qq6.o(sb, "Period{open=", strValueOf, ", close=", strValueOf2);
        sb.append('}');
        return sb.toString();
    }
}
