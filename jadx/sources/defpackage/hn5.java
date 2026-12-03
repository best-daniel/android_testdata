package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hn5 {
    public final uv6 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final g68 f = new g68();
    public final cf8 g = new cf8();
    public final w58 h = new w58(10);

    public hn5(uv6 uv6Var) {
        this.a = uv6Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    public final void a(long j, List list, boolean z) {
        w58 w58Var;
        long[] jArr;
        ne8 ne8Var;
        Object objE;
        Object obj;
        int size = list.size();
        cf8 cf8Var = this.g;
        cf8 cf8Var2 = cf8Var;
        boolean z2 = true;
        int i = 0;
        while (true) {
            w58Var = this.h;
            if (i >= size) {
                break;
            }
            t08 t08Var = (t08) list.get(i);
            if (t08Var.B1) {
                t08Var.A1 = new rk(18, this, t08Var);
                if (z2) {
                    d78 d78Var = cf8Var2.a;
                    Object[] objArr = d78Var.a;
                    int i2 = d78Var.c;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= i2) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i3];
                        if (((ne8) obj).c.equals(t08Var)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    ne8Var = (ne8) obj;
                    if (ne8Var != null) {
                        ne8Var.i = true;
                        ne8Var.d.a(j);
                        if (z) {
                            Object objE2 = w58Var.e(j);
                            if (objE2 == null) {
                                objE2 = new g68();
                                w58Var.h(objE2, j);
                            }
                            ((g68) objE2).a(ne8Var);
                        }
                    } else {
                        z2 = false;
                        ne8Var = new ne8(t08Var);
                        ne8Var.d.a(j);
                        if (z) {
                            objE = w58Var.e(j);
                            if (objE == null) {
                                objE = new g68();
                                w58Var.h(objE, j);
                            }
                            ((g68) objE).a(ne8Var);
                        }
                        cf8Var2.a.b(ne8Var);
                    }
                } else {
                    ne8Var = new ne8(t08Var);
                    ne8Var.d.a(j);
                    if (z) {
                        objE = w58Var.e(j);
                        if (objE == null) {
                            objE = new g68();
                            w58Var.h(objE, j);
                        }
                        ((g68) objE).a(ne8Var);
                    }
                    cf8Var2.a.b(ne8Var);
                }
                cf8Var2 = ne8Var;
            }
            i++;
        }
        if (z) {
            long[] jArr2 = w58Var.b;
            Object[] objArr2 = w58Var.c;
            long[] jArr3 = w58Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr3[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((255 & j2) < 128) {
                                int i8 = (i4 << 3) + i7;
                                long j3 = jArr2[i8];
                                g68 g68Var = (g68) objArr2[i8];
                                d78 d78Var2 = cf8Var.a;
                                Object[] objArr3 = d78Var2.a;
                                int i9 = d78Var2.c;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ((ne8) objArr3[i10]).f(j3, g68Var);
                                }
                            }
                            j2 >>= i5;
                            i7++;
                            i5 = i5;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i6 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr2 = jArr;
                }
            }
        }
        w58Var.a();
    }

    public final boolean b(s7b s7bVar, boolean z) {
        cf8 cf8Var = this.g;
        d78 d78Var = cf8Var.a;
        if (!cf8Var.a((il7) s7bVar.c, this.a, s7bVar, z)) {
            return false;
        }
        boolean z2 = true;
        this.b = true;
        Object[] objArr = d78Var.a;
        int i = d78Var.c;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((ne8) objArr[i2]).e(s7bVar, z) || z3;
        }
        Object[] objArr2 = d78Var.a;
        int i3 = d78Var.c;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((ne8) objArr2[i4]).d(s7bVar) || z4;
        }
        cf8Var.b(s7bVar);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.b = false;
        if (this.e) {
            this.e = false;
            g68 g68Var = this.f;
            int i5 = g68Var.b;
            for (int i6 = 0; i6 < i5; i6++) {
                d((t08) g68Var.f(i6));
            }
            g68Var.d();
        }
        if (this.c) {
            this.c = false;
            c();
        }
        if (this.d) {
            this.d = false;
            cf8Var.a.h();
        }
        return z2;
    }

    public final void c() {
        if (this.b) {
            this.c = true;
            return;
        }
        cf8 cf8Var = this.g;
        d78 d78Var = cf8Var.a;
        Object[] objArr = d78Var.a;
        int i = d78Var.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((ne8) objArr[i2]).c();
        }
        if (this.d) {
            this.d = true;
        } else {
            cf8Var.a.h();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(t08 t08Var) {
        if (this.b) {
            this.e = true;
            this.f.a(t08Var);
            return;
        }
        cf8 cf8Var = this.g;
        g68 g68Var = cf8Var.b;
        g68Var.d();
        g68Var.a(cf8Var);
        while (g68Var.i()) {
            cf8 cf8Var2 = (cf8) g68Var.k(g68Var.b - 1);
            int i = 0;
            while (true) {
                d78 d78Var = cf8Var2.a;
                if (i < d78Var.c) {
                    ne8 ne8Var = (ne8) d78Var.a[i];
                    if (ne8Var.c.equals(t08Var)) {
                        cf8Var2.a.k(ne8Var);
                        ne8Var.c();
                    } else {
                        g68Var.a(ne8Var);
                        i++;
                    }
                }
            }
        }
    }
}
