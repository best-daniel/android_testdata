package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.qq6;
import defpackage.s16;
import java.time.Instant;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.libraries.places.api.model.$AutoValue_OpeningHours, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class C$AutoValue_OpeningHours extends OpeningHours {
    public final OpeningHours.HoursType a;
    public final List b;
    public final List c;
    public final List d;
    public final Boolean e;
    public final Instant f;
    public final Instant g;

    public C$AutoValue_OpeningHours(OpeningHours.HoursType hoursType, List list, List list2, List list3, Boolean bool, Instant instant, Instant instant2) {
        this.a = hoursType;
        if (list == null) {
            s16.u("Null periods");
            throw null;
        }
        this.b = list;
        if (list2 == null) {
            s16.u("Null specialDays");
            throw null;
        }
        this.c = list2;
        if (list3 == null) {
            s16.u("Null weekdayText");
            throw null;
        }
        this.d = list3;
        this.e = bool;
        this.f = instant;
        this.g = instant2;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours
    public final OpeningHours.HoursType a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours
    public final List b() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours
    public final List c() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours
    public final List d() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours
    public final Boolean e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OpeningHours)) {
            return false;
        }
        OpeningHours openingHours = (OpeningHours) obj;
        OpeningHours.HoursType hoursType = this.a;
        if (hoursType == null) {
            if (openingHours.a() != null) {
                return false;
            }
        } else if (!hoursType.equals(openingHours.a())) {
            return false;
        }
        if (!this.b.equals(openingHours.b()) || !this.c.equals(openingHours.c()) || !this.d.equals(openingHours.d())) {
            return false;
        }
        Boolean bool = this.e;
        if (bool == null) {
            if (openingHours.e() != null) {
                return false;
            }
        } else if (!bool.equals(openingHours.e())) {
            return false;
        }
        Instant instant = this.f;
        if (instant == null) {
            if (openingHours.f() != null) {
                return false;
            }
        } else if (!instant.equals(openingHours.f())) {
            return false;
        }
        Instant instant2 = this.g;
        if (instant2 == null) {
            return openingHours.g() == null;
        }
        return instant2.equals(openingHours.g());
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours
    public final Instant f() {
        return this.f;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours
    public final Instant g() {
        return this.g;
    }

    public final int hashCode() {
        OpeningHours.HoursType hoursType = this.a;
        int iHashCode = (((((((hoursType == null ? 0 : hoursType.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
        Boolean bool = this.e;
        int iHashCode2 = ((iHashCode * 1000003) ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        Instant instant = this.f;
        int iHashCode3 = (iHashCode2 ^ (instant == null ? 0 : instant.hashCode())) * 1000003;
        Instant instant2 = this.g;
        return iHashCode3 ^ (instant2 != null ? instant2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String string = this.b.toString();
        String string2 = this.c.toString();
        String string3 = this.d.toString();
        String strValueOf2 = String.valueOf(this.f);
        String strValueOf3 = String.valueOf(this.g);
        int length = strValueOf.length();
        int length2 = string.length();
        int length3 = string2.length();
        int length4 = string3.length();
        Boolean bool = this.e;
        int length5 = String.valueOf(bool).length();
        StringBuilder sb = new StringBuilder(length + 33 + length2 + 14 + length3 + 14 + length4 + 10 + length5 + 11 + strValueOf2.length() + 12 + strValueOf3.length() + 1);
        qq6.o(sb, "OpeningHours{hoursType=", strValueOf, ", periods=", string);
        qq6.o(sb, ", specialDays=", string2, ", weekdayText=", string3);
        sb.append(", openNow=");
        sb.append(bool);
        sb.append(", nextOpen=");
        sb.append(strValueOf2);
        return hh3.j(sb, ", nextClose=", strValueOf3, '}');
    }
}
