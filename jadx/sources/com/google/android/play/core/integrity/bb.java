package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class bb {
    private static ac a;

    public static synchronized ac a(Context context, boolean z) {
        ac acVarB;
        acVarB = a;
        if (acVarB == null) {
            ab abVar = new ab(null);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            abVar.a(context);
            acVarB = abVar.b();
            a = acVarB;
        }
        return acVarB;
    }
}
