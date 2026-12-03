package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.fido.common.Transport;
import defpackage.bmd;
import defpackage.brf;
import defpackage.ch0;
import defpackage.ite;
import defpackage.lmf;
import defpackage.otd;
import defpackage.qq6;
import defpackage.s16;
import defpackage.tmd;
import defpackage.wbd;
import defpackage.yud;
import io.jsonwebtoken.JwsHeader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class PublicKeyCredentialCreationOptions extends RequestOptions {
    public static final Parcelable.Creator<PublicKeyCredentialCreationOptions> CREATOR = new wbd(17);
    public final ResultReceiver A1;
    public final Integer X;
    public final TokenBinding Y;
    public final AttestationConveyancePreference Z;
    public final PublicKeyCredentialRpEntity a;
    public final PublicKeyCredentialUserEntity b;
    public final byte[] c;
    public final List d;
    public final Double e;
    public final List f;
    public final AuthenticatorSelectionCriteria g;
    public final AuthenticationExtensions y1;
    public final String z1;

    public PublicKeyCredentialCreationOptions(PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, AuthenticatorSelectionCriteria authenticatorSelectionCriteria, Integer num, TokenBinding tokenBinding, String str, AuthenticationExtensions authenticationExtensions, String str2, ResultReceiver resultReceiver) {
        this.A1 = resultReceiver;
        if (str2 != null) {
            try {
                PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptionsA = a(new JSONObject(str2));
                this.a = publicKeyCredentialCreationOptionsA.a;
                this.b = publicKeyCredentialCreationOptionsA.b;
                this.c = publicKeyCredentialCreationOptionsA.c;
                this.d = publicKeyCredentialCreationOptionsA.d;
                this.e = publicKeyCredentialCreationOptionsA.e;
                this.f = publicKeyCredentialCreationOptionsA.f;
                this.g = publicKeyCredentialCreationOptionsA.g;
                this.X = publicKeyCredentialCreationOptionsA.X;
                this.Y = publicKeyCredentialCreationOptionsA.Y;
                this.Z = publicKeyCredentialCreationOptionsA.Z;
                this.y1 = publicKeyCredentialCreationOptionsA.y1;
                this.z1 = str2;
                return;
            } catch (JSONException e) {
                s16.t(e);
                throw null;
            }
        }
        brf.h(publicKeyCredentialRpEntity);
        this.a = publicKeyCredentialRpEntity;
        brf.h(publicKeyCredentialUserEntity);
        this.b = publicKeyCredentialUserEntity;
        brf.h(bArr);
        this.c = bArr;
        brf.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.g = authenticatorSelectionCriteria;
        this.X = num;
        this.Y = tokenBinding;
        if (str != null) {
            try {
                this.Z = AttestationConveyancePreference.a(str);
            } catch (AttestationConveyancePreference.UnsupportedAttestationConveyancePreferenceException e2) {
                s16.t(e2);
                throw null;
            }
        } else {
            this.Z = null;
        }
        this.y1 = authenticationExtensions;
        this.z1 = null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0268  */
    /* JADX WARN: Code duplicated, block: B:105:0x027a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0284  */
    /* JADX WARN: Code duplicated, block: B:109:0x0296  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:116:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:117:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:125:0x0306  */
    /* JADX WARN: Code duplicated, block: B:128:0x0310  */
    /* JADX WARN: Code duplicated, block: B:129:0x0322  */
    /* JADX WARN: Code duplicated, block: B:132:0x032c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0338  */
    /* JADX WARN: Code duplicated, block: B:96:0x0210  */
    /* JADX WARN: Code duplicated, block: B:99:0x021f A[LOOP:3: B:97:0x0219->B:99:0x021f, LOOP_END] */
    public static PublicKeyCredentialCreationOptions a(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList;
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria;
        AuthenticationExtensions authenticationExtensions;
        AttestationConveyancePreference attestationConveyancePreferenceA;
        int i;
        zzak zzakVar;
        zzak zzakVarA;
        zzs zzsVar;
        UserVerificationMethodExtension userVerificationMethodExtension;
        zzz zzzVar;
        zzab zzabVar;
        zzad zzadVar;
        zzu zzuVar;
        zzag zzagVar;
        GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension;
        zzaw zzawVar;
        JSONArray jSONArray;
        ArrayList arrayList2;
        String str;
        ArrayList arrayList3;
        JSONArray jSONArray2;
        String str2;
        otd yudVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = new PublicKeyCredentialRpEntity(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = new PublicKeyCredentialUserEntity(jSONObject3.getString("name"), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"), ite.c(jSONObject3.getString("id")));
        byte[] bArrC = ite.c(jSONObject.getString("challenge"));
        brf.h(bArrC);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList4 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                yudVar = new yud(new PublicKeyCredentialParameters(jSONObject4.getString("type"), jSONObject4.getInt(JwsHeader.ALGORITHM)));
            } catch (IllegalArgumentException unused) {
                yudVar = bmd.a;
            }
            if (yudVar.b()) {
                arrayList4.add(yudVar.a());
            }
        }
        Double dValueOf = jSONObject.has("timeout") ? Double.valueOf(jSONObject.getDouble("timeout") / 1000.0d) : null;
        int i3 = 11;
        if (jSONObject.has("excludeCredentials")) {
            JSONArray jSONArray4 = jSONObject.getJSONArray("excludeCredentials");
            ArrayList arrayList5 = new ArrayList();
            int i4 = 0;
            while (i4 < jSONArray4.length()) {
                JSONObject jSONObject5 = jSONArray4.getJSONObject(i4);
                Parcelable.Creator<PublicKeyCredentialDescriptor> creator = PublicKeyCredentialDescriptor.CREATOR;
                String string = jSONObject5.getString("type");
                byte[] bArrDecode = Base64.decode(jSONObject5.getString(str3), i3);
                if (!jSONObject5.has("transports") || (jSONArray2 = jSONObject5.getJSONArray("transports")) == null) {
                    str = str3;
                    arrayList3 = null;
                } else {
                    HashSet hashSet = new HashSet(jSONArray2.length());
                    int i5 = 0;
                    while (i5 < jSONArray2.length()) {
                        String string2 = jSONArray2.getString(i5);
                        if (string2 == null || string2.isEmpty()) {
                            str2 = str3;
                        } else {
                            str2 = str3;
                            try {
                                hashSet.add(Transport.a(string2));
                            } catch (Transport.UnsupportedTransportException unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList3 = new ArrayList(hashSet);
                }
                arrayList5.add(new PublicKeyCredentialDescriptor(string, bArrDecode, arrayList3));
                i4++;
                jSONArray4 = jSONArray4;
                str3 = str;
                i3 = 11;
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        if (jSONObject.has("authenticatorSelection")) {
            JSONObject jSONObject6 = jSONObject.getJSONObject("authenticatorSelection");
            authenticatorSelectionCriteria = new AuthenticatorSelectionCriteria(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null);
        } else {
            authenticatorSelectionCriteria = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            FidoAppIdExtension fidoAppIdExtension = jSONObject7.has("fidoAppIdExtension") ? new FidoAppIdExtension(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                fidoAppIdExtension = new FidoAppIdExtension(jSONObject7.getString("appid"));
            }
            FidoAppIdExtension fidoAppIdExtension2 = fidoAppIdExtension;
            if (!jSONObject7.has("prf")) {
                i = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    zzakVarA = zzak.a(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    zzakVar = null;
                }
                if (jSONObject7.has("cableAuthenticationExtension")) {
                    jSONArray = jSONObject7.getJSONArray("cableAuthenticationExtension");
                    arrayList2 = new ArrayList();
                    while (i < jSONArray.length()) {
                        JSONObject jSONObject8 = jSONArray.getJSONObject(i);
                        arrayList2.add(new zzq(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                        i++;
                    }
                    zzsVar = new zzs(arrayList2);
                } else {
                    zzsVar = null;
                }
                if (jSONObject7.has("userVerificationMethodExtension")) {
                    userVerificationMethodExtension = new UserVerificationMethodExtension(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm"));
                } else {
                    userVerificationMethodExtension = null;
                }
                if (jSONObject7.has("google_multiAssertionExtension")) {
                    zzzVar = new zzz(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion"));
                } else {
                    zzzVar = null;
                }
                if (jSONObject7.has("google_sessionIdExtension")) {
                    zzabVar = new zzab(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId"));
                } else {
                    zzabVar = null;
                }
                if (jSONObject7.has("google_silentVerificationExtension")) {
                    zzadVar = new zzad(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification"));
                } else {
                    zzadVar = null;
                }
                if (jSONObject7.has("devicePublicKeyExtension")) {
                    jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                    zzuVar = new zzu();
                } else {
                    zzuVar = null;
                }
                if (jSONObject7.has("google_tunnelServerIdExtension")) {
                    zzagVar = new zzag(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId"));
                } else {
                    zzagVar = null;
                }
                if (jSONObject7.has("google_thirdPartyPaymentExtension")) {
                    googleThirdPartyPaymentExtension = new GoogleThirdPartyPaymentExtension(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment"));
                } else {
                    googleThirdPartyPaymentExtension = null;
                }
                if (jSONObject7.has("txAuthSimple")) {
                    zzawVar = new zzaw(jSONObject7.getString("txAuthSimple"));
                } else {
                    zzawVar = null;
                }
                authenticationExtensions = new AuthenticationExtensions(fidoAppIdExtension2, zzsVar, userVerificationMethodExtension, zzzVar, zzabVar, zzadVar, zzuVar, zzagVar, googleThirdPartyPaymentExtension, zzakVar, zzawVar, null);
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                zzakVarA = zzak.a(jSONObject7.getJSONObject("prf"), false);
            }
            zzakVar = zzakVarA;
            if (jSONObject7.has("cableAuthenticationExtension")) {
                jSONArray = jSONObject7.getJSONArray("cableAuthenticationExtension");
                arrayList2 = new ArrayList();
                while (i < jSONArray.length()) {
                    JSONObject jSONObject9 = jSONArray.getJSONObject(i);
                    arrayList2.add(new zzq(jSONObject9.getLong("version"), Base64.decode(jSONObject9.getString("clientEid"), 11), Base64.decode(jSONObject9.getString("authenticatorEid"), 11), Base64.decode(jSONObject9.getString("sessionPreKey"), 11)));
                    i++;
                }
                zzsVar = new zzs(arrayList2);
            } else {
                zzsVar = null;
            }
            if (jSONObject7.has("userVerificationMethodExtension")) {
                userVerificationMethodExtension = new UserVerificationMethodExtension(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm"));
            } else {
                userVerificationMethodExtension = null;
            }
            if (jSONObject7.has("google_multiAssertionExtension")) {
                zzzVar = new zzz(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion"));
            } else {
                zzzVar = null;
            }
            if (jSONObject7.has("google_sessionIdExtension")) {
                zzabVar = new zzab(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId"));
            } else {
                zzabVar = null;
            }
            if (jSONObject7.has("google_silentVerificationExtension")) {
                zzadVar = new zzad(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification"));
            } else {
                zzadVar = null;
            }
            if (jSONObject7.has("devicePublicKeyExtension")) {
                jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                zzuVar = new zzu();
            } else {
                zzuVar = null;
            }
            if (jSONObject7.has("google_tunnelServerIdExtension")) {
                zzagVar = new zzag(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId"));
            } else {
                zzagVar = null;
            }
            if (jSONObject7.has("google_thirdPartyPaymentExtension")) {
                googleThirdPartyPaymentExtension = new GoogleThirdPartyPaymentExtension(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment"));
            } else {
                googleThirdPartyPaymentExtension = null;
            }
            if (jSONObject7.has("txAuthSimple")) {
                zzawVar = new zzaw(jSONObject7.getString("txAuthSimple"));
            } else {
                zzawVar = null;
            }
            authenticationExtensions = new AuthenticationExtensions(fidoAppIdExtension2, zzsVar, userVerificationMethodExtension, zzzVar, zzabVar, zzadVar, zzuVar, zzagVar, googleThirdPartyPaymentExtension, zzakVar, zzawVar, null);
        } else {
            authenticationExtensions = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                attestationConveyancePreferenceA = AttestationConveyancePreference.a(jSONObject.getString("attestation"));
            } catch (AttestationConveyancePreference.UnsupportedAttestationConveyancePreferenceException e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                attestationConveyancePreferenceA = AttestationConveyancePreference.NONE;
            }
        } else {
            attestationConveyancePreferenceA = null;
        }
        return new PublicKeyCredentialCreationOptions(publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, bArrC, arrayList4, dValueOf, arrayList, authenticatorSelectionCriteria, null, null, attestationConveyancePreferenceA == null ? null : attestationConveyancePreferenceA.a, authenticationExtensions, null, null);
    }

    public final boolean equals(Object obj) {
        List list;
        if (!(obj instanceof PublicKeyCredentialCreationOptions)) {
            return false;
        }
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
        List list2 = publicKeyCredentialCreationOptions.d;
        List list3 = publicKeyCredentialCreationOptions.f;
        if (lmf.a(this.a, publicKeyCredentialCreationOptions.a) && lmf.a(this.b, publicKeyCredentialCreationOptions.b) && Arrays.equals(this.c, publicKeyCredentialCreationOptions.c) && lmf.a(this.e, publicKeyCredentialCreationOptions.e)) {
            List list4 = this.d;
            if (list4.containsAll(list2) && list2.containsAll(list4) && ((((list = this.f) == null && list3 == null) || (list != null && list3 != null && list.containsAll(list3) && list3.containsAll(list))) && lmf.a(this.g, publicKeyCredentialCreationOptions.g) && lmf.a(this.X, publicKeyCredentialCreationOptions.X) && lmf.a(this.Y, publicKeyCredentialCreationOptions.Y) && lmf.a(this.Z, publicKeyCredentialCreationOptions.Z) && lmf.a(this.y1, publicKeyCredentialCreationOptions.y1) && lmf.a(this.z1, publicKeyCredentialCreationOptions.z1))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, this.z1});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        String strD = ite.d(this.c);
        String strValueOf3 = String.valueOf(this.d);
        String strValueOf4 = String.valueOf(this.f);
        String strValueOf5 = String.valueOf(this.g);
        String strValueOf6 = String.valueOf(this.Y);
        String strValueOf7 = String.valueOf(this.Z);
        String strValueOf8 = String.valueOf(this.y1);
        StringBuilder sbO = ch0.o("PublicKeyCredentialCreationOptions{\n rp=", strValueOf, ", \n user=", strValueOf2, ", \n challenge=");
        qq6.o(sbO, strD, ", \n parameters=", strValueOf3, ", \n timeoutSeconds=");
        sbO.append(this.e);
        sbO.append(", \n excludeList=");
        sbO.append(strValueOf4);
        sbO.append(", \n authenticatorSelection=");
        sbO.append(strValueOf5);
        sbO.append(", \n requestId=");
        sbO.append(this.X);
        sbO.append(", \n tokenBinding=");
        sbO.append(strValueOf6);
        sbO.append(", \n attestationConveyancePreference=");
        return qq6.j(sbO, strValueOf7, ", \n authenticationExtensions=", strValueOf8, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.k(parcel, 2, this.a, i, false);
        tmd.k(parcel, 3, this.b, i, false);
        tmd.c(parcel, 4, this.c, false);
        tmd.p(parcel, 5, this.d, false);
        tmd.d(parcel, 6, this.e);
        tmd.p(parcel, 7, this.f, false);
        tmd.k(parcel, 8, this.g, i, false);
        tmd.i(parcel, 9, this.X);
        tmd.k(parcel, 10, this.Y, i, false);
        AttestationConveyancePreference attestationConveyancePreference = this.Z;
        tmd.l(parcel, 11, attestationConveyancePreference == null ? null : attestationConveyancePreference.a, false);
        tmd.k(parcel, 12, this.y1, i, false);
        tmd.l(parcel, 13, this.z1, false);
        tmd.k(parcel, 14, this.A1, i, false);
        tmd.t(parcel, iS);
    }

    public PublicKeyCredentialCreationOptions(String str) {
        try {
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptionsA = a(new JSONObject(str));
            this.a = publicKeyCredentialCreationOptionsA.a;
            this.b = publicKeyCredentialCreationOptionsA.b;
            this.c = publicKeyCredentialCreationOptionsA.c;
            this.d = publicKeyCredentialCreationOptionsA.d;
            this.e = publicKeyCredentialCreationOptionsA.e;
            this.f = publicKeyCredentialCreationOptionsA.f;
            this.g = publicKeyCredentialCreationOptionsA.g;
            this.X = publicKeyCredentialCreationOptionsA.X;
            this.Y = publicKeyCredentialCreationOptionsA.Y;
            this.Z = publicKeyCredentialCreationOptionsA.Z;
            this.y1 = publicKeyCredentialCreationOptionsA.y1;
            this.z1 = str;
        } catch (JSONException e) {
            s16.t(e);
            throw null;
        }
    }
}
