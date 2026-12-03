package androidx.credentials.playservices;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.a;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import defpackage.brf;
import defpackage.c96;
import defpackage.cn5;
import defpackage.e9d;
import defpackage.j;
import defpackage.j48;
import defpackage.k9d;
import defpackage.lpc;
import defpackage.npf;
import defpackage.q8d;
import defpackage.r0d;
import defpackage.wg5;
import defpackage.wtc;
import defpackage.x95;
import defpackage.yu;
import defpackage.zx4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class HiddenActivity extends Activity {
    public static final /* synthetic */ int c = 0;
    public ResultReceiver a;
    public boolean b;

    public final void a(ResultReceiver resultReceiver, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", str2);
        resultReceiver.send(Integer.MAX_VALUE, bundle);
        finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", false);
        bundle.putInt("ACTIVITY_REQUEST_CODE", i);
        bundle.putParcelable("RESULT_DATA", intent);
        ResultReceiver resultReceiver = this.a;
        if (resultReceiver != null) {
            resultReceiver.send(i2, bundle);
        }
        this.b = false;
        finish();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final byte b = 0;
        overridePendingTransition(0, 0);
        String stringExtra = getIntent().getStringExtra("TYPE");
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("RESULT_RECEIVER");
        this.a = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        if (bundle != null) {
            this.b = bundle.getBoolean("androidx.credentials.playservices.AWAITING_RESULT", false);
        }
        if (this.b) {
            return;
        }
        if (stringExtra != null) {
            int i = 4;
            final int i2 = 2;
            final int i3 = 3;
            Task taskAddOnFailureListener = null;
            final int i4 = 1;
            switch (stringExtra.hashCode()) {
                case -441061071:
                    if (stringExtra.equals("BEGIN_SIGN_IN")) {
                        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (beginSignInRequest != null) {
                            q8d q8dVar = new q8d(this, new k9d());
                            a aVarA = BeginSignInRequest.GoogleIdTokenRequestOptions.a();
                            aVarA.a = false;
                            aVarA.a();
                            new BeginSignInRequest.PasskeysRequestOptions(null, false, null);
                            new BeginSignInRequest.PasskeyJsonRequestOptions(false, null);
                            BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptions = beginSignInRequest.b;
                            brf.h(googleIdTokenRequestOptions);
                            BeginSignInRequest.PasswordRequestOptions passwordRequestOptions = beginSignInRequest.a;
                            brf.h(passwordRequestOptions);
                            BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions = beginSignInRequest.f;
                            BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions = beginSignInRequest.g;
                            BeginSignInRequest beginSignInRequest2 = new BeginSignInRequest(passwordRequestOptions, googleIdTokenRequestOptions, q8dVar.l, beginSignInRequest.d, beginSignInRequest.e, passkeysRequestOptions, passkeyJsonRequestOptions, beginSignInRequest.X);
                            j jVarB = j.b();
                            jVarB.e = new Feature[]{new Feature("auth_api_credentials_begin_sign_in", 8L)};
                            jVarB.d = new wtc(q8dVar, beginSignInRequest2);
                            jVarB.c = false;
                            jVarB.b = 1553;
                            taskAddOnFailureListener = q8dVar.c(0, jVarB.a()).addOnSuccessListener(new x95(new cn5(this, intExtra, b), 5)).addOnFailureListener(new OnFailureListener(this) { // from class: bn5
                                public final /* synthetic */ HiddenActivity b;

                                {
                                    this.b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception exc) {
                                    String str;
                                    String str2;
                                    int i5 = i3;
                                    HiddenActivity hiddenActivity = this.b;
                                    switch (i5) {
                                        case 0:
                                            int i6 = HiddenActivity.c;
                                            exc.getClass();
                                            str = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            ResultReceiver resultReceiver2 = hiddenActivity.a;
                                            resultReceiver2.getClass();
                                            hiddenActivity.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + exc.getMessage());
                                            break;
                                        case 1:
                                            int i7 = HiddenActivity.c;
                                            exc.getClass();
                                            str = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            ResultReceiver resultReceiver3 = hiddenActivity.a;
                                            resultReceiver3.getClass();
                                            hiddenActivity.a(resultReceiver3, str, "During save password, found password failure response from one tap " + exc.getMessage());
                                            break;
                                        case 2:
                                            int i8 = HiddenActivity.c;
                                            exc.getClass();
                                            str2 = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            ResultReceiver resultReceiver4 = hiddenActivity.a;
                                            resultReceiver4.getClass();
                                            hiddenActivity.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + exc.getMessage());
                                            break;
                                        default:
                                            int i9 = HiddenActivity.c;
                                            exc.getClass();
                                            str2 = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            ResultReceiver resultReceiver5 = hiddenActivity.a;
                                            resultReceiver5.getClass();
                                            hiddenActivity.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + exc.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.i("HiddenActivity", "During begin sign in, params is null, nothing to launch for begin sign in");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 15545322:
                    if (stringExtra.equals("CREATE_PUBLIC_KEY_CREDENTIAL")) {
                        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra2 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (publicKeyCredentialCreationOptions != null) {
                            c96 c96Var = zx4.l;
                            j48 j48Var = new j48(13, b);
                            Looper mainLooper = getMainLooper();
                            brf.i(mainLooper, "Looper must not be null.");
                            zx4 zx4Var = new zx4(this, this, c96Var, yu.h, new wg5(j48Var, mainLooper));
                            j jVarB2 = j.b();
                            jVarB2.d = new r0d(zx4Var, publicKeyCredentialCreationOptions, i);
                            jVarB2.b = 5407;
                            taskAddOnFailureListener = zx4Var.c(0, jVarB2.a()).addOnSuccessListener(new x95(new cn5(this, intExtra2, i2), i2)).addOnFailureListener(new OnFailureListener(this) { // from class: bn5
                                public final /* synthetic */ HiddenActivity b;

                                {
                                    this.b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception exc) {
                                    String str;
                                    String str2;
                                    int i5 = b;
                                    HiddenActivity hiddenActivity = this.b;
                                    switch (i5) {
                                        case 0:
                                            int i6 = HiddenActivity.c;
                                            exc.getClass();
                                            str = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            ResultReceiver resultReceiver2 = hiddenActivity.a;
                                            resultReceiver2.getClass();
                                            hiddenActivity.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + exc.getMessage());
                                            break;
                                        case 1:
                                            int i7 = HiddenActivity.c;
                                            exc.getClass();
                                            str = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            ResultReceiver resultReceiver3 = hiddenActivity.a;
                                            resultReceiver3.getClass();
                                            hiddenActivity.a(resultReceiver3, str, "During save password, found password failure response from one tap " + exc.getMessage());
                                            break;
                                        case 2:
                                            int i8 = HiddenActivity.c;
                                            exc.getClass();
                                            str2 = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            ResultReceiver resultReceiver4 = hiddenActivity.a;
                                            resultReceiver4.getClass();
                                            hiddenActivity.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + exc.getMessage());
                                            break;
                                        default:
                                            int i9 = HiddenActivity.c;
                                            exc.getClass();
                                            str2 = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            ResultReceiver resultReceiver5 = hiddenActivity.a;
                                            resultReceiver5.getClass();
                                            hiddenActivity.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + exc.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.w("HiddenActivity", "During create public key credential, request is null, so nothing to launch for public key credentials");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1246634622:
                    if (stringExtra.equals("CREATE_PASSWORD")) {
                        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra3 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (savePasswordRequest != null) {
                            q8d q8dVar2 = new q8d(this, new e9d());
                            SavePasswordRequest savePasswordRequest2 = new SavePasswordRequest(savePasswordRequest.a, q8dVar2.l, savePasswordRequest.c);
                            j jVarB3 = j.b();
                            jVarB3.e = new Feature[]{npf.b};
                            jVarB3.d = new r0d(q8dVar2, savePasswordRequest2, i3);
                            jVarB3.c = false;
                            jVarB3.b = 1536;
                            taskAddOnFailureListener = q8dVar2.c(0, jVarB3.a()).addOnSuccessListener(new x95(new cn5(this, intExtra3, i4), i3)).addOnFailureListener(new OnFailureListener(this) { // from class: bn5
                                public final /* synthetic */ HiddenActivity b;

                                {
                                    this.b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception exc) {
                                    String str;
                                    String str2;
                                    int i5 = i4;
                                    HiddenActivity hiddenActivity = this.b;
                                    switch (i5) {
                                        case 0:
                                            int i6 = HiddenActivity.c;
                                            exc.getClass();
                                            str = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            ResultReceiver resultReceiver2 = hiddenActivity.a;
                                            resultReceiver2.getClass();
                                            hiddenActivity.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + exc.getMessage());
                                            break;
                                        case 1:
                                            int i7 = HiddenActivity.c;
                                            exc.getClass();
                                            str = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            ResultReceiver resultReceiver3 = hiddenActivity.a;
                                            resultReceiver3.getClass();
                                            hiddenActivity.a(resultReceiver3, str, "During save password, found password failure response from one tap " + exc.getMessage());
                                            break;
                                        case 2:
                                            int i8 = HiddenActivity.c;
                                            exc.getClass();
                                            str2 = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            ResultReceiver resultReceiver4 = hiddenActivity.a;
                                            resultReceiver4.getClass();
                                            hiddenActivity.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + exc.getMessage());
                                            break;
                                        default:
                                            int i9 = HiddenActivity.c;
                                            exc.getClass();
                                            str2 = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            ResultReceiver resultReceiver5 = hiddenActivity.a;
                                            resultReceiver5.getClass();
                                            hiddenActivity.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + exc.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.i("HiddenActivity", "During save password, params is null, nothing to launch for create password");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1980564212:
                    if (stringExtra.equals("SIGN_IN_INTENT")) {
                        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra4 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (getSignInIntentRequest != null) {
                            q8d q8dVar3 = new q8d(this, new k9d());
                            String str = getSignInIntentRequest.a;
                            brf.h(str);
                            String str2 = getSignInIntentRequest.d;
                            GetSignInIntentRequest getSignInIntentRequest2 = new GetSignInIntentRequest(str, getSignInIntentRequest.b, q8dVar3.l, str2, getSignInIntentRequest.e, getSignInIntentRequest.f);
                            j jVarB4 = j.b();
                            jVarB4.e = new Feature[]{npf.c};
                            jVarB4.d = new lpc(q8dVar3, getSignInIntentRequest2, 7);
                            jVarB4.b = 1555;
                            taskAddOnFailureListener = q8dVar3.c(0, jVarB4.a()).addOnSuccessListener(new x95(new cn5(this, intExtra4, i3), i)).addOnFailureListener(new OnFailureListener(this) { // from class: bn5
                                public final /* synthetic */ HiddenActivity b;

                                {
                                    this.b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception exc) {
                                    String str3;
                                    String str4;
                                    int i5 = i2;
                                    HiddenActivity hiddenActivity = this.b;
                                    switch (i5) {
                                        case 0:
                                            int i6 = HiddenActivity.c;
                                            exc.getClass();
                                            str3 = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            ResultReceiver resultReceiver2 = hiddenActivity.a;
                                            resultReceiver2.getClass();
                                            hiddenActivity.a(resultReceiver2, str3, "During create public key credential, fido registration failure: " + exc.getMessage());
                                            break;
                                        case 1:
                                            int i7 = HiddenActivity.c;
                                            exc.getClass();
                                            str3 = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            ResultReceiver resultReceiver3 = hiddenActivity.a;
                                            resultReceiver3.getClass();
                                            hiddenActivity.a(resultReceiver3, str3, "During save password, found password failure response from one tap " + exc.getMessage());
                                            break;
                                        case 2:
                                            int i8 = HiddenActivity.c;
                                            exc.getClass();
                                            str4 = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            ResultReceiver resultReceiver4 = hiddenActivity.a;
                                            resultReceiver4.getClass();
                                            hiddenActivity.a(resultReceiver4, str4, "During get sign-in intent, failure response from one tap: " + exc.getMessage());
                                            break;
                                        default:
                                            int i9 = HiddenActivity.c;
                                            exc.getClass();
                                            str4 = ((exc instanceof ApiException) && dj3.b.contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            ResultReceiver resultReceiver5 = hiddenActivity.a;
                                            resultReceiver5.getClass();
                                            hiddenActivity.a(resultReceiver5, str4, "During begin sign in, failure response from one tap: " + exc.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.i("HiddenActivity", "During get sign-in intent, params is null, nothing to launch for get sign-in intent");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
        Log.w("HiddenActivity", "Activity handed an unsupported type");
        finish();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        bundle.putBoolean("androidx.credentials.playservices.AWAITING_RESULT", this.b);
        super.onSaveInstanceState(bundle);
    }
}
