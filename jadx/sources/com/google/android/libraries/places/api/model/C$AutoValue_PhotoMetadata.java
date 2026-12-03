package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: renamed from: com.google.android.libraries.places.api.model.$AutoValue_PhotoMetadata, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class C$AutoValue_PhotoMetadata extends PhotoMetadata {
    public final Uri X;
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final AuthorAttributions f;
    public final Uri g;

    public C$AutoValue_PhotoMetadata(String str, int i, int i2, String str2, String str3, AuthorAttributions authorAttributions, Uri uri, Uri uri2) {
        if (str == null) {
            s16.u("Null attributions");
            throw null;
        }
        this.a = str;
        this.b = i;
        this.c = i2;
        if (str2 == null) {
            s16.u("Null photoReference");
            throw null;
        }
        this.d = str2;
        this.e = str3;
        this.f = authorAttributions;
        this.g = uri;
        this.X = uri2;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final AuthorAttributions b() {
        return this.f;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final Uri c() {
        return this.g;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final Uri d() {
        return this.X;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final int e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PhotoMetadata)) {
            return false;
        }
        PhotoMetadata photoMetadata = (PhotoMetadata) obj;
        if (!this.a.equals(photoMetadata.a()) || this.b != photoMetadata.e() || this.c != photoMetadata.f() || !this.d.equals(photoMetadata.g())) {
            return false;
        }
        String str = this.e;
        if (str == null) {
            if (photoMetadata.j() != null) {
                return false;
            }
        } else if (!str.equals(photoMetadata.j())) {
            return false;
        }
        AuthorAttributions authorAttributions = this.f;
        if (authorAttributions == null) {
            if (photoMetadata.b() != null) {
                return false;
            }
        } else if (!authorAttributions.equals(photoMetadata.b())) {
            return false;
        }
        Uri uri = this.g;
        if (uri == null) {
            if (photoMetadata.c() != null) {
                return false;
            }
        } else if (!uri.equals(photoMetadata.c())) {
            return false;
        }
        Uri uri2 = this.X;
        if (uri2 == null) {
            return photoMetadata.d() == null;
        }
        return uri2.equals(photoMetadata.d());
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final int f() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final String g() {
        return this.d;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode();
        String str = this.e;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        AuthorAttributions authorAttributions = this.f;
        int iHashCode3 = (iHashCode2 ^ (authorAttributions == null ? 0 : authorAttributions.hashCode())) * 1000003;
        Uri uri = this.g;
        int iHashCode4 = (iHashCode3 ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        Uri uri2 = this.X;
        return iHashCode4 ^ (uri2 != null ? uri2.hashCode() : 0);
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final String j() {
        return this.e;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f);
        String strValueOf2 = String.valueOf(this.g);
        String strValueOf3 = String.valueOf(this.X);
        int i = this.b;
        int length = String.valueOf(i).length();
        int i2 = this.c;
        int length2 = String.valueOf(i2).length();
        String str = this.e;
        int length3 = String.valueOf(str).length();
        int length4 = strValueOf.length();
        int length5 = strValueOf2.length();
        int length6 = strValueOf3.length();
        String str2 = this.a;
        int length7 = str2.length() + 36 + length + 8 + length2 + 17;
        String str3 = this.d;
        StringBuilder sb = new StringBuilder(str3.length() + length7 + 7 + length3 + 21 + length4 + 17 + length5 + 16 + length6 + 1);
        sb.append("PhotoMetadata{attributions=");
        sb.append(str2);
        sb.append(", height=");
        sb.append(i);
        sb.append(", width=");
        sb.append(i2);
        sb.append(", photoReference=");
        sb.append(str3);
        qq6.o(sb, ", name=", str, ", authorAttributions=", strValueOf);
        qq6.o(sb, ", flagContentUri=", strValueOf2, ", googleMapsUri=", strValueOf3);
        sb.append('}');
        return sb.toString();
    }
}
