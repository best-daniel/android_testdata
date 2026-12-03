package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.dy6;
import defpackage.f4b;
import defpackage.fr9;
import defpackage.gnf;
import defpackage.gr9;
import defpackage.gz7;
import defpackage.hz7;
import defpackage.i08;
import defpackage.ir6;
import defpackage.ls4;
import defpackage.nbd;
import defpackage.pt2;
import defpackage.qu6;
import defpackage.s13;
import defpackage.sm6;
import defpackage.ss2;
import defpackage.t13;
import defpackage.u24;
import defpackage.uue;
import defpackage.vad;
import defpackage.vm6;
import defpackage.xed;
import defpackage.yk6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        t13 t13Var = f4b.b;
        s13 s13VarB = t13.b(i08.class);
        s13VarB.a(u24.a(gz7.class));
        s13VarB.f = new qu6(16);
        t13 t13VarB = s13VarB.b();
        s13 s13VarB2 = t13.b(hz7.class);
        s13VarB2.f = new sm6(18);
        t13 t13VarB2 = s13VarB2.b();
        s13 s13VarB3 = t13.b(gr9.class);
        s13VarB3.a(new u24(2, 0, fr9.class));
        s13VarB3.f = new sm6(19);
        t13 t13VarB3 = s13VarB3.b();
        s13 s13VarB4 = t13.b(ls4.class);
        s13VarB4.a(new u24(1, 1, hz7.class));
        s13VarB4.f = new ir6(19);
        t13 t13VarB4 = s13VarB4.b();
        s13 s13VarB5 = t13.b(ss2.class);
        s13VarB5.f = new sm6(20);
        t13 t13VarB5 = s13VarB5.b();
        s13 s13VarB6 = t13.b(pt2.class);
        s13VarB6.a(u24.a(ss2.class));
        s13VarB6.f = new vm6(20);
        t13 t13VarB6 = s13VarB6.b();
        s13 s13VarB7 = t13.b(uue.class);
        s13VarB7.a(u24.a(gz7.class));
        s13VarB7.f = new yk6();
        t13 t13VarB7 = s13VarB7.b();
        s13 s13VarB8 = t13.b(fr9.class);
        s13VarB8.e = 1;
        s13VarB8.a(new u24(1, 1, uue.class));
        s13VarB8.f = new dy6(21);
        t13 t13VarB8 = s13VarB8.b();
        vad vadVar = nbd.g;
        Object[] objArr = {t13Var, t13VarB, t13VarB2, t13VarB3, t13VarB4, t13VarB5, t13VarB6, t13VarB7, t13VarB8};
        gnf.c(9, objArr);
        return new xed(9, objArr);
    }
}
