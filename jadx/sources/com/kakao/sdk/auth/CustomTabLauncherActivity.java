package com.kakao.sdk.auth;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import defpackage.am3;
import defpackage.bka;
import defpackage.gze;
import defpackage.kw;
import defpackage.lq6;
import defpackage.m6f;
import defpackage.mvd;
import defpackage.pz0;
import defpackage.rg6;
import defpackage.xub;
import defpackage.zr2;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class CustomTabLauncherActivity extends kw {
    public static final /* synthetic */ int g = 0;
    public ResultReceiver b;
    public Uri c;
    public boolean d;
    public lq6 e;
    public Handler f;

    public final void j(Uri uri) {
        try {
            uri.getClass();
            zr2 zr2Var = new zr2(4);
            Intent intent = (Intent) zr2Var.b;
            intent.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
            intent.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", 1);
            pz0 pz0VarQ = zr2Var.q();
            Intent intent2 = (Intent) pz0VarQ.b;
            intent2.setData(uri);
            startActivity(intent2, (Bundle) pz0VarQ.c);
        } catch (ActivityNotFoundException e) {
            xub xubVar = bka.d;
            mvd.g(e);
            k(new ClientError(ClientErrorCause.NotSupported, "No browser has been installed on a device."));
        }
    }

    public final void k(ClientError clientError) {
        ResultReceiver resultReceiver = this.b;
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("key.exception", clientError);
            resultReceiver.send(0, bundle);
        }
        finish();
    }

    @Override // androidx.fragment.app.g, defpackage.g23, defpackage.f23, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        super.onCreate(bundle);
        Intent intent = getIntent();
        intent.getClass();
        try {
            Bundle extras = intent.getExtras();
            if (extras != null && (bundle2 = extras.getBundle("key.bundle")) != null) {
                ResultReceiver resultReceiver = (ResultReceiver) gze.e(bundle2, "key.result.receiver", ResultReceiver.class);
                if (resultReceiver == null) {
                    throw new IllegalStateException();
                }
                this.b = resultReceiver;
                Uri uri = (Uri) gze.e(bundle2, "key.full_authorize_uri", Uri.class);
                if (uri == null) {
                    throw new IllegalStateException();
                }
                this.c = uri;
            }
            this.f = new Handler(Looper.getMainLooper(), new am3(this, 0));
        } catch (Throwable th) {
            xub xubVar = bka.d;
            mvd.d(th);
            ClientError clientError = new ClientError(ClientErrorCause.Unknown);
            clientError.initCause(th);
            k(clientError);
        }
    }

    @Override // defpackage.kw, androidx.fragment.app.g, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        lq6 lq6Var = this.e;
        if (lq6Var != null) {
            unbindService(lq6Var);
        }
    }

    @Override // defpackage.g23, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Handler handler;
        super.onNewIntent(intent);
        xub xubVar = bka.d;
        mvd.f("onNewIntent");
        setIntent(intent);
        Handler handler2 = this.f;
        if (rg6.d(handler2 != null ? Boolean.valueOf(handler2.hasMessages(0)) : null, Boolean.TRUE) && (handler = this.f) != null) {
            handler.removeMessages(0);
        }
        this.f = null;
        Uri data = intent.getData();
        if (data != null) {
            ResultReceiver resultReceiver = this.b;
            if (resultReceiver != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("key.url", data);
                resultReceiver.send(-1, bundle);
            }
            finish();
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onRestoreInstanceState(bundle);
        this.d = bundle.getBoolean("key.customtabs.opened", this.d);
    }

    @Override // androidx.fragment.app.g, android.app.Activity
    public final void onResume() {
        Handler handler;
        super.onResume();
        if (this.d) {
            xub xubVar = bka.d;
            mvd.f("trigger delay message");
            Handler handler2 = this.f;
            if (!rg6.d(handler2 != null ? Boolean.valueOf(handler2.hasMessages(0)) : null, Boolean.FALSE) || (handler = this.f) == null) {
                return;
            }
            handler.sendEmptyMessageDelayed(0, 100L);
            return;
        }
        this.d = true;
        Uri uri = this.c;
        if (uri == null) {
            k(new ClientError(ClientErrorCause.IllegalState, "url has been not initialized."));
            return;
        }
        xub xubVar2 = bka.d;
        mvd.f("Authorize Uri: " + uri);
        try {
            lq6 lq6VarJ = m6f.j(this, uri);
            this.e = lq6VarJ;
            if (lq6VarJ == null) {
                mvd.f("try to open chrome without service binding");
                j(uri);
            }
        } catch (UnsupportedOperationException e) {
            xub xubVar3 = bka.d;
            mvd.g(e);
            j(uri);
        }
    }

    @Override // defpackage.g23, defpackage.f23, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("key.customtabs.opened", this.d);
    }
}
