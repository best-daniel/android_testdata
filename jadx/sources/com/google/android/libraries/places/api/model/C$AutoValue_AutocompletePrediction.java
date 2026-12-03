package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.qq6;
import defpackage.s16;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.libraries.places.api.model.$AutoValue_AutocompletePrediction, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class C$AutoValue_AutocompletePrediction extends AutocompletePrediction {
    public final List X;
    public final List Y;
    public final String a;
    public final Integer b;
    public final List c;
    public final String d;
    public final String e;
    public final String f;
    public final List g;

    public C$AutoValue_AutocompletePrediction(String str, Integer num, List list, String str2, String str3, String str4, List list2, List list3, List list4) {
        if (str == null) {
            s16.u("Null placeId");
            throw null;
        }
        this.a = str;
        this.b = num;
        if (list == null) {
            s16.u("Null types");
            throw null;
        }
        this.c = list;
        if (str2 == null) {
            s16.u("Null fullText");
            throw null;
        }
        this.d = str2;
        if (str3 == null) {
            s16.u("Null primaryText");
            throw null;
        }
        this.e = str3;
        if (str4 == null) {
            s16.u("Null secondaryText");
            throw null;
        }
        this.f = str4;
        if (list2 == null) {
            s16.u("Null fullTextMatchedSubstrings");
            throw null;
        }
        this.g = list2;
        if (list3 == null) {
            s16.u("Null primaryTextMatchedSubstrings");
            throw null;
        }
        this.X = list3;
        if (list4 != null) {
            this.Y = list4;
        } else {
            s16.u("Null secondaryTextMatchedSubstrings");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public final Integer a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public final String b() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public final List c() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public final String d() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public final String e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AutocompletePrediction)) {
            return false;
        }
        AutocompletePrediction autocompletePrediction = (AutocompletePrediction) obj;
        if (!this.a.equals(autocompletePrediction.b())) {
            return false;
        }
        Integer num = this.b;
        if (num == null) {
            if (autocompletePrediction.a() != null) {
                return false;
            }
        } else if (!num.equals(autocompletePrediction.a())) {
            return false;
        }
        return this.c.equals(autocompletePrediction.c()) && this.d.equals(autocompletePrediction.d()) && this.e.equals(autocompletePrediction.e()) && this.f.equals(autocompletePrediction.f()) && this.g.equals(autocompletePrediction.g()) && this.X.equals(autocompletePrediction.j()) && this.Y.equals(autocompletePrediction.k());
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public final String f() {
        return this.f;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public final List g() {
        return this.g;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        Integer num = this.b;
        return this.Y.hashCode() ^ (((((((((((((((iHashCode * 1000003) ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.X.hashCode()) * 1000003);
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public final List j() {
        return this.X;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public final List k() {
        return this.Y;
    }

    public final String toString() {
        String string = this.c.toString();
        String string2 = this.g.toString();
        String string3 = this.X.toString();
        String string4 = this.Y.toString();
        Integer num = this.b;
        int length = String.valueOf(num).length();
        int length2 = string.length();
        int length3 = string2.length();
        int length4 = string3.length();
        int length5 = string4.length();
        String str = this.a;
        int length6 = str.length() + 48 + length + 8 + length2 + 11;
        String str2 = this.d;
        int length7 = str2.length() + length6 + 14;
        String str3 = this.e;
        int length8 = str3.length() + length7 + 16;
        String str4 = this.f;
        StringBuilder sb = new StringBuilder(str4.length() + length8 + 28 + length3 + 31 + length4 + 33 + length5 + 1);
        sb.append("AutocompletePrediction{placeId=");
        sb.append(str);
        sb.append(", distanceMeters=");
        sb.append(num);
        qq6.o(sb, ", types=", string, ", fullText=", str2);
        qq6.o(sb, ", primaryText=", str3, ", secondaryText=", str4);
        qq6.o(sb, ", fullTextMatchedSubstrings=", string2, ", primaryTextMatchedSubstrings=", string3);
        return hh3.j(sb, ", secondaryTextMatchedSubstrings=", string4, '}');
    }
}
