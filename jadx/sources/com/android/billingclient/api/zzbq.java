package com.android.billingclient.api;

import android.os.Bundle;
import android.os.ResultReceiver;
import defpackage.z3e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzbq extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        if (bundle != null) {
            int i2 = z3e.a;
            bundle.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
            bundle.getString("IN_APP_MESSAGE_PURCHASE_TOKEN");
            bundle.getString("IN_APP_MESSAGE_PURCHASE_ID");
        }
        throw null;
    }
}
