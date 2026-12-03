package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.hh3;
import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbg extends NeighborhoodSummary {
    public final ContentBlock a;
    public final ContentBlock b;
    public final Uri c;
    public final String d;
    public final String e;

    public zzbg(ContentBlock contentBlock, ContentBlock contentBlock2, Uri uri, String str, String str2) {
        this.a = contentBlock;
        this.b = contentBlock2;
        this.c = uri;
        this.d = str;
        this.e = str2;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary
    public final ContentBlock a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary
    public final String b() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary
    public final String c() {
        return this.e;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary
    public final Uri d() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary
    public final ContentBlock e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NeighborhoodSummary)) {
            return false;
        }
        NeighborhoodSummary neighborhoodSummary = (NeighborhoodSummary) obj;
        ContentBlock contentBlock = this.a;
        if (contentBlock == null) {
            if (neighborhoodSummary.e() != null) {
                return false;
            }
        } else if (!contentBlock.equals(neighborhoodSummary.e())) {
            return false;
        }
        ContentBlock contentBlock2 = this.b;
        if (contentBlock2 == null) {
            if (neighborhoodSummary.a() != null) {
                return false;
            }
        } else if (!contentBlock2.equals(neighborhoodSummary.a())) {
            return false;
        }
        Uri uri = this.c;
        if (uri == null) {
            if (neighborhoodSummary.d() != null) {
                return false;
            }
        } else if (!uri.equals(neighborhoodSummary.d())) {
            return false;
        }
        String str = this.d;
        if (str == null) {
            if (neighborhoodSummary.b() != null) {
                return false;
            }
        } else if (!str.equals(neighborhoodSummary.b())) {
            return false;
        }
        String str2 = this.e;
        if (str2 == null) {
            return neighborhoodSummary.c() == null;
        }
        return str2.equals(neighborhoodSummary.c());
    }

    public final int hashCode() {
        ContentBlock contentBlock = this.a;
        int iHashCode = contentBlock == null ? 0 : contentBlock.hashCode();
        ContentBlock contentBlock2 = this.b;
        int iHashCode2 = contentBlock2 == null ? 0 : contentBlock2.hashCode();
        int i = iHashCode ^ 1000003;
        Uri uri = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        String str = this.d;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.e;
        return iHashCode4 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        String strValueOf3 = String.valueOf(this.c);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int length3 = strValueOf3.length();
        String str = this.d;
        int length4 = String.valueOf(str).length();
        String str2 = this.e;
        StringBuilder sb = new StringBuilder(length + 43 + length2 + 17 + length3 + 17 + length4 + 29 + String.valueOf(str2).length() + 1);
        qq6.o(sb, "NeighborhoodSummary{overview=", strValueOf, ", description=", strValueOf2);
        qq6.o(sb, ", flagContentUri=", strValueOf3, ", disclosureText=", str);
        return hh3.j(sb, ", disclosureTextLanguageCode=", str2, '}');
    }
}
