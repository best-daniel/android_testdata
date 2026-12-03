package com.google.android.datatransport.cct;

import android.content.Context;
import defpackage.bi0;
import defpackage.ln1;
import defpackage.pi3;
import defpackage.sdc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory {
    public sdc create(pi3 pi3Var) {
        Context context = ((bi0) pi3Var).a;
        bi0 bi0Var = (bi0) pi3Var;
        return new ln1(context, bi0Var.b, bi0Var.c);
    }
}
