package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.aj0;
import defpackage.b20;
import defpackage.ea9;
import defpackage.fk0;
import defpackage.hh;
import defpackage.pjc;
import defpackage.wdc;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        wdc.b(context);
        b20 b20VarA = fk0.a();
        b20VarA.V(queryParameter);
        b20VarA.c = ea9.b(iIntValue);
        if (queryParameter2 != null) {
            b20VarA.b = Base64.decode(queryParameter2, 0);
        }
        aj0 aj0Var = wdc.a().d;
        ((Executor) aj0Var.f).execute(new pjc(aj0Var, b20VarA.p(), i, new hh(0)));
    }
}
