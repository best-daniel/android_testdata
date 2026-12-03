package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.ei9;
import defpackage.g7f;
import defpackage.grb;
import defpackage.i23;
import defpackage.kt3;
import defpackage.lb8;
import defpackage.n05;
import defpackage.om5;
import defpackage.oq3;
import defpackage.r05;
import defpackage.rdc;
import defpackage.s05;
import defpackage.s13;
import defpackage.t13;
import defpackage.tdc;
import defpackage.u24;
import defpackage.uw3;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(ei9 ei9Var, i23 i23Var) {
        n05 n05Var = (n05) i23Var.a(n05.class);
        if (i23Var.a(s05.class) == null) {
            return new FirebaseMessaging(n05Var, i23Var.d(uw3.class), i23Var.d(om5.class), (r05) i23Var.a(r05.class), i23Var.h(ei9Var), (grb) i23Var.a(grb.class));
        }
        lb8.a();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<t13> getComponents() {
        ei9 ei9Var = new ei9(rdc.class, tdc.class);
        s13 s13VarB = t13.b(FirebaseMessaging.class);
        s13VarB.a = LIBRARY_NAME;
        s13VarB.a(u24.a(n05.class));
        s13VarB.a(new u24(0, 0, s05.class));
        s13VarB.a(new u24(0, 1, uw3.class));
        s13VarB.a(new u24(0, 1, om5.class));
        s13VarB.a(u24.a(r05.class));
        s13VarB.a(new u24(ei9Var, 0, 1));
        s13VarB.a(u24.a(grb.class));
        s13VarB.f = new kt3(ei9Var, 1);
        if (s13VarB.d == 0) {
            s13VarB.d = 1;
            return Arrays.asList(s13VarB.b(), g7f.d(LIBRARY_NAME, "26.0.0"));
        }
        oq3.j("Instantiation type has already been set.");
        return null;
    }
}
