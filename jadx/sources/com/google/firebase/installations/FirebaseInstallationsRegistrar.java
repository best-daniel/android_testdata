package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.dva;
import defpackage.ei9;
import defpackage.g7f;
import defpackage.i23;
import defpackage.mm5;
import defpackage.ms4;
import defpackage.mw0;
import defpackage.n05;
import defpackage.nm5;
import defpackage.no0;
import defpackage.q05;
import defpackage.r05;
import defpackage.r13;
import defpackage.s13;
import defpackage.t13;
import defpackage.u24;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static r05 lambda$getComponents$0(i23 i23Var) {
        return new q05((n05) i23Var.a(n05.class), i23Var.d(nm5.class), (ExecutorService) i23Var.i(new ei9(no0.class, ExecutorService.class)), new dva((Executor) i23Var.i(new ei9(mw0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<t13> getComponents() {
        s13 s13VarB = t13.b(r05.class);
        s13VarB.a = LIBRARY_NAME;
        s13VarB.a(u24.a(n05.class));
        s13VarB.a(new u24(0, 1, nm5.class));
        s13VarB.a(new u24(new ei9(no0.class, ExecutorService.class), 1, 0));
        s13VarB.a(new u24(new ei9(mw0.class, Executor.class), 1, 0));
        s13VarB.f = new ms4(13);
        t13 t13VarB = s13VarB.b();
        mm5 mm5Var = new mm5();
        s13 s13VarB2 = t13.b(mm5.class);
        s13VarB2.e = 1;
        s13VarB2.f = new r13(mm5Var, 1);
        return Arrays.asList(t13VarB, s13VarB2.b(), g7f.d(LIBRARY_NAME, "20.0.0"));
    }
}
