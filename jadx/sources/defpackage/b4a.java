package defpackage;

import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b4a {
    public static final Hashtable a;
    public static final Hashtable b;
    public static final Hashtable c;

    static {
        ul3 ul3Var = new ul3(6);
        ul3 ul3Var2 = new ul3(17);
        a4a a4aVar = new a4a(1);
        a4a a4aVar2 = new a4a(2);
        a4a a4aVar3 = new a4a(3);
        a4a a4aVar4 = new a4a(4);
        a4a a4aVar5 = new a4a(5);
        a4a a4aVar6 = new a4a(6);
        a4a a4aVar7 = new a4a(7);
        ul3 ul3Var3 = new ul3(5);
        ul3 ul3Var4 = new ul3(7);
        ul3 ul3Var5 = new ul3(8);
        ul3 ul3Var6 = new ul3(9);
        ul3 ul3Var7 = new ul3(10);
        ul3 ul3Var8 = new ul3(11);
        ul3 ul3Var9 = new ul3(12);
        ul3 ul3Var10 = new ul3(13);
        ul3 ul3Var11 = new ul3(14);
        ul3 ul3Var12 = new ul3(15);
        ul3 ul3Var13 = new ul3(16);
        ul3 ul3Var14 = new ul3(18);
        ul3 ul3Var15 = new ul3(19);
        ul3 ul3Var16 = new ul3(20);
        ul3 ul3Var17 = new ul3(21);
        ul3 ul3Var18 = new ul3(22);
        ul3 ul3Var19 = new ul3(23);
        ul3 ul3Var20 = new ul3(24);
        ul3 ul3Var21 = new ul3(25);
        ul3 ul3Var22 = new ul3(26);
        ul3 ul3Var23 = new ul3(27);
        ul3 ul3Var24 = new ul3(28);
        ul3 ul3Var25 = new ul3(29);
        a4a a4aVar8 = new a4a(0);
        a = new Hashtable();
        b = new Hashtable();
        c = new Hashtable();
        a("secp112r1", d4a.f, ul3Var);
        a("secp112r2", d4a.g, ul3Var2);
        a("secp128r1", d4a.t, a4aVar);
        a("secp128r2", d4a.u, a4aVar2);
        a("secp160k1", d4a.i, a4aVar3);
        a("secp160r1", d4a.h, a4aVar4);
        a("secp160r2", d4a.v, a4aVar5);
        a("secp192k1", d4a.w, a4aVar6);
        a("secp192r1", d4a.F, a4aVar7);
        a("secp224k1", d4a.x, ul3Var3);
        a("secp224r1", d4a.y, ul3Var4);
        a("secp256k1", d4a.j, ul3Var5);
        a("secp256r1", d4a.G, ul3Var6);
        a("secp384r1", d4a.z, ul3Var7);
        a("secp521r1", d4a.A, ul3Var8);
        a("sect113r1", d4a.d, ul3Var9);
        a("sect113r2", d4a.e, ul3Var10);
        a("sect131r1", d4a.n, ul3Var11);
        a("sect131r2", d4a.o, ul3Var12);
        a("sect163k1", d4a.a, ul3Var13);
        a("sect163r1", d4a.b, ul3Var14);
        a("sect163r2", d4a.k, ul3Var15);
        a("sect193r1", d4a.p, ul3Var16);
        a("sect193r2", d4a.q, ul3Var17);
        a("sect233k1", d4a.r, ul3Var18);
        a("sect233r1", d4a.s, ul3Var19);
        a("sect239k1", d4a.c, ul3Var20);
        a("sect283k1", d4a.l, ul3Var21);
        a("sect283r1", d4a.m, ul3Var22);
        a("sect409k1", d4a.B, ul3Var23);
        a("sect409r1", d4a.C, ul3Var24);
        a("sect571k1", d4a.D, ul3Var25);
        a("sect571r1", d4a.E, a4aVar8);
    }

    public static void a(String str, l0 l0Var, e3d e3dVar) {
        a.put(str, l0Var);
        c.put(l0Var, str);
        b.put(l0Var, e3dVar);
    }

    public static BigInteger b(String str) {
        return new BigInteger(1, ym5.a(str));
    }
}
