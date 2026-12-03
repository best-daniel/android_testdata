package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.hh3;
import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzar extends GenerativeSummary {
    public final String a;
    public final String b;
    public final Uri c;
    public final String d;
    public final String e;

    public zzar(String str, String str2, Uri uri, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = uri;
        this.d = str3;
        this.e = str4;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary
    public final String a() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary
    public final String b() {
        return this.e;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary
    public final Uri c() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary
    public final String d() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary
    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GenerativeSummary)) {
            return false;
        }
        GenerativeSummary generativeSummary = (GenerativeSummary) obj;
        String str = this.a;
        if (str == null) {
            if (generativeSummary.d() != null) {
                return false;
            }
        } else if (!str.equals(generativeSummary.d())) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null) {
            if (generativeSummary.e() != null) {
                return false;
            }
        } else if (!str2.equals(generativeSummary.e())) {
            return false;
        }
        Uri uri = this.c;
        if (uri == null) {
            if (generativeSummary.c() != null) {
                return false;
            }
        } else if (!uri.equals(generativeSummary.c())) {
            return false;
        }
        String str3 = this.d;
        if (str3 == null) {
            if (generativeSummary.a() != null) {
                return false;
            }
        } else if (!str3.equals(generativeSummary.a())) {
            return false;
        }
        String str4 = this.e;
        if (str4 == null) {
            return generativeSummary.b() == null;
        }
        return str4.equals(generativeSummary.b());
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode ^ 1000003;
        Uri uri = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.e;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.c);
        String str = this.a;
        int length = String.valueOf(str).length();
        String str2 = this.b;
        int length2 = String.valueOf(str2).length();
        int length3 = strValueOf.length();
        String str3 = this.d;
        int length4 = String.valueOf(str3).length();
        String str4 = this.e;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 17 + length3 + 17 + length4 + 29 + String.valueOf(str4).length() + 1);
        qq6.o(sb, "GenerativeSummary{overview=", str, ", overviewLanguageCode=", str2);
        qq6.o(sb, ", flagContentUri=", strValueOf, ", disclosureText=", str3);
        return hh3.j(sb, ", disclosureTextLanguageCode=", str4, '}');
    }
}
