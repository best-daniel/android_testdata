package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.qq6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzav extends Landmark {
    public final Double X;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final int f;
    public final Double g;

    public zzav(String str, String str2, String str3, String str4, List list, int i, Double d, Double d2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = i;
        this.g = d;
        this.X = d2;
    }

    @Override // com.google.android.libraries.places.api.model.Landmark
    public final String a() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.Landmark
    public final String b() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.Landmark
    public final String c() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.Landmark
    public final String d() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.Landmark
    public final int e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Landmark)) {
            return false;
        }
        Landmark landmark = (Landmark) obj;
        String str = this.a;
        if (str == null) {
            if (landmark.d() != null) {
                return false;
            }
        } else if (!str.equals(landmark.d())) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null) {
            if (landmark.c() != null) {
                return false;
            }
        } else if (!str2.equals(landmark.c())) {
            return false;
        }
        String str3 = this.c;
        if (str3 == null) {
            if (landmark.a() != null) {
                return false;
            }
        } else if (!str3.equals(landmark.a())) {
            return false;
        }
        String str4 = this.d;
        if (str4 == null) {
            if (landmark.b() != null) {
                return false;
            }
        } else if (!str4.equals(landmark.b())) {
            return false;
        }
        List list = this.e;
        if (list == null) {
            if (landmark.j() != null) {
                return false;
            }
        } else if (!list.equals(landmark.j())) {
            return false;
        }
        int i = this.f;
        if (i == 0) {
            if (landmark.e() != 0) {
                return false;
            }
        } else if (!hh3.a(i, landmark.e())) {
            return false;
        }
        Double d = this.g;
        if (d == null) {
            if (landmark.f() != null) {
                return false;
            }
        } else if (!d.equals(landmark.f())) {
            return false;
        }
        Double d2 = this.X;
        if (d2 == null) {
            return landmark.g() == null;
        }
        return d2.equals(landmark.g());
    }

    @Override // com.google.android.libraries.places.api.model.Landmark
    public final Double f() {
        return this.g;
    }

    @Override // com.google.android.libraries.places.api.model.Landmark
    public final Double g() {
        return this.X;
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
        List list = this.e;
        int iHashCode5 = (iHashCode4 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        int i2 = this.f;
        int iB = (iHashCode5 ^ (i2 == 0 ? 0 : hh3.B(i2))) * 1000003;
        Double d = this.g;
        int iHashCode6 = (iB ^ (d == null ? 0 : d.hashCode())) * 1000003;
        Double d2 = this.X;
        return iHashCode6 ^ (d2 != null ? d2.hashCode() : 0);
    }

    @Override // com.google.android.libraries.places.api.model.Landmark
    public final List j() {
        return this.e;
    }

    public final String toString() {
        String str;
        String strValueOf = String.valueOf(this.e);
        switch (this.f) {
            case 1:
                str = "NEAR";
                break;
            case 2:
                str = "WITHIN";
                break;
            case 3:
                str = "BESIDE";
                break;
            case 4:
                str = "ACROSS_THE_ROAD";
                break;
            case 5:
                str = "DOWN_THE_ROAD";
                break;
            case 6:
                str = "AROUND_THE_CORNER";
                break;
            case 7:
                str = "BEHIND";
                break;
            default:
                str = "null";
                break;
        }
        String str2 = this.a;
        int length = String.valueOf(str2).length();
        String str3 = this.b;
        int length2 = String.valueOf(str3).length();
        String str4 = this.c;
        int length3 = String.valueOf(str4).length();
        String str5 = this.d;
        int length4 = String.valueOf(str5).length();
        int length5 = strValueOf.length();
        int length6 = str.length();
        Double d = this.g;
        int length7 = String.valueOf(d).length();
        Double d2 = this.X;
        StringBuilder sb = new StringBuilder(length + 27 + length2 + 14 + length3 + 26 + length4 + 8 + length5 + 22 + length6 + 29 + length7 + 23 + String.valueOf(d2).length() + 1);
        qq6.o(sb, "Landmark{resourceName=", str2, ", id=", str3);
        qq6.o(sb, ", displayName=", str4, ", displayNameLanguageCode=", str5);
        qq6.o(sb, ", types=", strValueOf, ", spatialRelationship=", str);
        sb.append(", straightLineDistanceMeters=");
        sb.append(d);
        sb.append(", travelDistanceMeters=");
        sb.append(d2);
        sb.append('}');
        return sb.toString();
    }
}
