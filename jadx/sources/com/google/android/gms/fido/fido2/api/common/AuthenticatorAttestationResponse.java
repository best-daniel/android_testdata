package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.internal.fido.zzhj;
import com.google.android.gms.internal.fido.zzho;
import defpackage.brf;
import defpackage.c0f;
import defpackage.crf;
import defpackage.dpe;
import defpackage.gof;
import defpackage.ite;
import defpackage.ive;
import defpackage.ixe;
import defpackage.j0f;
import defpackage.jrf;
import defpackage.lb8;
import defpackage.lmf;
import defpackage.lze;
import defpackage.pbe;
import defpackage.rze;
import defpackage.s0f;
import defpackage.sve;
import defpackage.sxe;
import defpackage.tmd;
import defpackage.yaa;
import defpackage.zze;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class AuthenticatorAttestationResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator<AuthenticatorAttestationResponse> CREATOR = new dpe(28);
    public final sxe a;
    public final sxe b;
    public final sxe c;
    public final String[] d;

    public AuthenticatorAttestationResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        brf.h(bArr);
        sxe sxeVarN = sxe.n(bArr, bArr.length);
        brf.h(bArr2);
        sxe sxeVarN2 = sxe.n(bArr2, bArr2.length);
        brf.h(bArr3);
        sxe sxeVarN3 = sxe.n(bArr3, bArr3.length);
        this.a = sxeVarN;
        this.b = sxeVarN2;
        this.c = sxeVarN3;
        brf.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0143 A[Catch: JSONException -> 0x0045, zzho -> 0x0221, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0045, blocks: (B:3:0x000a, B:4:0x0032, B:6:0x0035, B:8:0x003f, B:12:0x004f, B:11:0x004a, B:13:0x0052, B:14:0x005b, B:15:0x0065, B:17:0x0076, B:18:0x007e, B:19:0x008c, B:21:0x009e, B:22:0x00bc, B:24:0x00cb, B:26:0x00d4, B:28:0x00e1, B:29:0x00e4, B:30:0x00ea, B:34:0x010c, B:40:0x0132, B:42:0x0143, B:25:0x00ce), top: B:126:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x01be  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x0225  */
    public final JSONObject a() {
        j0f j0fVar;
        JSONObject jSONObject;
        byte[] bArrV;
        String[] strArr = this.d;
        sxe sxeVar = this.c;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("clientDataJSON", ite.d(this.b.o()));
            jSONObject2.put("attestationObject", ite.d(sxeVar.o()));
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < strArr.length; i++) {
                if (strArr[i].equals("cable")) {
                    jSONArray.put(i, "hybrid");
                } else {
                    jSONArray.put(i, strArr[i]);
                }
            }
            jSONObject2.put("transports", jSONArray);
            try {
                try {
                    try {
                        j0f j0fVar2 = (j0f) ((zze) j0f.d(sxeVar.o()).b(zze.class)).b.get(new c0f("authData"));
                        if (j0fVar2 != null) {
                            sxe sxeVar2 = ((lze) j0fVar2.b(lze.class)).a;
                            byte[] bArr = sxeVar2.b;
                            ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(bArr, 0, sxeVar2.h()).asReadOnlyBuffer();
                            try {
                                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 32);
                                if ((byteBufferAsReadOnlyBuffer.get() & 64) != 0) {
                                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 4);
                                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 16);
                                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + byteBufferAsReadOnlyBuffer.getShort());
                                    try {
                                        int iPosition = byteBufferAsReadOnlyBuffer.position();
                                        int iL = sxe.l(iPosition, bArr.length, sxeVar2.h());
                                        s0f s0fVar = new s0f((iL == 0 ? sxe.c : new ixe(bArr, iPosition, iL)).j());
                                        try {
                                            j0f j0fVarL = jrf.l(s0fVar);
                                            try {
                                                s0fVar.close();
                                            } catch (IOException unused) {
                                            }
                                            pbe pbeVar = ((zze) j0fVarL.b(zze.class)).b;
                                            j0f j0fVar3 = (j0f) pbeVar.get(new rze(3L));
                                            j0f j0fVar4 = (j0f) pbeVar.get(new rze(1L));
                                            if (j0fVar3 == null || j0fVar4 == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            try {
                                                long j = ((rze) j0fVar3.b(rze.class)).a;
                                                long j2 = ((rze) j0fVar4.b(rze.class)).a;
                                                if (j2 == 1) {
                                                    j0fVar = (j0f) pbeVar.get(new rze(-1L));
                                                    try {
                                                        if (j0fVar != null) {
                                                            throw new IllegalArgumentException("COSE key missing required fields");
                                                        }
                                                        long j3 = ((rze) j0fVar.b(rze.class)).a;
                                                        jSONObject = jSONObject2;
                                                        if (j2 != 2 && j3 == 1) {
                                                            j0f j0fVar5 = (j0f) pbeVar.get(new rze(-2L));
                                                            j0f j0fVar6 = (j0f) pbeVar.get(new rze(-3L));
                                                            if (j0fVar5 == null || j0fVar6 == null) {
                                                                throw new IllegalArgumentException("COSE key missing required fields");
                                                            }
                                                            sxe sxeVar3 = ((lze) j0fVar5.b(lze.class)).a;
                                                            sxe sxeVar4 = ((lze) j0fVar6.b(lze.class)).a;
                                                            if (sxeVar3.b.length != 32 || sxeVar4.b.length != 32) {
                                                                throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                            }
                                                            bArrV = crf.v(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), sxeVar3.o(), sxeVar4.o());
                                                        } else if (j2 == 1 || j3 != 6) {
                                                            bArrV = null;
                                                        } else {
                                                            j0f j0fVar7 = (j0f) pbeVar.get(new rze(-2L));
                                                            if (j0fVar7 == null) {
                                                                throw new IllegalArgumentException("COSE key missing required fields");
                                                            }
                                                            sxe sxeVar5 = ((lze) j0fVar7.b(lze.class)).a;
                                                            if (sxeVar5.b.length != 32) {
                                                                throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                            }
                                                            bArrV = crf.v(Base64.decode("MCowBQYDK2VwAyEA", 0), sxeVar5.o());
                                                        }
                                                    } catch (zzho e) {
                                                        e = e;
                                                    }
                                                    throw new IllegalArgumentException("COSE key ill-formed", e);
                                                }
                                                if (j2 == 2) {
                                                    j2 = 2;
                                                    j0fVar = (j0f) pbeVar.get(new rze(-1L));
                                                    if (j0fVar != null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    long j4 = ((rze) j0fVar.b(rze.class)).a;
                                                    jSONObject = jSONObject2;
                                                    if (j2 != 2) {
                                                        if (j2 == 1) {
                                                            bArrV = null;
                                                        } else {
                                                            bArrV = null;
                                                        }
                                                    } else if (j2 == 1) {
                                                        bArrV = null;
                                                    } else {
                                                        bArrV = null;
                                                    }
                                                    throw new IllegalArgumentException("COSE key ill-formed", e);
                                                }
                                                jSONObject = jSONObject2;
                                                bArrV = null;
                                                JSONObject jSONObject3 = jSONObject;
                                                jSONObject3.put("authenticatorData", ite.d(sxeVar2.o()));
                                                jSONObject3.put("publicKeyAlgorithm", j);
                                                if (bArrV != null) {
                                                    jSONObject3.put("publicKey", Base64.encodeToString(bArrV, 11));
                                                }
                                                return jSONObject3;
                                            } catch (zzho e2) {
                                                e = e2;
                                            }
                                        } catch (Throwable th) {
                                            try {
                                                try {
                                                    s0fVar.close();
                                                } catch (zzhj | zzho e3) {
                                                    e = e3;
                                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                                }
                                            } catch (IOException unused2) {
                                            }
                                            throw th;
                                        }
                                    } catch (zzhj | zzho e4) {
                                        e = e4;
                                    }
                                    lb8.p("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                                    return null;
                                }
                                try {
                                    throw new IllegalArgumentException("authData does not include credential data");
                                } catch (IllegalArgumentException e5) {
                                    e = e5;
                                }
                            } catch (IllegalArgumentException e6) {
                                e = e6;
                            }
                            throw new IllegalArgumentException("ill-formed authenticator data", e);
                        }
                        try {
                            throw new IllegalArgumentException("attestation object missing authData");
                        } catch (zzho e7) {
                            e = e7;
                        }
                    } catch (zzho e8) {
                        e = e8;
                    }
                    throw new IllegalArgumentException("authData value has wrong type", e);
                } catch (JSONException e9) {
                    e = e9;
                }
            } catch (zzhj | zzho e10) {
                throw new IllegalArgumentException("failed to parse attestation object", e10);
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAttestationResponse)) {
            return false;
        }
        AuthenticatorAttestationResponse authenticatorAttestationResponse = (AuthenticatorAttestationResponse) obj;
        return lmf.a(this.a, authenticatorAttestationResponse.a) && lmf.a(this.b, authenticatorAttestationResponse.b) && lmf.a(this.c, authenticatorAttestationResponse.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        yaa yaaVarF = gof.f(this);
        ive iveVar = sve.d;
        byte[] bArrO = this.a.o();
        yaaVarF.K(iveVar.c(bArrO, bArrO.length), "keyHandle");
        byte[] bArrO2 = this.b.o();
        yaaVarF.K(iveVar.c(bArrO2, bArrO2.length), "clientDataJSON");
        byte[] bArrO3 = this.c.o();
        yaaVarF.K(iveVar.c(bArrO3, bArrO3.length), "attestationObject");
        yaaVarF.K(Arrays.toString(this.d), "transports");
        return yaaVarF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.c(parcel, 2, this.a.o(), false);
        tmd.c(parcel, 3, this.b.o(), false);
        tmd.c(parcel, 4, this.c.o(), false);
        tmd.m(parcel, 5, this.d);
        tmd.t(parcel, iS);
    }
}
