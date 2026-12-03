package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.b0;
import defpackage.brf;
import defpackage.bve;
import defpackage.crf;
import defpackage.eue;
import defpackage.ite;
import defpackage.jue;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.ote;
import defpackage.tmd;
import defpackage.wbd;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzak> CREATOR = new wbd(12);
    public static final byte[] b = "WebAuthn PRF\u0000".getBytes(StandardCharsets.UTF_8);
    public final byte[][] a;

    public zzak(byte[][] bArr) {
        brf.b(bArr != null);
        brf.b(1 == ((bArr.length & 1) ^ 1));
        int i = 0;
        while (i < bArr.length) {
            brf.b(i == 0 || bArr[i] != null);
            int i2 = i + 1;
            brf.b(bArr[i2] != null);
            int length = bArr[i2].length;
            brf.b(length == 32 || length == 64);
            i += 2;
        }
        this.a = bArr;
    }

    public static zzak a(JSONObject jSONObject, boolean z) {
        ArrayList arrayList = new ArrayList();
        try {
            if (jSONObject.has("eval")) {
                arrayList.add(null);
                if (z) {
                    arrayList.add(l(jSONObject.getJSONObject("eval")));
                } else {
                    arrayList.add(p(jSONObject.getJSONObject("eval")));
                }
            }
            if (jSONObject.has("evalByCredential")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("evalByCredential");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    arrayList.add(ite.c(next));
                    if (z) {
                        arrayList.add(l(jSONObject2.getJSONObject(next)));
                    } else {
                        arrayList.add(p(jSONObject2.getJSONObject(next)));
                    }
                }
            }
            return new zzak((byte[][]) arrayList.toArray(new byte[0][]));
        } catch (IllegalArgumentException unused) {
            throw new JSONException("invalid base64url value");
        }
    }

    public static JSONObject c(byte[] bArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (bArr.length == 32) {
            jSONObject.put("first", Base64.encodeToString(bArr, 11));
            return jSONObject;
        }
        jSONObject.put("first", Base64.encodeToString(bArr, 0, 32, 11));
        jSONObject.put("second", Base64.encodeToString(bArr, 32, 32, 11));
        return jSONObject;
    }

    public static byte[] f(byte[] bArr) {
        b0 b0Var;
        int i = jue.a;
        bve bveVar = eue.a;
        int i2 = bveVar.c;
        MessageDigest messageDigest = bveVar.b;
        if (bveVar.d) {
            try {
                b0Var = new b0((MessageDigest) messageDigest.clone(), i2);
            } catch (CloneNotSupportedException unused) {
                try {
                    b0Var = new b0(MessageDigest.getInstance(messageDigest.getAlgorithm()), i2);
                } catch (NoSuchAlgorithmException e) {
                    oq3.h(e);
                    return null;
                }
            }
        } else {
            b0Var = new b0(MessageDigest.getInstance(messageDigest.getAlgorithm()), i2);
        }
        MessageDigest messageDigest2 = (MessageDigest) b0Var.c;
        byte[] bArr2 = b;
        bArr2.getClass();
        int length = bArr2.length;
        if (b0Var.a) {
            oq3.j("Cannot re-use a Hasher after calling hash() on it");
            return null;
        }
        messageDigest2.update(bArr2, 0, length);
        bArr.getClass();
        int length2 = bArr.length;
        if (b0Var.a) {
            oq3.j("Cannot re-use a Hasher after calling hash() on it");
            return null;
        }
        messageDigest2.update(bArr, 0, length2);
        if (b0Var.a) {
            oq3.j("Cannot re-use a Hasher after calling hash() on it");
            return null;
        }
        b0Var.a = true;
        int i3 = b0Var.b;
        return (byte[]) (i3 == messageDigest2.getDigestLength() ? new ote(messageDigest2.digest()) : new ote(Arrays.copyOf(messageDigest2.digest(), i3))).b.clone();
    }

    public static byte[] l(JSONObject jSONObject) throws JSONException {
        byte[] bArrC = ite.c(jSONObject.getString("first"));
        if (bArrC.length != 32) {
            throw new JSONException("hashed PRF value with wrong length");
        }
        if (!jSONObject.has("second")) {
            return bArrC;
        }
        byte[] bArrC2 = ite.c(jSONObject.getString("second"));
        if (bArrC2.length == 32) {
            return crf.v(bArrC, bArrC2);
        }
        throw new JSONException("hashed PRF value with wrong length");
    }

    public static byte[] p(JSONObject jSONObject) {
        byte[] bArrF = f(ite.c(jSONObject.getString("first")));
        return !jSONObject.has("second") ? bArrF : crf.v(bArrF, f(ite.c(jSONObject.getString("second"))));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzak) {
            return Arrays.deepEquals(this.a, ((zzak) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (byte[] bArr : this.a) {
            if (bArr != null) {
                iHashCode ^= Arrays.hashCode(new Object[]{bArr});
            }
        }
        return iHashCode;
    }

    public final String toString() {
        byte[][] bArr = this.a;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = null;
            for (int i = 0; i < bArr.length; i += 2) {
                if (bArr[i] == null) {
                    jSONObject.put("eval", c(bArr[i + 1]));
                } else {
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                        jSONObject.put("evalByCredential", jSONObject2);
                    }
                    jSONObject2.put(ite.d(bArr[i]), c(bArr[i + 1]));
                }
            }
            return "PrfExtension{" + jSONObject.toString() + "}";
        } catch (JSONException e) {
            return oe9.m("PrfExtension{Exception:", e.getMessage(), "}");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        byte[][] bArr = this.a;
        if (bArr != null) {
            int iS2 = tmd.s(parcel, 1);
            parcel.writeInt(bArr.length);
            for (byte[] bArr2 : bArr) {
                parcel.writeByteArray(bArr2);
            }
            tmd.t(parcel, iS2);
        }
        tmd.t(parcel, iS);
    }
}
