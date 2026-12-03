package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.fp3;
import defpackage.g6d;
import defpackage.i6d;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class z {
    final i6d a;
    final i6d b;
    final i6d c;
    final i6d d;
    final i6d e;

    public z(Context context) {
        if (context == null) {
            s16.u("instance cannot be null");
            throw null;
        }
        fp3 fp3Var = new fp3(context);
        this.a = fp3Var;
        g6d g6dVarB = g6d.b(ak.a);
        this.b = g6dVarB;
        v vVar = u.a;
        az azVarC = az.c(fp3Var, vVar);
        this.c = azVarC;
        g6d g6dVarB2 = g6d.b(at.b(fp3Var, g6dVarB, azVarC, vVar));
        this.d = g6dVarB2;
        this.e = g6d.b(aj.b(g6dVarB2));
    }
}
