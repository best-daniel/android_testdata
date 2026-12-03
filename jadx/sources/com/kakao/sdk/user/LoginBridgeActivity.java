package com.kakao.sdk.user;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.fragment.app.j;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.common.model.AuthError;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import com.kakao.sdk.user.model.AccountLoginParams;
import com.kakao.sdk.user.model.LoginUiMode;
import defpackage.ao6;
import defpackage.bka;
import defpackage.ev9;
import defpackage.gze;
import defpackage.ji7;
import defpackage.k5;
import defpackage.kw;
import defpackage.mo0;
import defpackage.mq6;
import defpackage.mvd;
import defpackage.xub;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class LoginBridgeActivity extends kw {
    public static final /* synthetic */ int Y = 0;
    public boolean X;
    public AccountLoginParams b;
    public String c;
    public ArrayList d;
    public ArrayList e;
    public LoginUiMode f = LoginUiMode.AUTO;
    public ResultReceiver g;

    public final void j(OAuthToken oAuthToken, Throwable th) {
        if (this.X) {
            return;
        }
        this.X = true;
        if (oAuthToken != null) {
            Bundle bundle = new Bundle();
            ao6 ao6Var = mq6.a;
            ao6Var.getClass();
            bundle.putString("key_oauth_token", ao6Var.d(OAuthToken.Companion.serializer(), oAuthToken));
            ResultReceiver resultReceiver = this.g;
            if (resultReceiver != null) {
                resultReceiver.send(200, bundle);
                return;
            }
            return;
        }
        if (th != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("key_error_type", th.getClass().getName());
            if (th instanceof AuthError) {
                ao6 ao6Var2 = mq6.a;
                ao6Var2.getClass();
                bundle2.putSerializable("key_error", ao6Var2.d(AuthError.Companion.serializer(), th));
            } else if (th instanceof ClientError) {
                bundle2.putSerializable("key_error_cause", ((ClientError) th).d());
                bundle2.putString("key_error_message", th.getMessage());
            } else {
                bundle2.putString("key_error_message", th.getMessage());
            }
            ResultReceiver resultReceiver2 = this.g;
            if (resultReceiver2 != null) {
                resultReceiver2.send(400, bundle2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    @Override // androidx.fragment.app.g, defpackage.g23, defpackage.f23, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object parcelableExtra;
        Object ev9Var;
        LoginUiMode loginUiMode;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (Build.VERSION.SDK_INT >= 34) {
            parcelableExtra = k5.e(intent);
        } else {
            parcelableExtra = intent.getParcelableExtra("extra_account_params");
            if (!AccountLoginParams.class.isInstance(parcelableExtra)) {
                parcelableExtra = null;
            }
        }
        this.b = (AccountLoginParams) parcelableExtra;
        this.c = getIntent().getStringExtra("extra_nonce");
        String stringExtra = getIntent().getStringExtra("extra_ui_mode");
        if (stringExtra != null) {
            try {
                ev9Var = LoginUiMode.valueOf(stringExtra);
            } catch (Throwable th) {
                ev9Var = new ev9(th);
            }
            Object obj = LoginUiMode.AUTO;
            if (ev9Var instanceof ev9) {
                ev9Var = obj;
            }
            loginUiMode = (LoginUiMode) ev9Var;
            if (loginUiMode == null) {
                loginUiMode = LoginUiMode.AUTO;
            }
        } else {
            loginUiMode = LoginUiMode.AUTO;
        }
        this.f = loginUiMode;
        this.d = getIntent().getStringArrayListExtra("extra_channel_public_ids");
        this.e = getIntent().getStringArrayListExtra("extra_service_terms");
        Bundle bundleExtra = getIntent().getBundleExtra("key.bundle");
        ResultReceiver resultReceiver = bundleExtra != null ? (ResultReceiver) gze.e(bundleExtra, "key.result.receiver", ResultReceiver.class) : null;
        this.g = resultReceiver;
        if (resultReceiver == null) {
            xub xubVar = bka.d;
            mvd.g("LoginBridgeActivity started without ResultReceiver, finishing");
            finish();
            return;
        }
        if (bundle == null) {
            LoginUiMode loginUiMode2 = this.f;
            loginUiMode2.getClass();
            ji7 ji7Var = new ji7();
            Bundle bundle2 = new Bundle();
            bundle2.putString("arg_ui_mode", loginUiMode2.name());
            ji7Var.O(bundle2);
            j supportFragmentManager = getSupportFragmentManager();
            ji7Var.x2 = false;
            ji7Var.y2 = true;
            supportFragmentManager.getClass();
            mo0 mo0Var = new mo0(supportFragmentManager);
            mo0Var.p = true;
            mo0Var.f(0, ji7Var, null, 1);
            mo0Var.d(false);
        }
    }

    @Override // defpackage.kw, androidx.fragment.app.g, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (isChangingConfigurations()) {
            return;
        }
        xub xubVar = bka.d;
        mvd.c("Activity destroying, cleaning up");
        if (!this.X && this.g != null) {
            j(null, new ClientError(ClientErrorCause.Cancelled, "Login canceled by user."));
        }
        finish();
    }
}
