package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.hh3;
import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzat extends GoogleMapsLinks {
    public final Uri a;
    public final Uri b;
    public final Uri c;
    public final Uri d;
    public final Uri e;

    public zzat(Uri uri, Uri uri2, Uri uri3, Uri uri4, Uri uri5) {
        this.a = uri;
        this.b = uri2;
        this.c = uri3;
        this.d = uri4;
        this.e = uri5;
    }

    @Override // com.google.android.libraries.places.api.model.GoogleMapsLinks
    public final Uri a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.GoogleMapsLinks
    public final Uri b() {
        return this.e;
    }

    @Override // com.google.android.libraries.places.api.model.GoogleMapsLinks
    public final Uri c() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.GoogleMapsLinks
    public final Uri d() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.GoogleMapsLinks
    public final Uri e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleMapsLinks)) {
            return false;
        }
        GoogleMapsLinks googleMapsLinks = (GoogleMapsLinks) obj;
        Uri uri = this.a;
        if (uri == null) {
            if (googleMapsLinks.a() != null) {
                return false;
            }
        } else if (!uri.equals(googleMapsLinks.a())) {
            return false;
        }
        Uri uri2 = this.b;
        if (uri2 == null) {
            if (googleMapsLinks.c() != null) {
                return false;
            }
        } else if (!uri2.equals(googleMapsLinks.c())) {
            return false;
        }
        Uri uri3 = this.c;
        if (uri3 == null) {
            if (googleMapsLinks.e() != null) {
                return false;
            }
        } else if (!uri3.equals(googleMapsLinks.e())) {
            return false;
        }
        Uri uri4 = this.d;
        if (uri4 == null) {
            if (googleMapsLinks.d() != null) {
                return false;
            }
        } else if (!uri4.equals(googleMapsLinks.d())) {
            return false;
        }
        Uri uri5 = this.e;
        if (uri5 == null) {
            return googleMapsLinks.b() == null;
        }
        return uri5.equals(googleMapsLinks.b());
    }

    public final int hashCode() {
        Uri uri = this.a;
        int iHashCode = uri == null ? 0 : uri.hashCode();
        Uri uri2 = this.b;
        int iHashCode2 = uri2 == null ? 0 : uri2.hashCode();
        int i = iHashCode ^ 1000003;
        Uri uri3 = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (uri3 == null ? 0 : uri3.hashCode())) * 1000003;
        Uri uri4 = this.d;
        int iHashCode4 = (iHashCode3 ^ (uri4 == null ? 0 : uri4.hashCode())) * 1000003;
        Uri uri5 = this.e;
        return iHashCode4 ^ (uri5 != null ? uri5.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        String strValueOf3 = String.valueOf(this.c);
        String strValueOf4 = String.valueOf(this.d);
        String strValueOf5 = String.valueOf(this.e);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int length3 = strValueOf3.length();
        StringBuilder sb = new StringBuilder(length + 41 + length2 + 18 + length3 + 13 + strValueOf4.length() + 12 + strValueOf5.length() + 1);
        qq6.o(sb, "GoogleMapsLinks{directionsUri=", strValueOf, ", placeUri=", strValueOf2);
        qq6.o(sb, ", writeAReviewUri=", strValueOf3, ", reviewsUri=", strValueOf4);
        return hh3.j(sb, ", photosUri=", strValueOf5, '}');
    }
}
