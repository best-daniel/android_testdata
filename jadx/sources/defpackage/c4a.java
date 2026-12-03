package defpackage;

import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c4a {
    public static final Hashtable a;
    public static final Hashtable b;
    public static final Hashtable c;

    static {
        vl3 vl3Var = new vl3(22);
        z3a z3aVar = new z3a(3);
        z3a z3aVar2 = new z3a(8);
        z3a z3aVar3 = new z3a(9);
        z3a z3aVar4 = new z3a(10);
        z3a z3aVar5 = new z3a(11);
        z3a z3aVar6 = new z3a(12);
        z3a z3aVar7 = new z3a(13);
        z3a z3aVar8 = new z3a(14);
        vl3 vl3Var2 = new vl3(12);
        vl3 vl3Var3 = new vl3(13);
        vl3 vl3Var4 = new vl3(14);
        vl3 vl3Var5 = new vl3(15);
        vl3 vl3Var6 = new vl3(16);
        vl3 vl3Var7 = new vl3(17);
        vl3 vl3Var8 = new vl3(18);
        vl3 vl3Var9 = new vl3(19);
        vl3 vl3Var10 = new vl3(20);
        vl3 vl3Var11 = new vl3(21);
        vl3 vl3Var12 = new vl3(23);
        vl3 vl3Var13 = new vl3(24);
        vl3 vl3Var14 = new vl3(25);
        vl3 vl3Var15 = new vl3(26);
        vl3 vl3Var16 = new vl3(27);
        vl3 vl3Var17 = new vl3(28);
        vl3 vl3Var18 = new vl3(29);
        z3a z3aVar9 = new z3a(0);
        z3a z3aVar10 = new z3a(1);
        z3a z3aVar11 = new z3a(2);
        z3a z3aVar12 = new z3a(4);
        z3a z3aVar13 = new z3a(5);
        z3a z3aVar14 = new z3a(6);
        z3a z3aVar15 = new z3a(7);
        a = new Hashtable();
        b = new Hashtable();
        c = new Hashtable();
        c("secp112r1", e4a.f, vl3Var);
        c("secp112r2", e4a.g, z3aVar);
        c("secp128r1", e4a.t, z3aVar2);
        c("secp128r2", e4a.u, z3aVar3);
        c("secp160k1", e4a.i, z3aVar4);
        c("secp160r1", e4a.h, z3aVar5);
        c("secp160r2", e4a.v, z3aVar6);
        c("secp192k1", e4a.w, z3aVar7);
        c("secp192r1", e4a.F, z3aVar8);
        c("secp224k1", e4a.x, vl3Var2);
        c("secp224r1", e4a.y, vl3Var3);
        c("secp256k1", e4a.j, vl3Var4);
        c("secp256r1", e4a.G, vl3Var5);
        c("secp384r1", e4a.z, vl3Var6);
        c("secp521r1", e4a.A, vl3Var7);
        c("sect113r1", e4a.d, vl3Var8);
        c("sect113r2", e4a.e, vl3Var9);
        c("sect131r1", e4a.n, vl3Var10);
        c("sect131r2", e4a.o, vl3Var11);
        c("sect163k1", e4a.a, vl3Var12);
        c("sect163r1", e4a.b, vl3Var13);
        c("sect163r2", e4a.k, vl3Var14);
        c("sect193r1", e4a.p, vl3Var15);
        c("sect193r2", e4a.q, vl3Var16);
        c("sect233k1", e4a.r, vl3Var17);
        c("sect233r1", e4a.s, vl3Var18);
        c("sect239k1", e4a.c, z3aVar9);
        c("sect283k1", e4a.l, z3aVar10);
        c("sect283r1", e4a.m, z3aVar11);
        c("sect409k1", e4a.B, z3aVar12);
        c("sect409r1", e4a.C, z3aVar13);
        c("sect571k1", e4a.D, z3aVar14);
        c("sect571r1", e4a.E, z3aVar15);
    }

    public static g3d a(pg4 pg4Var, String str) {
        g3d g3dVar = new g3d(pg4Var, xm5.a(str));
        qof.b(g3dVar.l());
        return g3dVar;
    }

    public static pg4 b(og4 og4Var, b85 b85Var) {
        int i;
        prf prfVar;
        String str;
        synchronized (og4Var) {
            i = og4Var.f;
            prfVar = og4Var.h;
        }
        gc5 gc5Var = new gc5(og4Var, b85Var);
        if (og4Var.s(i)) {
            pg4 pg4VarA = og4Var.a();
            if (pg4VarA != og4Var) {
                synchronized (pg4VarA) {
                    pg4VarA.f = i;
                    pg4VarA.g = gc5Var;
                    pg4VarA.h = prfVar;
                }
                return pg4VarA;
            }
            str = "implementation returned current curve";
        } else {
            str = "unsupported coordinate system";
        }
        oq3.j(str);
        return null;
    }

    public static void c(String str, m0 m0Var, f3d f3dVar) {
        a.put(str, m0Var);
        c.put(m0Var, str);
        b.put(m0Var, f3dVar);
    }

    public static BigInteger d(String str) {
        return new BigInteger(1, xm5.a(str));
    }
}
