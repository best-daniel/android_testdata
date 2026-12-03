package com.google.android.libraries.places.api.model;

import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzcb extends zzhx {
    public final String X;
    public final String Y;
    public final String Z;
    public final String a;
    public final zzcz b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String y1;
    public final LocalDate z1;

    public zzcb(String str, zzcz zzczVar, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, LocalDate localDate) {
        if (str == null) {
            s16.u("Null reviewPostResourceName");
            throw null;
        }
        this.a = str;
        this.b = zzczVar;
        this.c = num;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.X = str6;
        this.Y = str7;
        this.Z = str8;
        this.y1 = str9;
        this.z1 = localDate;
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final zzcz b() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final Integer c() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final String d() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final String e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzhx)) {
            return false;
        }
        zzhx zzhxVar = (zzhx) obj;
        if (!this.a.equals(zzhxVar.a())) {
            return false;
        }
        zzcz zzczVar = this.b;
        if (zzczVar == null) {
            if (zzhxVar.b() != null) {
                return false;
            }
        } else if (!zzczVar.equals(zzhxVar.b())) {
            return false;
        }
        Integer num = this.c;
        if (num == null) {
            if (zzhxVar.c() != null) {
                return false;
            }
        } else if (!num.equals(zzhxVar.c())) {
            return false;
        }
        String str = this.d;
        if (str == null) {
            if (zzhxVar.d() != null) {
                return false;
            }
        } else if (!str.equals(zzhxVar.d())) {
            return false;
        }
        String str2 = this.e;
        if (str2 == null) {
            if (zzhxVar.e() != null) {
                return false;
            }
        } else if (!str2.equals(zzhxVar.e())) {
            return false;
        }
        String str3 = this.f;
        if (str3 == null) {
            if (zzhxVar.f() != null) {
                return false;
            }
        } else if (!str3.equals(zzhxVar.f())) {
            return false;
        }
        String str4 = this.g;
        if (str4 == null) {
            if (zzhxVar.g() != null) {
                return false;
            }
        } else if (!str4.equals(zzhxVar.g())) {
            return false;
        }
        String str5 = this.X;
        if (str5 == null) {
            if (zzhxVar.j() != null) {
                return false;
            }
        } else if (!str5.equals(zzhxVar.j())) {
            return false;
        }
        String str6 = this.Y;
        if (str6 == null) {
            if (zzhxVar.k() != null) {
                return false;
            }
        } else if (!str6.equals(zzhxVar.k())) {
            return false;
        }
        String str7 = this.Z;
        if (str7 == null) {
            if (zzhxVar.l() != null) {
                return false;
            }
        } else if (!str7.equals(zzhxVar.l())) {
            return false;
        }
        String str8 = this.y1;
        if (str8 == null) {
            if (zzhxVar.m() != null) {
                return false;
            }
        } else if (!str8.equals(zzhxVar.m())) {
            return false;
        }
        LocalDate localDate = this.z1;
        if (localDate == null) {
            return zzhxVar.n() == null;
        }
        return localDate.equals(zzhxVar.n());
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final String f() {
        return this.f;
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final String g() {
        return this.g;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        zzcz zzczVar = this.b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (zzczVar == null ? 0 : zzczVar.hashCode())) * 1000003;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.d;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.g;
        int iHashCode7 = (iHashCode6 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.X;
        int iHashCode8 = (iHashCode7 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.Y;
        int iHashCode9 = (iHashCode8 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.Z;
        int iHashCode10 = (iHashCode9 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.y1;
        int iHashCode11 = (iHashCode10 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        LocalDate localDate = this.z1;
        return iHashCode11 ^ (localDate != null ? localDate.hashCode() : 0);
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final String j() {
        return this.X;
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final String k() {
        return this.Y;
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final String l() {
        return this.Z;
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final String m() {
        return this.y1;
    }

    @Override // com.google.android.libraries.places.api.model.zzhx
    public final LocalDate n() {
        return this.z1;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.b);
        String strValueOf2 = String.valueOf(this.z1);
        int length = strValueOf.length();
        Integer num = this.c;
        int length2 = String.valueOf(num).length();
        String str = this.d;
        int length3 = String.valueOf(str).length();
        String str2 = this.e;
        int length4 = String.valueOf(str2).length();
        String str3 = this.f;
        int length5 = String.valueOf(str3).length();
        String str4 = this.g;
        int length6 = String.valueOf(str4).length();
        String str5 = this.X;
        int length7 = String.valueOf(str5).length();
        String str6 = this.Y;
        int length8 = String.valueOf(str6).length();
        String str7 = this.Z;
        int length9 = String.valueOf(str7).length();
        String str8 = this.y1;
        int length10 = String.valueOf(str8).length();
        int length11 = strValueOf2.length();
        String str9 = this.a;
        StringBuilder sb = new StringBuilder(str9.length() + 43 + length + 9 + length2 + 7 + length3 + 19 + length4 + 15 + length5 + 27 + length6 + 17 + length7 + 29 + length8 + 16 + length9 + 17 + length10 + 12 + length11 + 1);
        qq6.o(sb, "ReviewPost{reviewPostResourceName=", str9, ", author=", strValueOf);
        sb.append(", rating=");
        sb.append(num);
        sb.append(", text=");
        sb.append(str);
        qq6.o(sb, ", textLanguageCode=", str2, ", originalText=", str3);
        qq6.o(sb, ", originalTextLanguageCode=", str4, ", lastUpdateTime=", str5);
        qq6.o(sb, ", lastUpdateTimeLanguageCode=", str6, ", googleMapsUrl=", str7);
        qq6.o(sb, ", flagContentUrl=", str8, ", visitDate=", strValueOf2);
        sb.append('}');
        return sb.toString();
    }
}
