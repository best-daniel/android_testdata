package com.google.android.libraries.places.api.model;

import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzco extends SpecialDay {
    public final LocalDate a;
    public final boolean b;

    public zzco(LocalDate localDate, boolean z) {
        if (localDate == null) {
            s16.u("Null date");
            throw null;
        }
        this.a = localDate;
        this.b = z;
    }

    @Override // com.google.android.libraries.places.api.model.SpecialDay
    public final LocalDate a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.SpecialDay
    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SpecialDay)) {
            return false;
        }
        SpecialDay specialDay = (SpecialDay) obj;
        return this.a.equals(specialDay.a()) && this.b == specialDay.b();
    }

    public final int hashCode() {
        return (true != this.b ? 1237 : 1231) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        boolean z = this.b;
        StringBuilder sb = new StringBuilder(length + 30 + String.valueOf(z).length() + 1);
        sb.append("SpecialDay{date=");
        sb.append(string);
        sb.append(", exceptional=");
        sb.append(z);
        sb.append('}');
        return sb.toString();
    }
}
