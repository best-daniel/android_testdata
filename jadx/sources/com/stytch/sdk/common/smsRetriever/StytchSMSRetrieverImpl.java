package com.stytch.sdk.common.smsRetriever;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.Task;
import com.stytch.sdk.common.StytchLog;
import defpackage.bb5;
import defpackage.d91;
import defpackage.dy6;
import defpackage.g8a;
import defpackage.gbb;
import defpackage.iic;
import defpackage.j;
import defpackage.rpf;
import defpackage.wg5;
import defpackage.x95;
import defpackage.yu;
import defpackage.zx4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class StytchSMSRetrieverImpl implements StytchSMSRetriever {
    public static final int $stable = 8;
    private StytchSMSBroadcastReceiver broadcastReceiver;
    private final bb5 callback;
    private final Context context;

    public StytchSMSRetrieverImpl(Context context, bb5 bb5Var) {
        context.getClass();
        bb5Var.getClass();
        this.context = context;
        this.callback = bb5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic start$lambda$0(StytchSMSRetrieverImpl stytchSMSRetrieverImpl, int i, String str) {
        stytchSMSRetrieverImpl.callback.invoke(str, Integer.valueOf(i));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic start$lambda$1(Void r1) {
        StytchLog.INSTANCE.d("Successfully started SMS Retriever Client");
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$3(Exception exc) {
        exc.getClass();
        StytchLog stytchLog = StytchLog.INSTANCE;
        String message = exc.getMessage();
        if (message == null) {
            message = "Failed to start SMS Retriever Client";
        }
        stytchLog.e(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$4() {
        StytchLog.INSTANCE.d("SMS Retriever Client canceled");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$5(Task task) {
        task.getClass();
        StytchLog.INSTANCE.d("SMS Retriever Client completed");
    }

    @Override // com.stytch.sdk.common.smsRetriever.StytchSMSRetriever
    public void finish() {
        StytchSMSBroadcastReceiver stytchSMSBroadcastReceiver = this.broadcastReceiver;
        if (stytchSMSBroadcastReceiver != null) {
            this.context.unregisterReceiver(stytchSMSBroadcastReceiver);
        }
    }

    @Override // com.stytch.sdk.common.smsRetriever.StytchSMSRetriever
    public void start(int i) {
        this.broadcastReceiver = new StytchSMSBroadcastReceiver(new d91(this, i, 8));
        IntentFilter intentFilter = new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.context;
        StytchSMSBroadcastReceiver stytchSMSBroadcastReceiver = this.broadcastReceiver;
        if (i2 >= 33) {
            context.registerReceiver(stytchSMSBroadcastReceiver, intentFilter, "com.google.android.gms.auth.api.phone.permission.SEND", null, 2);
        } else {
            context.registerReceiver(stytchSMSBroadcastReceiver, intentFilter, "com.google.android.gms.auth.api.phone.permission.SEND", null);
        }
        zx4 zx4Var = new zx4(this.context, null, zx4.q, yu.h, wg5.c);
        j jVarB = j.b();
        jVarB.d = new dy6(zx4Var);
        jVarB.e = new Feature[]{rpf.a};
        jVarB.b = 1567;
        zx4Var.c(1, jVarB.a()).addOnSuccessListener(new x95(new gbb(22), 27)).addOnFailureListener(new g8a(9)).addOnCanceledListener(new g8a(10)).addOnCompleteListener(new g8a(11));
    }
}
