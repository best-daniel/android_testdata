package defpackage;

import java.util.Hashtable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i0c {
    public static final Hashtable a;
    public static final Hashtable b;
    public static final Hashtable c;

    static {
        a4a a4aVar = new a4a(13);
        a4a a4aVar2 = new a4a(14);
        a4a a4aVar3 = new a4a(15);
        a4a a4aVar4 = new a4a(16);
        a4a a4aVar5 = new a4a(17);
        a4a a4aVar6 = new a4a(18);
        a4a a4aVar7 = new a4a(19);
        a4a a4aVar8 = new a4a(20);
        a4a a4aVar9 = new a4a(21);
        a4a a4aVar10 = new a4a(8);
        a4a a4aVar11 = new a4a(9);
        a4a a4aVar12 = new a4a(10);
        a4a a4aVar13 = new a4a(11);
        a4a a4aVar14 = new a4a(12);
        a = new Hashtable();
        b = new Hashtable();
        c = new Hashtable();
        a("brainpoolp160r1", k0c.a, a4aVar);
        a("brainpoolp160t1", k0c.b, a4aVar2);
        a("brainpoolp192r1", k0c.c, a4aVar3);
        a("brainpoolp192t1", k0c.d, a4aVar4);
        a("brainpoolp224r1", k0c.e, a4aVar5);
        a("brainpoolp224t1", k0c.f, a4aVar6);
        a("brainpoolp256r1", k0c.g, a4aVar7);
        a("brainpoolp256t1", k0c.h, a4aVar8);
        a("brainpoolp320r1", k0c.i, a4aVar9);
        a("brainpoolp320t1", k0c.j, a4aVar10);
        a("brainpoolp384r1", k0c.k, a4aVar11);
        a("brainpoolp384t1", k0c.l, a4aVar12);
        a("brainpoolp512r1", k0c.m, a4aVar13);
        a("brainpoolp512t1", k0c.n, a4aVar14);
    }

    public static void a(String str, l0 l0Var, e3d e3dVar) {
        a.put(str, l0Var);
        c.put(l0Var, str);
        b.put(l0Var, e3dVar);
    }
}
