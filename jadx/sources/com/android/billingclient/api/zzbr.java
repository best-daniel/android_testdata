package com.android.billingclient.api;

import android.os.Bundle;
import android.os.ResultReceiver;
import defpackage.dwd;
import defpackage.h8f;
import defpackage.kme;
import defpackage.ns0;
import defpackage.ule;
import defpackage.z0;
import defpackage.z3e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzbr extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        z0 z0VarA = ns0.a();
        z0VarA.a = i;
        if (i == 0) {
            z0VarA.a();
            throw null;
        }
        if (bundle == null) {
            ns0 ns0Var = kme.a;
            throw null;
        }
        z0VarA.c = z3e.f("BillingClient", bundle);
        int i2 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
        int iB = i2 != 0 ? dwd.b(i2) : 23;
        ns0 ns0VarA = z0VarA.a();
        String string = bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS");
        int i3 = ule.a;
        ule.b(iB, 16, ns0VarA, string, h8f.BROADCAST_ACTION_UNSPECIFIED);
        throw null;
    }
}
