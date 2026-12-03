package com.pickle.client.app.auth;

import android.os.Bundle;
import com.stytch.sdk.consumer.StytchClient;
import defpackage.g23;
import defpackage.m7f;
import defpackage.wye;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class GoogleOAuthActivity extends g23 {
    public static final /* synthetic */ int b = 0;
    public boolean a;

    @Override // defpackage.g23, defpackage.f23, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            finish();
            return;
        }
        StytchClient.getOauth().setOAuthReceiverActivity(this);
        this.a = true;
        wye.e(m7f.b(this), null, null, new b(this, null), 3);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (this.a) {
            StytchClient.getOauth().setOAuthReceiverActivity(null);
        }
        super.onDestroy();
    }
}
