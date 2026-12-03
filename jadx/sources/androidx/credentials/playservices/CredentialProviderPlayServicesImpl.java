package androidx.credentials.playservices;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.CancellationSignal;
import android.util.Log;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import defpackage.bg9;
import defpackage.bj3;
import defpackage.brf;
import defpackage.ce5;
import defpackage.ch5;
import defpackage.cj3;
import defpackage.dg9;
import defpackage.dj3;
import defpackage.ee5;
import defpackage.g8a;
import defpackage.gh3;
import defpackage.gi3;
import defpackage.hj3;
import defpackage.i7d;
import defpackage.j;
import defpackage.jj3;
import defpackage.k9d;
import defpackage.kj3;
import defpackage.l79;
import defpackage.ni3;
import defpackage.npf;
import defpackage.o12;
import defpackage.pj3;
import defpackage.q8d;
import defpackage.qj3;
import defpackage.qo;
import defpackage.s16;
import defpackage.us2;
import defpackage.vi3;
import defpackage.w4c;
import defpackage.xi3;
import defpackage.yg5;
import defpackage.yi3;
import defpackage.zd5;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements yi3 {
    public static final pj3 Companion = new pj3();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private yg5 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = yg5.e;
    }

    private final int isGooglePlayServicesAvailable(Context context) {
        return this.googleApiAvailability.c(context, MIN_GMS_APK_VERSION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$0(Function1 function1, Object obj) {
        function1.getClass();
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$2(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, vi3 vi3Var, Exception exc) {
        credentialProviderPlayServicesImpl.getClass();
        executor.getClass();
        vi3Var.getClass();
        exc.getClass();
        pj3 pj3Var = Companion;
        cj3 cj3Var = new cj3(exc, executor, vi3Var);
        pj3Var.getClass();
        if (pj3.a(cancellationSignal)) {
            return;
        }
        cj3Var.invoke();
    }

    public final yg5 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    @Override // defpackage.yi3
    public boolean isAvailableOnDevice() {
        int iIsGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context);
        boolean z = iIsGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new ConnectionResult(iIsGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    @Override // defpackage.yi3
    public void onClearCredential(us2 us2Var, CancellationSignal cancellationSignal, Executor executor, vi3 vi3Var) {
        us2Var.getClass();
        executor.getClass();
        vi3Var.getClass();
        Companion.getClass();
        if (pj3.a(cancellationSignal)) {
            return;
        }
        Context context = this.context;
        brf.h(context);
        q8d q8dVar = new q8d(context, new k9d());
        q8dVar.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = i7d.b;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((i7d) it.next()).getClass();
            s16.e();
            return;
        }
        ch5.a();
        j jVarB = j.b();
        jVarB.e = new Feature[]{npf.a};
        jVarB.d = new w4c(q8dVar, 9);
        jVarB.c = false;
        jVarB.b = 1554;
        q8dVar.c(1, jVarB.a()).addOnSuccessListener(new gh3(new qj3(cancellationSignal, executor, vi3Var), 12)).addOnFailureListener(new o12(this, cancellationSignal, executor, vi3Var, 2));
    }

    @Override // defpackage.yi3
    public void onCreateCredential(Context context, gi3 gi3Var, CancellationSignal cancellationSignal, Executor executor, vi3 vi3Var) {
        context.getClass();
        gi3Var.getClass();
        executor.getClass();
        vi3Var.getClass();
        Companion.getClass();
        if (pj3.a(cancellationSignal)) {
            return;
        }
        if (!(gi3Var instanceof ni3)) {
            g8a.r("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        kj3 kj3Var = new kj3(context);
        ni3 ni3Var = (ni3) gi3Var;
        kj3Var.g = cancellationSignal;
        kj3Var.e = vi3Var;
        kj3Var.f = executor;
        int i = 1;
        try {
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptionsD = kj3Var.d(ni3Var);
            if (pj3.a(cancellationSignal)) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
            intent.putExtra("REQUEST_TYPE", publicKeyCredentialCreationOptionsD);
            dj3.b(kj3Var.h, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
            try {
                context.startActivity(intent);
            } catch (Exception unused) {
                dj3.a(cancellationSignal, new qo(kj3Var, 8));
            }
        } catch (JSONException e) {
            dj3.a(cancellationSignal, new hj3(kj3Var, e, i));
        } catch (Throwable th) {
            dj3.a(cancellationSignal, new jj3(kj3Var, th, i));
        }
    }

    @Override // defpackage.yi3
    public void onGetCredential(Context context, zd5 zd5Var, CancellationSignal cancellationSignal, Executor executor, vi3 vi3Var) throws JSONException {
        context.getClass();
        zd5Var.getClass();
        List<xi3> list = zd5Var.a;
        executor.getClass();
        vi3Var.getClass();
        Companion.getClass();
        if (pj3.a(cancellationSignal)) {
            return;
        }
        for (xi3 xi3Var : list) {
        }
        bj3 bj3Var = new bj3(context);
        bj3Var.g = cancellationSignal;
        bj3Var.e = vi3Var;
        bj3Var.f = executor;
        Companion.getClass();
        if (pj3.a(cancellationSignal)) {
            return;
        }
        BeginSignInRequest.PasswordRequestOptions passwordRequestOptions = new BeginSignInRequest.PasswordRequestOptions(false);
        a aVarA = BeginSignInRequest.GoogleIdTokenRequestOptions.a();
        aVarA.a = false;
        BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptionsA = aVarA.a();
        BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions = new BeginSignInRequest.PasskeysRequestOptions(null, false, null);
        BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions = new BeginSignInRequest.PasskeyJsonRequestOptions(false, null);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions2 = passkeyJsonRequestOptions;
        boolean z = false;
        BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions2 = passkeysRequestOptions;
        BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptionsA2 = googleIdTokenRequestOptionsA;
        boolean z2 = false;
        for (xi3 xi3Var2 : list) {
            if ((xi3Var2 instanceof ee5) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = dg9.a;
                    passkeyJsonRequestOptions2 = new BeginSignInRequest.PasskeyJsonRequestOptions(true, ((ee5) xi3Var2).f);
                } else {
                    LinkedHashMap linkedHashMap2 = dg9.a;
                    JSONObject jSONObject = new JSONObject(((ee5) xi3Var2).f);
                    String strOptString = jSONObject.optString("rpId", "");
                    strOptString.getClass();
                    if (strOptString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    passkeysRequestOptions2 = new BeginSignInRequest.PasskeysRequestOptions(strOptString, true, bg9.a(jSONObject));
                }
                z = true;
            } else if (xi3Var2 instanceof ce5) {
                ce5 ce5Var = (ce5) xi3Var2;
                a aVarA2 = BeginSignInRequest.GoogleIdTokenRequestOptions.a();
                aVarA2.c = ce5Var.g;
                String str = ce5Var.f;
                brf.e(str);
                aVarA2.b = str;
                aVarA2.a = true;
                googleIdTokenRequestOptionsA2 = aVarA2.a();
                z2 = z2 || ce5Var.h;
            }
        }
        BeginSignInRequest beginSignInRequest = new BeginSignInRequest(passwordRequestOptions, googleIdTokenRequestOptionsA2, null, z2, 0, passkeysRequestOptions2, passkeyJsonRequestOptions2, j > 241217000 ? zd5Var.b : false);
        Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
        intent.putExtra("REQUEST_TYPE", beginSignInRequest);
        dj3.b(bj3Var.h, intent, "BEGIN_SIGN_IN");
        try {
            context.startActivity(intent);
        } catch (Exception unused) {
            dj3.a(cancellationSignal, new qo(bj3Var, 7));
        }
    }

    public void onPrepareCredential(zd5 zd5Var, CancellationSignal cancellationSignal, Executor executor, vi3 vi3Var) {
        zd5Var.getClass();
        executor.getClass();
        vi3Var.getClass();
    }

    public final void setGoogleApiAvailability(yg5 yg5Var) {
        yg5Var.getClass();
        this.googleApiAvailability = yg5Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    public void onGetCredential(Context context, l79 l79Var, CancellationSignal cancellationSignal, Executor executor, vi3 vi3Var) {
        context.getClass();
        throw null;
    }
}
