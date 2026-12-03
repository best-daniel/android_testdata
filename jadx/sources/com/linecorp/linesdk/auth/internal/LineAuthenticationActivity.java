package com.linecorp.linesdk.auth.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.auth.LineAuthenticationConfig;
import com.linecorp.linesdk.auth.LineAuthenticationParams;
import com.linecorp.linesdk.auth.LineLoginResult;
import com.linecorp.linesdk.internal.pkce.PKCECode;
import com.pickle.client.R;
import defpackage.m30;
import defpackage.nob;
import defpackage.v37;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class LineAuthenticationActivity extends Activity {
    public static final /* synthetic */ int d = 0;
    public boolean a = false;
    public LineAuthenticationStatus b;
    public d c;

    public final void a(LineLoginResult lineLoginResult) {
        LineAuthenticationStatus lineAuthenticationStatus = this.b;
        if (lineAuthenticationStatus == null) {
            finish();
            return;
        }
        int i = lineAuthenticationStatus.e;
        if ((i != 2 || this.a) && i != 4) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("authentication_result", lineLoginResult);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.b.e == 2) {
            d dVar = this.c;
            if (i != 3) {
                dVar.getClass();
            } else {
                if (dVar.h.e == 3) {
                    return;
                }
                new Handler(Looper.getMainLooper()).postDelayed(new c(dVar), 1000L);
            }
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        LineAuthenticationStatus lineAuthenticationStatus;
        super.onCreate(bundle);
        setContentView(R.layout.linesdk_activity_lineauthentication);
        Intent intent = getIntent();
        Uri data = intent.getData();
        if (data != null && data.getScheme().equals("lineauth")) {
            d.i = intent;
            finish();
            return;
        }
        LineAuthenticationConfig lineAuthenticationConfig = (LineAuthenticationConfig) intent.getParcelableExtra("authentication_config");
        LineAuthenticationParams lineAuthenticationParams = (LineAuthenticationParams) intent.getParcelableExtra("authentication_params");
        if (lineAuthenticationConfig == null || lineAuthenticationParams == null) {
            a(LineLoginResult.b("The requested parameter is illegal."));
            return;
        }
        if (bundle == null || (lineAuthenticationStatus = (LineAuthenticationStatus) bundle.getParcelable("authentication_status")) == null) {
            lineAuthenticationStatus = new LineAuthenticationStatus();
        }
        this.b = lineAuthenticationStatus;
        this.c = new d(this, lineAuthenticationConfig, lineAuthenticationStatus, lineAuthenticationParams);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (this.b.e == 2) {
            this.c.a(intent);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        int i = this.b.e;
        if (i == 1) {
            d dVar = this.c;
            LineAuthenticationActivity lineAuthenticationActivity = dVar.a;
            LineAuthenticationStatus lineAuthenticationStatus = dVar.h;
            lineAuthenticationStatus.e = 2;
            PKCECode pKCECode = new PKCECode(nob.a(64));
            lineAuthenticationStatus.a = pKCECode;
            try {
                m30 m30VarA = dVar.e.a(lineAuthenticationActivity, dVar.b, pKCECode, dVar.g);
                Bundle bundle = (Bundle) m30VarA.d;
                Intent intent = (Intent) m30VarA.c;
                if (m30VarA.b) {
                    lineAuthenticationActivity.startActivity(intent, bundle);
                } else {
                    lineAuthenticationActivity.startActivityForResult(intent, 3, bundle);
                }
                lineAuthenticationStatus.b = (String) m30VarA.e;
            } catch (ActivityNotFoundException e) {
                lineAuthenticationStatus.e = 4;
                lineAuthenticationActivity.a(LineLoginResult.a(v37.f, new LineApiError(e, 1)));
            }
        } else if (i != 3) {
            d dVar2 = this.c;
            dVar2.getClass();
            new Handler(Looper.getMainLooper()).postDelayed(new c(dVar2), 1000L);
        }
        this.a = false;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("authentication_status", this.b);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.a = true;
    }
}
