package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzi extends Area {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;

    public zzi(String str, String str2, String str3, String str4, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
    }

    @Override // com.google.android.libraries.places.api.model.Area
    public final int a() {
        return this.e;
    }

    @Override // com.google.android.libraries.places.api.model.Area
    public final String b() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.Area
    public final String c() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.Area
    public final String d() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.Area
    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Area)) {
            return false;
        }
        Area area = (Area) obj;
        String str = this.a;
        if (str == null) {
            if (area.e() != null) {
                return false;
            }
        } else if (!str.equals(area.e())) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null) {
            if (area.d() != null) {
                return false;
            }
        } else if (!str2.equals(area.d())) {
            return false;
        }
        String str3 = this.c;
        if (str3 == null) {
            if (area.b() != null) {
                return false;
            }
        } else if (!str3.equals(area.b())) {
            return false;
        }
        String str4 = this.d;
        if (str4 == null) {
            if (area.c() != null) {
                return false;
            }
        } else if (!str4.equals(area.c())) {
            return false;
        }
        int i = this.e;
        if (i == 0) {
            return area.a() == 0;
        }
        return hh3.a(i, area.a());
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode ^ 1000003;
        String str3 = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        int i2 = this.e;
        return iHashCode4 ^ (i2 != 0 ? hh3.B(i2) : 0);
    }

    public final String toString() {
        String str;
        int i = this.e;
        if (i == 1) {
            str = "CONTAINMENT_UNSPECIFIED";
        } else if (i == 2) {
            str = "WITHIN";
        } else if (i != 3) {
            str = i != 4 ? "null" : "NEAR";
        } else {
            str = "OUTSKIRTS";
        }
        String str2 = this.a;
        int length = String.valueOf(str2).length();
        String str3 = this.b;
        int length2 = String.valueOf(str3).length();
        String str4 = this.c;
        int length3 = String.valueOf(str4).length();
        String str5 = this.d;
        StringBuilder sb = new StringBuilder(length + 23 + length2 + 14 + length3 + 26 + String.valueOf(str5).length() + 14 + str.length() + 1);
        qq6.o(sb, "Area{resourceName=", str2, ", id=", str3);
        qq6.o(sb, ", displayName=", str4, ", displayNameLanguageCode=", str5);
        return hh3.j(sb, ", containment=", str, '}');
    }
}
