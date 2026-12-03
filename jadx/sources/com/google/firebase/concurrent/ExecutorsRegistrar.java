package com.google.firebase.concurrent;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.drf;
import defpackage.ei9;
import defpackage.fx6;
import defpackage.m37;
import defpackage.ms4;
import defpackage.mw0;
import defpackage.no0;
import defpackage.rr3;
import defpackage.s13;
import defpackage.t13;
import defpackage.thc;
import defpackage.v23;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final fx6 a = new fx6(new v23(1));
    public static final fx6 b = new fx6(new v23(2));
    public static final fx6 c = new fx6(new v23(3));
    public static final fx6 d = new fx6(new v23(4));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ei9 ei9Var = new ei9(no0.class, ScheduledExecutorService.class);
        ei9[] ei9VarArr = {new ei9(no0.class, ExecutorService.class), new ei9(no0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(ei9Var);
        for (int i = 0; i < 2; i++) {
            drf.a(ei9VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, ei9VarArr);
        t13 t13Var = new t13(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new rr3(29), hashSet3);
        ei9 ei9Var2 = new ei9(mw0.class, ScheduledExecutorService.class);
        ei9[] ei9VarArr2 = {new ei9(mw0.class, ExecutorService.class), new ei9(mw0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(ei9Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            drf.a(ei9VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, ei9VarArr2);
        t13 t13Var2 = new t13(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new ms4(0), hashSet6);
        ei9 ei9Var3 = new ei9(m37.class, ScheduledExecutorService.class);
        ei9[] ei9VarArr3 = {new ei9(m37.class, ExecutorService.class), new ei9(m37.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(ei9Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            drf.a(ei9VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, ei9VarArr3);
        t13 t13Var3 = new t13(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new ms4(1), hashSet9);
        s13 s13VarA = t13.a(new ei9(thc.class, Executor.class));
        s13VarA.f = new ms4(2);
        return Arrays.asList(t13Var, t13Var2, t13Var3, s13VarA.b());
    }
}
