package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.ei9;
import defpackage.kv2;
import defpackage.m37;
import defpackage.mnf;
import defpackage.mw0;
import defpackage.no0;
import defpackage.oh3;
import defpackage.pt2;
import defpackage.qff;
import defpackage.s13;
import defpackage.t13;
import defpackage.thc;
import defpackage.tsf;
import defpackage.u24;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<t13> getComponents() {
        s13 s13VarA = t13.a(new ei9(no0.class, oh3.class));
        s13VarA.a(new u24(new ei9(no0.class, Executor.class), 1, 0));
        s13VarA.f = qff.e;
        t13 t13VarB = s13VarA.b();
        s13 s13VarA2 = t13.a(new ei9(m37.class, oh3.class));
        s13VarA2.a(new u24(new ei9(m37.class, Executor.class), 1, 0));
        s13VarA2.f = mnf.e;
        t13 t13VarB2 = s13VarA2.b();
        s13 s13VarA3 = t13.a(new ei9(mw0.class, oh3.class));
        s13VarA3.a(new u24(new ei9(mw0.class, Executor.class), 1, 0));
        s13VarA3.f = tsf.g;
        t13 t13VarB3 = s13VarA3.b();
        s13 s13VarA4 = t13.a(new ei9(thc.class, oh3.class));
        s13VarA4.a(new u24(new ei9(thc.class, Executor.class), 1, 0));
        s13VarA4.f = pt2.e;
        return kv2.n(t13VarB, t13VarB2, t13VarB3, s13VarA4.b());
    }
}
