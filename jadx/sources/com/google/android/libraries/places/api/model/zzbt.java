package com.google.android.libraries.places.api.model;

import defpackage.qq6;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbt extends PostalAddress {
    public final List X;
    public final List Y;
    public final String Z;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public zzbt(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, String str8) {
        if (str == null) {
            s16.u("Null regionCode");
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.X = list;
        this.Y = list2;
        this.Z = str8;
    }

    @Override // com.google.android.libraries.places.api.model.PostalAddress
    public final List a() {
        return this.X;
    }

    @Override // com.google.android.libraries.places.api.model.PostalAddress
    public final String b() {
        return this.e;
    }

    @Override // com.google.android.libraries.places.api.model.PostalAddress
    public final String c() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.PostalAddress
    public final String d() {
        return this.f;
    }

    @Override // com.google.android.libraries.places.api.model.PostalAddress
    public final String e() {
        return this.Z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PostalAddress)) {
            return false;
        }
        PostalAddress postalAddress = (PostalAddress) obj;
        if (!this.a.equals(postalAddress.j())) {
            return false;
        }
        String str = this.b;
        if (str == null) {
            if (postalAddress.c() != null) {
                return false;
            }
        } else if (!str.equals(postalAddress.c())) {
            return false;
        }
        String str2 = this.c;
        if (str2 == null) {
            if (postalAddress.f() != null) {
                return false;
            }
        } else if (!str2.equals(postalAddress.f())) {
            return false;
        }
        String str3 = this.d;
        if (str3 == null) {
            if (postalAddress.k() != null) {
                return false;
            }
        } else if (!str3.equals(postalAddress.k())) {
            return false;
        }
        String str4 = this.e;
        if (str4 == null) {
            if (postalAddress.b() != null) {
                return false;
            }
        } else if (!str4.equals(postalAddress.b())) {
            return false;
        }
        String str5 = this.f;
        if (str5 == null) {
            if (postalAddress.d() != null) {
                return false;
            }
        } else if (!str5.equals(postalAddress.d())) {
            return false;
        }
        String str6 = this.g;
        if (str6 == null) {
            if (postalAddress.l() != null) {
                return false;
            }
        } else if (!str6.equals(postalAddress.l())) {
            return false;
        }
        List list = this.X;
        if (list == null) {
            if (postalAddress.a() != null) {
                return false;
            }
        } else if (!list.equals(postalAddress.a())) {
            return false;
        }
        List list2 = this.Y;
        if (list2 == null) {
            if (postalAddress.g() != null) {
                return false;
            }
        } else if (!list2.equals(postalAddress.g())) {
            return false;
        }
        String str7 = this.Z;
        if (str7 == null) {
            return postalAddress.e() == null;
        }
        return str7.equals(postalAddress.e());
    }

    @Override // com.google.android.libraries.places.api.model.PostalAddress
    public final String f() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.PostalAddress
    public final List g() {
        return this.Y;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        String str = this.b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        List list = this.X;
        int iHashCode8 = (iHashCode7 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.Y;
        int iHashCode9 = (iHashCode8 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        String str7 = this.Z;
        return iHashCode9 ^ (str7 != null ? str7.hashCode() : 0);
    }

    @Override // com.google.android.libraries.places.api.model.PostalAddress
    public final String j() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.PostalAddress
    public final String k() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.PostalAddress
    public final String l() {
        return this.g;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.X);
        String strValueOf2 = String.valueOf(this.Y);
        String str = this.b;
        int length = String.valueOf(str).length();
        String str2 = this.c;
        int length2 = String.valueOf(str2).length();
        String str3 = this.d;
        int length3 = String.valueOf(str3).length();
        String str4 = this.e;
        int length4 = String.valueOf(str4).length();
        String str5 = this.f;
        int length5 = String.valueOf(str5).length();
        String str6 = this.g;
        int length6 = String.valueOf(str6).length();
        int length7 = strValueOf.length();
        int length8 = strValueOf2.length();
        String str7 = this.Z;
        int length9 = String.valueOf(str7).length();
        String str8 = this.a;
        StringBuilder sb = new StringBuilder(str8.length() + 40 + length + 13 + length2 + 14 + length3 + 21 + length4 + 11 + length5 + 14 + length6 + 15 + length7 + 13 + length8 + 15 + length9 + 1);
        qq6.o(sb, "PostalAddress{regionCode=", str8, ", languageCode=", str);
        qq6.o(sb, ", postalCode=", str2, ", sortingCode=", str3);
        qq6.o(sb, ", administrativeArea=", str4, ", locality=", str5);
        qq6.o(sb, ", sublocality=", str6, ", addressLines=", strValueOf);
        qq6.o(sb, ", recipients=", strValueOf2, ", organization=", str7);
        sb.append('}');
        return sb.toString();
    }
}
