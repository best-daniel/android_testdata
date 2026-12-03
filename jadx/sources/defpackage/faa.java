package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class faa {
    public int a;
    public Object b;
    public Serializable c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public faa(BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2, BigInteger bigInteger, BigInteger bigInteger2, int i) {
        a(bigIntegerArr, "v1");
        a(bigIntegerArr2, "v2");
        this.b = bigIntegerArr[0];
        this.c = bigIntegerArr[1];
        this.d = bigIntegerArr2[0];
        this.e = bigIntegerArr2[1];
        this.f = bigInteger;
        this.g = bigInteger2;
        this.a = i;
    }

    public static void a(BigInteger[] bigIntegerArr, String str) {
        if (bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            oq3.n(oe9.m("'", str, "' must consist of exactly 2 (non-null) values"));
        }
    }

    public imf b() {
        int i = this.a;
        if (i != 0) {
            return new imf(i, (String) this.b, (b66) this.c, (Place) this.d, (AutocompletePrediction) this.e, (AutocompleteSessionToken) this.f, (Status) this.g);
        }
        oq3.j("Missing required properties: type");
        return null;
    }
}
