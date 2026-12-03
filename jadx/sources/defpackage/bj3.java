package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.GetCredentialInterruptedException;
import androidx.credentials.exceptions.GetCredentialUnknownException;
import androidx.credentials.exceptions.publickeycredential.GetPublicKeyCredentialDomException;
import androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$resultReceiver$1;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import defpackage.bj3;
import defpackage.brf;
import defpackage.dj3;
import defpackage.fi;
import defpackage.k9d;
import defpackage.oo9;
import defpackage.q8d;
import defpackage.rk;
import defpackage.v22;
import defpackage.wkf;
import defpackage.zi3;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bj3 extends dj3 {
    public final Context d;
    public vi3 e;
    public Executor f;
    public CancellationSignal g;
    public final CredentialProviderBeginSignInController$resultReceiver$1 h;

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$resultReceiver$1] */
    public bj3(Context context) {
        context.getClass();
        this.d = context;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.h = new ResultReceiver(handler) { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$resultReceiver$1
            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i, Bundle bundle) {
                bundle.getClass();
                v22 v22Var = new v22(2, dj3.a, zi3.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, 1);
                bj3 bj3Var = this.a;
                if (dj3.c(bundle, v22Var, bj3Var.f(), bj3Var.e(), bj3Var.g)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) bundle.getParcelable("RESULT_DATA");
                int i3 = dj3.c;
                if (i2 != i3) {
                    Log.w("BeginSignIn", "Returned request code " + i3 + " which  does not match what was given " + i2);
                    return;
                }
                int i4 = 9;
                fi fiVar = new fi(bj3Var, i4);
                CancellationSignal cancellationSignal = bj3Var.g;
                if (i != -1) {
                    oo9 oo9Var = new oo9();
                    oo9Var.a = new GetCredentialUnknownException(wkf.d(i));
                    if (i == 0) {
                        oo9Var.a = new GetCredentialCancellationException("activity is cancelled by the user.");
                    }
                    dj3.a(cancellationSignal, new rk(11, fiVar, oo9Var));
                    return;
                }
                try {
                    Context context2 = bj3Var.d;
                    brf.h(context2);
                    new q8d(context2, new k9d());
                    dj3.a(bj3Var.g, new rk(6, bj3Var, bj3Var.d(q8d.d(intent))));
                } catch (GetCredentialException e) {
                    dj3.a(bj3Var.g, new rk(8, bj3Var, e));
                } catch (ApiException e2) {
                    oo9 oo9Var2 = new oo9();
                    oo9Var2.a = new GetCredentialUnknownException(e2.getMessage());
                    if (e2.getStatusCode() == 16) {
                        oo9Var2.a = new GetCredentialCancellationException(e2.getMessage());
                    } else if (dj3.b.contains(Integer.valueOf(e2.getStatusCode()))) {
                        oo9Var2.a = new GetCredentialInterruptedException(e2.getMessage());
                    }
                    dj3.a(bj3Var.g, new rk(7, bj3Var, oo9Var2));
                } catch (Throwable th) {
                    dj3.a(bj3Var.g, new rk(i4, bj3Var, new GetCredentialUnknownException(th.getMessage())));
                }
            }
        };
    }

    public final ae5 d(SignInCredential signInCredential) throws GetCredentialCancellationException, GetPublicKeyCredentialDomException, GetCredentialUnknownException {
        Object obj;
        String string;
        a5 ag9Var;
        PublicKeyCredential publicKeyCredential = signInCredential.Y;
        String str = signInCredential.g;
        String str2 = signInCredential.a;
        String str3 = signInCredential.f;
        boolean z = true;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            ag9Var = new sl3(str3, bundle, 1);
        } else {
            dh5 dh5Var = null;
            JSONObject jSONObject = null;
            if (str != null) {
                str2.getClass();
                String str4 = signInCredential.b;
                String str5 = str4 != null ? str4 : null;
                String str6 = signInCredential.c;
                String str7 = str6 != null ? str6 : null;
                String str8 = signInCredential.d;
                String str9 = str8 != null ? str8 : null;
                String str10 = signInCredential.X;
                String str11 = str10 != null ? str10 : null;
                Uri uri = signInCredential.e;
                dh5Var = new dh5(str2, str, str5, str9, str7, uri != null ? uri : null, str11);
            } else if (publicKeyCredential != null) {
                AuthenticatorErrorResponse authenticatorErrorResponse = publicKeyCredential.f;
                AuthenticatorAssertionResponse authenticatorAssertionResponse = publicKeyCredential.e;
                AuthenticatorAttestationResponse authenticatorAttestationResponse = publicKeyCredential.d;
                LinkedHashMap linkedHashMap = dg9.a;
                JSONObject jSONObject2 = new JSONObject();
                if (authenticatorAttestationResponse != null) {
                    obj = authenticatorAttestationResponse;
                } else if (authenticatorAssertionResponse != null) {
                    obj = authenticatorAssertionResponse;
                } else {
                    if (authenticatorErrorResponse == null) {
                        oq3.j("No response set.");
                        return null;
                    }
                    obj = authenticatorErrorResponse;
                }
                if (obj instanceof AuthenticatorErrorResponse) {
                    AuthenticatorErrorResponse authenticatorErrorResponse2 = (AuthenticatorErrorResponse) obj;
                    ErrorCode errorCode = authenticatorErrorResponse2.a;
                    errorCode.getClass();
                    String str12 = authenticatorErrorResponse2.b;
                    a1 a1Var = (a1) dg9.a.get(errorCode);
                    if (a1Var == null) {
                        throw new GetPublicKeyCredentialDomException(new a1(26), ch0.i("unknown fido gms exception - ", str12));
                    }
                    if (errorCode == ErrorCode.NOT_ALLOWED_ERR && str12 != null && sob.z(str12, "Unable to get sync account", false)) {
                        throw new GetCredentialCancellationException("Passkey retrieval was cancelled by the user.");
                    }
                    throw new GetPublicKeyCredentialDomException(a1Var, str12);
                }
                if (obj instanceof AuthenticatorAssertionResponse) {
                    try {
                        sxe sxeVar = publicKeyCredential.c;
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            if (sxeVar != null && sxeVar.o().length > 0) {
                                jSONObject3.put("rawId", ite.d(sxeVar.o()));
                            }
                            String str13 = publicKeyCredential.X;
                            if (str13 != null) {
                                jSONObject3.put("authenticatorAttachment", str13);
                            }
                            String str14 = publicKeyCredential.b;
                            if (str14 != null && authenticatorErrorResponse == null) {
                                jSONObject3.put("type", str14);
                            }
                            String str15 = publicKeyCredential.a;
                            if (str15 != null) {
                                jSONObject3.put("id", str15);
                            }
                            String str16 = "response";
                            if (authenticatorAssertionResponse != null) {
                                jSONObject = authenticatorAssertionResponse.a();
                            } else if (authenticatorAttestationResponse != null) {
                                jSONObject = authenticatorAttestationResponse.a();
                            } else {
                                if (authenticatorErrorResponse != null) {
                                    try {
                                        jSONObject = new JSONObject();
                                        jSONObject.put("code", authenticatorErrorResponse.a.a);
                                        String str17 = authenticatorErrorResponse.b;
                                        if (str17 != null) {
                                            jSONObject.put("message", str17);
                                        }
                                        str16 = "error";
                                    } catch (JSONException e) {
                                        throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e);
                                    }
                                }
                                z = false;
                            }
                            if (jSONObject != null) {
                                jSONObject3.put(str16, jSONObject);
                            }
                            AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = publicKeyCredential.g;
                            if (authenticationExtensionsClientOutputs != null) {
                                jSONObject3.put("clientExtensionResults", authenticationExtensionsClientOutputs.a());
                            } else if (z) {
                                jSONObject3.put("clientExtensionResults", new JSONObject());
                            }
                            string = jSONObject3.toString();
                            string.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new GetCredentialUnknownException("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage());
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(obj.getClass().getName()));
                    string = jSONObject2.toString();
                    string.getClass();
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", string);
                ag9Var = new ag9(string, bundle2);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
            }
            ag9Var = dh5Var;
        }
        if (ag9Var != null) {
            return new ae5(ag9Var);
        }
        throw new GetCredentialUnknownException("When attempting to convert get response, null credential found");
    }

    public final vi3 e() {
        vi3 vi3Var = this.e;
        if (vi3Var != null) {
            return vi3Var;
        }
        rg6.l("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.f;
        if (executor != null) {
            return executor;
        }
        rg6.l("executor");
        throw null;
    }
}
