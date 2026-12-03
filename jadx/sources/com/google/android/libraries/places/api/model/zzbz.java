package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbz extends Review {
    public final String X;
    public final String Y;
    public final Uri Z;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Double f;
    public final AuthorAttribution g;
    public final LocalDate y1;
    public final Uri z1;

    public zzbz(String str, String str2, String str3, String str4, String str5, Double d, AuthorAttribution authorAttribution, String str6, String str7, Uri uri, LocalDate localDate, Uri uri2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = d;
        if (authorAttribution == null) {
            s16.u("Null authorAttribution");
            throw null;
        }
        this.g = authorAttribution;
        if (str6 == null) {
            s16.u("Null attribution");
            throw null;
        }
        this.X = str6;
        this.Y = str7;
        this.Z = uri;
        this.y1 = localDate;
        this.z1 = uri2;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final String b() {
        return this.X;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final AuthorAttribution c() {
        return this.g;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final Uri d() {
        return this.Z;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final Uri e() {
        return this.z1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Review)) {
            return false;
        }
        Review review = (Review) obj;
        String str = this.a;
        if (str == null) {
            if (review.l() != null) {
                return false;
            }
        } else if (!str.equals(review.l())) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null) {
            if (review.m() != null) {
                return false;
            }
        } else if (!str2.equals(review.m())) {
            return false;
        }
        String str3 = this.c;
        if (str3 == null) {
            if (review.n() != null) {
                return false;
            }
        } else if (!str3.equals(review.n())) {
            return false;
        }
        String str4 = this.d;
        if (str4 == null) {
            if (review.f() != null) {
                return false;
            }
        } else if (!str4.equals(review.f())) {
            return false;
        }
        String str5 = this.e;
        if (str5 == null) {
            if (review.g() != null) {
                return false;
            }
        } else if (!str5.equals(review.g())) {
            return false;
        }
        if (!this.f.equals(review.k()) || !this.g.equals(review.c()) || !this.X.equals(review.b())) {
            return false;
        }
        String str6 = this.Y;
        if (str6 == null) {
            if (review.j() != null) {
                return false;
            }
        } else if (!str6.equals(review.j())) {
            return false;
        }
        Uri uri = this.Z;
        if (uri == null) {
            if (review.d() != null) {
                return false;
            }
        } else if (!uri.equals(review.d())) {
            return false;
        }
        LocalDate localDate = this.y1;
        if (localDate == null) {
            if (review.o() != null) {
                return false;
            }
        } else if (!localDate.equals(review.o())) {
            return false;
        }
        Uri uri2 = this.z1;
        if (uri2 == null) {
            return review.e() == null;
        }
        return uri2.equals(review.e());
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final String f() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final String g() {
        return this.e;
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
        String str5 = this.e;
        int iHashCode5 = (((((((iHashCode4 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.X.hashCode()) * 1000003;
        String str6 = this.Y;
        int iHashCode6 = (iHashCode5 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        Uri uri = this.Z;
        int iHashCode7 = (iHashCode6 ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        LocalDate localDate = this.y1;
        int iHashCode8 = (iHashCode7 ^ (localDate == null ? 0 : localDate.hashCode())) * 1000003;
        Uri uri2 = this.z1;
        return iHashCode8 ^ (uri2 != null ? uri2.hashCode() : 0);
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final String j() {
        return this.Y;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final Double k() {
        return this.f;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final String l() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final String m() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final String n() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final LocalDate o() {
        return this.y1;
    }

    public final String toString() {
        String string = this.g.toString();
        String strValueOf = String.valueOf(this.Z);
        String strValueOf2 = String.valueOf(this.y1);
        String strValueOf3 = String.valueOf(this.z1);
        String str = this.a;
        int length = String.valueOf(str).length();
        String str2 = this.b;
        int length2 = String.valueOf(str2).length();
        String str3 = this.c;
        int length3 = String.valueOf(str3).length();
        String str4 = this.d;
        int length4 = String.valueOf(str4).length();
        String str5 = this.e;
        int length5 = String.valueOf(str5).length();
        Double d = this.f;
        int length6 = d.toString().length();
        int length7 = string.length();
        String str6 = this.Y;
        int length8 = String.valueOf(str6).length();
        int length9 = strValueOf.length();
        int length10 = strValueOf2.length();
        String str7 = this.X;
        StringBuilder sb = new StringBuilder(str7.length() + length + 45 + length2 + 19 + length3 + 15 + length4 + 27 + length5 + 9 + length6 + 20 + length7 + 14 + 14 + length8 + 17 + length9 + 12 + length10 + 16 + strValueOf3.length() + 1);
        qq6.o(sb, "Review{relativePublishTimeDescription=", str, ", text=", str2);
        qq6.o(sb, ", textLanguageCode=", str3, ", originalText=", str4);
        sb.append(", originalTextLanguageCode=");
        sb.append(str5);
        sb.append(", rating=");
        sb.append(d);
        qq6.o(sb, ", authorAttribution=", string, ", attribution=", str7);
        qq6.o(sb, ", publishTime=", str6, ", flagContentUri=", strValueOf);
        qq6.o(sb, ", visitDate=", strValueOf2, ", googleMapsUri=", strValueOf3);
        sb.append('}');
        return sb.toString();
    }
}
