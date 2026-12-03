package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.hh3;
import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzal extends EvChargeAmenitySummary {
    public final ContentBlock a;
    public final ContentBlock b;
    public final ContentBlock c;
    public final ContentBlock d;
    public final Uri e;
    public final String f;
    public final String g;

    public zzal(ContentBlock contentBlock, ContentBlock contentBlock2, ContentBlock contentBlock3, ContentBlock contentBlock4, Uri uri, String str, String str2) {
        if (contentBlock == null) {
            s16.u("Null overview");
            throw null;
        }
        this.a = contentBlock;
        this.b = contentBlock2;
        this.c = contentBlock3;
        this.d = contentBlock4;
        this.e = uri;
        this.f = str;
        this.g = str2;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary
    public final ContentBlock a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary
    public final String b() {
        return this.f;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary
    public final String c() {
        return this.g;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary
    public final Uri d() {
        return this.e;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary
    public final ContentBlock e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EvChargeAmenitySummary)) {
            return false;
        }
        EvChargeAmenitySummary evChargeAmenitySummary = (EvChargeAmenitySummary) obj;
        if (!this.a.equals(evChargeAmenitySummary.e())) {
            return false;
        }
        ContentBlock contentBlock = this.b;
        if (contentBlock == null) {
            if (evChargeAmenitySummary.a() != null) {
                return false;
            }
        } else if (!contentBlock.equals(evChargeAmenitySummary.a())) {
            return false;
        }
        ContentBlock contentBlock2 = this.c;
        if (contentBlock2 == null) {
            if (evChargeAmenitySummary.f() != null) {
                return false;
            }
        } else if (!contentBlock2.equals(evChargeAmenitySummary.f())) {
            return false;
        }
        ContentBlock contentBlock3 = this.d;
        if (contentBlock3 == null) {
            if (evChargeAmenitySummary.g() != null) {
                return false;
            }
        } else if (!contentBlock3.equals(evChargeAmenitySummary.g())) {
            return false;
        }
        Uri uri = this.e;
        if (uri == null) {
            if (evChargeAmenitySummary.d() != null) {
                return false;
            }
        } else if (!uri.equals(evChargeAmenitySummary.d())) {
            return false;
        }
        String str = this.f;
        if (str == null) {
            if (evChargeAmenitySummary.b() != null) {
                return false;
            }
        } else if (!str.equals(evChargeAmenitySummary.b())) {
            return false;
        }
        String str2 = this.g;
        if (str2 == null) {
            return evChargeAmenitySummary.c() == null;
        }
        return str2.equals(evChargeAmenitySummary.c());
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary
    public final ContentBlock f() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary
    public final ContentBlock g() {
        return this.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        ContentBlock contentBlock = this.b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (contentBlock == null ? 0 : contentBlock.hashCode())) * 1000003;
        ContentBlock contentBlock2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (contentBlock2 == null ? 0 : contentBlock2.hashCode())) * 1000003;
        ContentBlock contentBlock3 = this.d;
        int iHashCode4 = (iHashCode3 ^ (contentBlock3 == null ? 0 : contentBlock3.hashCode())) * 1000003;
        Uri uri = this.e;
        int iHashCode5 = (iHashCode4 ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        String str = this.f;
        int iHashCode6 = (iHashCode5 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        return iHashCode6 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.b);
        String strValueOf2 = String.valueOf(this.c);
        String strValueOf3 = String.valueOf(this.d);
        String strValueOf4 = String.valueOf(this.e);
        int length2 = strValueOf.length();
        int length3 = strValueOf2.length();
        int length4 = strValueOf3.length();
        int length5 = strValueOf4.length();
        String str = this.f;
        int length6 = String.valueOf(str).length();
        String str2 = this.g;
        StringBuilder sb = new StringBuilder(length + 41 + length2 + 13 + length3 + 8 + length4 + 17 + length5 + 17 + length6 + 29 + String.valueOf(str2).length() + 1);
        qq6.o(sb, "EvChargeAmenitySummary{overview=", string, ", coffee=", strValueOf);
        qq6.o(sb, ", restaurant=", strValueOf2, ", store=", strValueOf3);
        qq6.o(sb, ", flagContentUri=", strValueOf4, ", disclosureText=", str);
        return hh3.j(sb, ", disclosureTextLanguageCode=", str2, '}');
    }
}
