package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class imf {
    public final String a;
    public final b66 b;
    public final Place c;
    public final AutocompletePrediction d;
    public final AutocompleteSessionToken e;
    public final Status f;
    public final int g;

    public imf(int i, String str, b66 b66Var, Place place, AutocompletePrediction autocompletePrediction, AutocompleteSessionToken autocompleteSessionToken, Status status) {
        this.g = i;
        this.a = str;
        this.b = b66Var;
        this.c = place;
        this.d = autocompletePrediction;
        this.e = autocompleteSessionToken;
        this.f = status;
    }

    public static faa a(int i) {
        faa faaVar = new faa();
        faaVar.a = i;
        return faaVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof imf)) {
            return false;
        }
        imf imfVar = (imf) obj;
        if (this.g != imfVar.g) {
            return false;
        }
        String str = imfVar.a;
        String str2 = this.a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        b66 b66Var = imfVar.b;
        b66 b66Var2 = this.b;
        if (b66Var2 == null) {
            if (b66Var != null) {
                return false;
            }
        } else if (!b66Var2.equals(b66Var)) {
            return false;
        }
        Place place = imfVar.c;
        Place place2 = this.c;
        if (place2 == null) {
            if (place != null) {
                return false;
            }
        } else if (!place2.equals(place)) {
            return false;
        }
        AutocompletePrediction autocompletePrediction = imfVar.d;
        AutocompletePrediction autocompletePrediction2 = this.d;
        if (autocompletePrediction2 == null) {
            if (autocompletePrediction != null) {
                return false;
            }
        } else if (!autocompletePrediction2.equals(autocompletePrediction)) {
            return false;
        }
        AutocompleteSessionToken autocompleteSessionToken = imfVar.e;
        AutocompleteSessionToken autocompleteSessionToken2 = this.e;
        if (autocompleteSessionToken2 == null) {
            if (autocompleteSessionToken != null) {
                return false;
            }
        } else if (!autocompleteSessionToken2.equals(autocompleteSessionToken)) {
            return false;
        }
        Status status = imfVar.f;
        Status status2 = this.f;
        if (status2 == null) {
            return status == null;
        }
        return status2.equals(status);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        b66 b66Var = this.b;
        int iHashCode2 = b66Var == null ? 0 : b66Var.hashCode();
        int i = iHashCode ^ ((this.g ^ 1000003) * 1000003);
        Place place = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (place == null ? 0 : place.hashCode())) * 1000003;
        AutocompletePrediction autocompletePrediction = this.d;
        int iHashCode4 = (iHashCode3 ^ (autocompletePrediction == null ? 0 : autocompletePrediction.hashCode())) * 1000003;
        AutocompleteSessionToken autocompleteSessionToken = this.e;
        int iHashCode5 = (iHashCode4 ^ (autocompleteSessionToken == null ? 0 : autocompleteSessionToken.hashCode())) * 1000003;
        Status status = this.f;
        return iHashCode5 ^ (status != null ? status.hashCode() : 0);
    }

    public final String toString() {
        String str;
        switch (this.g) {
            case 1:
                str = "START";
                break;
            case 2:
                str = "RESET";
                break;
            case 3:
                str = "LOADING";
                break;
            case 4:
                str = "TRY_AGAIN_PROGRESS_LOADING";
                break;
            case 5:
                str = "SUCCESS_PREDICTIONS";
                break;
            case 6:
                str = "FAILURE_NO_PREDICTIONS";
                break;
            case 7:
                str = "FAILURE_PREDICTIONS";
                break;
            case 8:
                str = "SUCCESS_SELECTION";
                break;
            default:
                str = "FAILURE_UNRESOLVABLE";
                break;
        }
        int length = str.length();
        String strValueOf = String.valueOf(this.b);
        String strValueOf2 = String.valueOf(this.c);
        String strValueOf3 = String.valueOf(this.d);
        String strValueOf4 = String.valueOf(this.e);
        String strValueOf5 = String.valueOf(this.f);
        String str2 = this.a;
        StringBuilder sb = new StringBuilder(strValueOf5.length() + ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(length + 31, 14, String.valueOf(str2)), 8, strValueOf), 13, strValueOf2), 15, strValueOf3), 9, strValueOf4) + 1);
        qq6.o(sb, "AutocompleteState{type=", str, ", query=", str2);
        qq6.o(sb, ", predictions=", strValueOf, ", place=", strValueOf2);
        qq6.o(sb, ", prediction=", strValueOf3, ", sessionToken=", strValueOf4);
        return hh3.j(sb, ", status=", strValueOf5, '}');
    }
}
