package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.ei9;
import defpackage.g7f;
import defpackage.g8a;
import defpackage.h51;
import defpackage.i23;
import defpackage.rdc;
import defpackage.s13;
import defpackage.t13;
import defpackage.tdc;
import defpackage.u24;
import defpackage.v17;
import defpackage.wdc;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ tdc lambda$getComponents$0(i23 i23Var) {
        wdc.b((Context) i23Var.a(Context.class));
        return wdc.a().c(h51.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ tdc lambda$getComponents$1(i23 i23Var) {
        wdc.b((Context) i23Var.a(Context.class));
        return wdc.a().c(h51.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ tdc lambda$getComponents$2(i23 i23Var) {
        wdc.b((Context) i23Var.a(Context.class));
        return wdc.a().c(h51.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<t13> getComponents() {
        s13 s13VarB = t13.b(tdc.class);
        s13VarB.a = LIBRARY_NAME;
        s13VarB.a(u24.a(Context.class));
        s13VarB.f = new g8a(17);
        t13 t13VarB = s13VarB.b();
        s13 s13VarA = t13.a(new ei9(v17.class, tdc.class));
        s13VarA.a(u24.a(Context.class));
        s13VarA.f = new g8a(18);
        t13 t13VarB2 = s13VarA.b();
        s13 s13VarA2 = t13.a(new ei9(rdc.class, tdc.class));
        s13VarA2.a(u24.a(Context.class));
        s13VarA2.f = new g8a(19);
        return Arrays.asList(t13VarB, t13VarB2, s13VarA2.b(), g7f.d(LIBRARY_NAME, "21.0.0"));
    }
}
