package com.stytch.sdk.common.sso;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSOReceiverActivity extends Activity {
    public static final int $stable = 0;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        startActivity(SSOManagerActivity.Companion.createResponseHandlingIntent$sdk_release(this, getIntent().getData()));
        finish();
    }
}
