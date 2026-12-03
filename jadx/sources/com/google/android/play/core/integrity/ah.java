package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class ah {
    private static z a;

    public static synchronized z a(Context context) {
        z zVarB;
        zVarB = a;
        if (zVarB == null) {
            y yVar = new y(null);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            yVar.a(context);
            zVarB = yVar.b();
            a = zVarB;
        }
        return zVarB;
    }
}
