package com.google.android.libraries.places.internal;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import defpackage.b66;
import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzry extends zzse {
    public final b66 X;
    public final String Y;
    public final AutocompleteUiCustomization Z;
    public final zzto a;
    public final LatLng b;
    public final String c;
    public final String d;
    public final LocationBias e;
    public final LocationRestriction f;
    public final b66 g;
    public final boolean y1;
    public final AutocompleteSessionToken z1;

    public zzry(zzto zztoVar, LatLng latLng, String str, String str2, LocationBias locationBias, LocationRestriction locationRestriction, b66 b66Var, b66 b66Var2, String str3, AutocompleteUiCustomization autocompleteUiCustomization, boolean z, AutocompleteSessionToken autocompleteSessionToken) {
        if (zztoVar == null) {
            s16.u("Null widgetBackend");
            throw null;
        }
        this.a = zztoVar;
        this.b = latLng;
        this.c = str;
        this.d = str2;
        this.e = locationBias;
        this.f = locationRestriction;
        if (b66Var == null) {
            s16.u("Null countries");
            throw null;
        }
        this.g = b66Var;
        if (b66Var2 == null) {
            s16.u("Null typesFilter");
            throw null;
        }
        this.X = b66Var2;
        this.Y = str3;
        this.Z = autocompleteUiCustomization;
        this.y1 = z;
        this.z1 = autocompleteSessionToken;
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final zzto a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final LatLng b() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final String c() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final String d() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final LocationBias e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzse)) {
            return false;
        }
        zzse zzseVar = (zzse) obj;
        if (!this.a.equals(zzseVar.a())) {
            return false;
        }
        LatLng latLng = this.b;
        if (latLng == null) {
            if (zzseVar.b() != null) {
                return false;
            }
        } else if (!latLng.equals(zzseVar.b())) {
            return false;
        }
        String str = this.c;
        if (str == null) {
            if (zzseVar.c() != null) {
                return false;
            }
        } else if (!str.equals(zzseVar.c())) {
            return false;
        }
        String str2 = this.d;
        if (str2 == null) {
            if (zzseVar.d() != null) {
                return false;
            }
        } else if (!str2.equals(zzseVar.d())) {
            return false;
        }
        LocationBias locationBias = this.e;
        if (locationBias == null) {
            if (zzseVar.e() != null) {
                return false;
            }
        } else if (!locationBias.equals(zzseVar.e())) {
            return false;
        }
        LocationRestriction locationRestriction = this.f;
        if (locationRestriction == null) {
            if (zzseVar.f() != null) {
                return false;
            }
        } else if (!locationRestriction.equals(zzseVar.f())) {
            return false;
        }
        if (!this.g.equals(zzseVar.g()) || !this.X.equals(zzseVar.j())) {
            return false;
        }
        String str3 = this.Y;
        if (str3 == null) {
            if (zzseVar.k() != null) {
                return false;
            }
        } else if (!str3.equals(zzseVar.k())) {
            return false;
        }
        AutocompleteUiCustomization autocompleteUiCustomization = this.Z;
        if (autocompleteUiCustomization == null) {
            if (zzseVar.l() != null) {
                return false;
            }
        } else if (!autocompleteUiCustomization.equals(zzseVar.l())) {
            return false;
        }
        if (this.y1 != zzseVar.m()) {
            return false;
        }
        AutocompleteSessionToken autocompleteSessionToken = this.z1;
        if (autocompleteSessionToken == null) {
            return zzseVar.n() == null;
        }
        return autocompleteSessionToken.equals(zzseVar.n());
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final LocationRestriction f() {
        return this.f;
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final b66 g() {
        return this.g;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        LatLng latLng = this.b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (latLng == null ? 0 : latLng.hashCode())) * 1000003;
        String str = this.c;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        LocationBias locationBias = this.e;
        int iHashCode5 = (iHashCode4 ^ (locationBias == null ? 0 : locationBias.hashCode())) * 1000003;
        LocationRestriction locationRestriction = this.f;
        int iHashCode6 = (((((iHashCode5 ^ (locationRestriction == null ? 0 : locationRestriction.hashCode())) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.X.hashCode()) * 1000003;
        String str3 = this.Y;
        int iHashCode7 = (iHashCode6 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        AutocompleteUiCustomization autocompleteUiCustomization = this.Z;
        int iHashCode8 = (((iHashCode7 ^ (autocompleteUiCustomization == null ? 0 : autocompleteUiCustomization.hashCode())) * 1000003) ^ (true != this.y1 ? 1237 : 1231)) * 1000003;
        AutocompleteSessionToken autocompleteSessionToken = this.z1;
        return iHashCode8 ^ (autocompleteSessionToken != null ? autocompleteSessionToken.hashCode() : 0);
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final b66 j() {
        return this.X;
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final String k() {
        return this.Y;
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final AutocompleteUiCustomization l() {
        return this.Z;
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final boolean m() {
        return this.y1;
    }

    @Override // com.google.android.libraries.places.internal.zzse
    public final AutocompleteSessionToken n() {
        return this.z1;
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.b);
        String strValueOf2 = String.valueOf(this.e);
        String strValueOf3 = String.valueOf(this.f);
        String string2 = this.g.toString();
        String string3 = this.X.toString();
        String strValueOf4 = String.valueOf(this.Z);
        String strValueOf5 = String.valueOf(this.z1);
        int length2 = strValueOf.length();
        String str = this.c;
        int length3 = String.valueOf(str).length();
        String str2 = this.d;
        int length4 = String.valueOf(str2).length();
        int length5 = strValueOf2.length();
        int length6 = strValueOf3.length();
        int length7 = string2.length();
        int length8 = string3.length();
        String str3 = this.Y;
        int length9 = String.valueOf(str3).length();
        int length10 = strValueOf4.length();
        boolean z = this.y1;
        StringBuilder sb = new StringBuilder(length + 43 + length2 + 15 + length3 + 7 + length4 + 15 + length5 + 22 + length6 + 12 + length7 + 14 + length8 + 13 + length9 + 30 + length10 + 36 + String.valueOf(z).length() + 27 + strValueOf5.length() + 1);
        qq6.o(sb, "AutocompleteOptions{widgetBackend=", string, ", origin=", strValueOf);
        qq6.o(sb, ", initialQuery=", str, ", hint=", str2);
        qq6.o(sb, ", locationBias=", strValueOf2, ", locationRestriction=", strValueOf3);
        qq6.o(sb, ", countries=", string2, ", typesFilter=", string3);
        qq6.o(sb, ", regionCode=", str3, ", autocompleteUiCustomization=", strValueOf4);
        sb.append(", pureServiceAreaBusinessesIncluded=");
        sb.append(z);
        sb.append(", autocompleteSessionToken=");
        sb.append(strValueOf5);
        sb.append('}');
        return sb.toString();
    }
}
