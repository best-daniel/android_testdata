package defpackage;

import android.os.Trace;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h6c extends t08 implements dw6, oc4, tta {
    public String C1;
    public i6c D1;
    public v55 E1;
    public int F1;
    public boolean G1;
    public int H1;
    public int I1;
    public HashMap J1;
    public sr8 K1;
    public f6c L1;
    public g6c M1;

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.dw6
    public final int A0(nl7 nl7Var, fs7 fs7Var, int i) {
        sr8 sr8VarA1;
        g6c g6cVar = this.M1;
        if (g6cVar == null) {
            sr8VarA1 = a1();
        } else {
            if (!g6cVar.c) {
                g6cVar = null;
            }
            if (g6cVar == null || (sr8VarA1 = g6cVar.d) == null) {
                sr8VarA1 = a1();
            }
        }
        sr8VarA1.d(nl7Var);
        return d8f.c(sr8VarA1.e(nl7Var.getLayoutDirection()).e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [f6c] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // defpackage.tta
    public final void J0(eua euaVar) {
        f6c f6cVar = this.L1;
        ?? r0 = f6cVar;
        if (f6cVar == null) {
            final int i = 0;
            ?? r1 = new Function1(this) { // from class: f6c
                public final /* synthetic */ h6c b;

                {
                    this.b = this;
                }

                /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    p24 p24Var;
                    f5c f5cVar;
                    int i2 = i;
                    boolean z = true;
                    h6c h6cVar = this.b;
                    switch (i2) {
                        case 0:
                            List list = (List) obj;
                            sr8 sr8VarA1 = h6cVar.a1();
                            i6c i6cVarE = i6c.e(h6cVar.D1, qv2.j, 0L, null, null, 0L, 0, 0L, 16777214);
                            vv6 vv6Var = sr8VarA1.o;
                            f5c f5cVar2 = null;
                            if (vv6Var == null || (p24Var = sr8VarA1.i) == null) {
                                f5cVar = null;
                            } else {
                                su suVar = new su(sr8VarA1.a);
                                if (sr8VarA1.j == null || sr8VarA1.n == null) {
                                    f5cVar = null;
                                } else {
                                    long j = sr8VarA1.p & (-8589934589L);
                                    int i3 = sr8VarA1.f;
                                    boolean z2 = sr8VarA1.e;
                                    int i4 = sr8VarA1.d;
                                    v55 v55Var = sr8VarA1.c;
                                    bn4 bn4Var = bn4.a;
                                    f5cVar = new f5c(new e5c(suVar, i6cVarE, bn4Var, i3, z2, i4, p24Var, vv6Var, v55Var, j), new m48(new v7(suVar, i6cVarE, bn4Var, p24Var, v55Var), j, sr8VarA1.f, sr8VarA1.d), sr8VarA1.l);
                                }
                            }
                            if (f5cVar != null) {
                                list.add(f5cVar);
                                f5cVar2 = f5cVar;
                            }
                            return Boolean.valueOf(f5cVar2 != null);
                        case 1:
                            String str = ((su) obj).b;
                            g6c g6cVar = h6cVar.M1;
                            if (g6cVar == null) {
                                g6c g6cVar2 = new g6c(h6cVar.C1, str);
                                sr8 sr8Var = new sr8(str, h6cVar.D1, h6cVar.E1, h6cVar.F1, h6cVar.G1, h6cVar.H1, h6cVar.I1);
                                sr8Var.d(h6cVar.a1().i);
                                g6cVar2.d = sr8Var;
                                h6cVar.M1 = g6cVar2;
                            } else if (!rg6.d(str, g6cVar.b)) {
                                g6cVar.b = str;
                                sr8 sr8Var2 = g6cVar.d;
                                if (sr8Var2 != null) {
                                    i6c i6cVar = h6cVar.D1;
                                    v55 v55Var2 = h6cVar.E1;
                                    int i5 = h6cVar.F1;
                                    boolean z3 = h6cVar.G1;
                                    int i6 = h6cVar.H1;
                                    int i7 = h6cVar.I1;
                                    sr8Var2.a = str;
                                    sr8Var2.b = i6cVar;
                                    sr8Var2.c = v55Var2;
                                    sr8Var2.d = i5;
                                    sr8Var2.e = z3;
                                    sr8Var2.f = i6;
                                    sr8Var2.g = i7;
                                    sr8Var2.s = (sr8Var2.s << 2) | 2;
                                    sr8Var2.c();
                                }
                            }
                            gwe.d(h6cVar);
                            v3f.e(h6cVar);
                            pof.b(h6cVar);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            g6c g6cVar3 = h6cVar.M1;
                            if (g6cVar3 == null) {
                                z = false;
                            } else {
                                g6cVar3.c = zBooleanValue;
                                gwe.d(h6cVar);
                                v3f.e(h6cVar);
                                pof.b(h6cVar);
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.L1 = r1;
            r0 = r1;
        }
        su suVar = new su(this.C1);
        fq6[] fq6VarArr = cua.a;
        euaVar.a(aua.C, kv2.m(suVar));
        g6c g6cVar = this.M1;
        if (g6cVar != null) {
            boolean z = g6cVar.c;
            dua duaVar = aua.E;
            fq6[] fq6VarArr2 = cua.a;
            fq6 fq6Var = fq6VarArr2[17];
            euaVar.a(duaVar, Boolean.valueOf(z));
            su suVar2 = new su(g6cVar.b);
            dua duaVar2 = aua.D;
            fq6 fq6Var2 = fq6VarArr2[16];
            euaVar.a(duaVar2, suVar2);
        }
        final int i2 = 1;
        euaVar.a(pta.l, new v4(null, new Function1(this) { // from class: f6c
            public final /* synthetic */ h6c b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                p24 p24Var;
                f5c f5cVar;
                int i3 = i2;
                boolean z2 = true;
                h6c h6cVar = this.b;
                switch (i3) {
                    case 0:
                        List list = (List) obj;
                        sr8 sr8VarA1 = h6cVar.a1();
                        i6c i6cVarE = i6c.e(h6cVar.D1, qv2.j, 0L, null, null, 0L, 0, 0L, 16777214);
                        vv6 vv6Var = sr8VarA1.o;
                        f5c f5cVar2 = null;
                        if (vv6Var == null || (p24Var = sr8VarA1.i) == null) {
                            f5cVar = null;
                        } else {
                            su suVar3 = new su(sr8VarA1.a);
                            if (sr8VarA1.j == null || sr8VarA1.n == null) {
                                f5cVar = null;
                            } else {
                                long j = sr8VarA1.p & (-8589934589L);
                                int i4 = sr8VarA1.f;
                                boolean z3 = sr8VarA1.e;
                                int i5 = sr8VarA1.d;
                                v55 v55Var = sr8VarA1.c;
                                bn4 bn4Var = bn4.a;
                                f5cVar = new f5c(new e5c(suVar3, i6cVarE, bn4Var, i4, z3, i5, p24Var, vv6Var, v55Var, j), new m48(new v7(suVar3, i6cVarE, bn4Var, p24Var, v55Var), j, sr8VarA1.f, sr8VarA1.d), sr8VarA1.l);
                            }
                        }
                        if (f5cVar != null) {
                            list.add(f5cVar);
                            f5cVar2 = f5cVar;
                        }
                        return Boolean.valueOf(f5cVar2 != null);
                    case 1:
                        String str = ((su) obj).b;
                        g6c g6cVar2 = h6cVar.M1;
                        if (g6cVar2 == null) {
                            g6c g6cVar3 = new g6c(h6cVar.C1, str);
                            sr8 sr8Var = new sr8(str, h6cVar.D1, h6cVar.E1, h6cVar.F1, h6cVar.G1, h6cVar.H1, h6cVar.I1);
                            sr8Var.d(h6cVar.a1().i);
                            g6cVar3.d = sr8Var;
                            h6cVar.M1 = g6cVar3;
                        } else if (!rg6.d(str, g6cVar2.b)) {
                            g6cVar2.b = str;
                            sr8 sr8Var2 = g6cVar2.d;
                            if (sr8Var2 != null) {
                                i6c i6cVar = h6cVar.D1;
                                v55 v55Var2 = h6cVar.E1;
                                int i6 = h6cVar.F1;
                                boolean z4 = h6cVar.G1;
                                int i7 = h6cVar.H1;
                                int i8 = h6cVar.I1;
                                sr8Var2.a = str;
                                sr8Var2.b = i6cVar;
                                sr8Var2.c = v55Var2;
                                sr8Var2.d = i6;
                                sr8Var2.e = z4;
                                sr8Var2.f = i7;
                                sr8Var2.g = i8;
                                sr8Var2.s = (sr8Var2.s << 2) | 2;
                                sr8Var2.c();
                            }
                        }
                        gwe.d(h6cVar);
                        v3f.e(h6cVar);
                        pof.b(h6cVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        g6c g6cVar4 = h6cVar.M1;
                        if (g6cVar4 == null) {
                            z2 = false;
                        } else {
                            g6cVar4.c = zBooleanValue;
                            gwe.d(h6cVar);
                            v3f.e(h6cVar);
                            pof.b(h6cVar);
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final int i3 = 2;
        euaVar.a(pta.m, new v4(null, new Function1(this) { // from class: f6c
            public final /* synthetic */ h6c b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                p24 p24Var;
                f5c f5cVar;
                int i4 = i3;
                boolean z2 = true;
                h6c h6cVar = this.b;
                switch (i4) {
                    case 0:
                        List list = (List) obj;
                        sr8 sr8VarA1 = h6cVar.a1();
                        i6c i6cVarE = i6c.e(h6cVar.D1, qv2.j, 0L, null, null, 0L, 0, 0L, 16777214);
                        vv6 vv6Var = sr8VarA1.o;
                        f5c f5cVar2 = null;
                        if (vv6Var == null || (p24Var = sr8VarA1.i) == null) {
                            f5cVar = null;
                        } else {
                            su suVar3 = new su(sr8VarA1.a);
                            if (sr8VarA1.j == null || sr8VarA1.n == null) {
                                f5cVar = null;
                            } else {
                                long j = sr8VarA1.p & (-8589934589L);
                                int i5 = sr8VarA1.f;
                                boolean z3 = sr8VarA1.e;
                                int i6 = sr8VarA1.d;
                                v55 v55Var = sr8VarA1.c;
                                bn4 bn4Var = bn4.a;
                                f5cVar = new f5c(new e5c(suVar3, i6cVarE, bn4Var, i5, z3, i6, p24Var, vv6Var, v55Var, j), new m48(new v7(suVar3, i6cVarE, bn4Var, p24Var, v55Var), j, sr8VarA1.f, sr8VarA1.d), sr8VarA1.l);
                            }
                        }
                        if (f5cVar != null) {
                            list.add(f5cVar);
                            f5cVar2 = f5cVar;
                        }
                        return Boolean.valueOf(f5cVar2 != null);
                    case 1:
                        String str = ((su) obj).b;
                        g6c g6cVar2 = h6cVar.M1;
                        if (g6cVar2 == null) {
                            g6c g6cVar3 = new g6c(h6cVar.C1, str);
                            sr8 sr8Var = new sr8(str, h6cVar.D1, h6cVar.E1, h6cVar.F1, h6cVar.G1, h6cVar.H1, h6cVar.I1);
                            sr8Var.d(h6cVar.a1().i);
                            g6cVar3.d = sr8Var;
                            h6cVar.M1 = g6cVar3;
                        } else if (!rg6.d(str, g6cVar2.b)) {
                            g6cVar2.b = str;
                            sr8 sr8Var2 = g6cVar2.d;
                            if (sr8Var2 != null) {
                                i6c i6cVar = h6cVar.D1;
                                v55 v55Var2 = h6cVar.E1;
                                int i7 = h6cVar.F1;
                                boolean z4 = h6cVar.G1;
                                int i8 = h6cVar.H1;
                                int i9 = h6cVar.I1;
                                sr8Var2.a = str;
                                sr8Var2.b = i6cVar;
                                sr8Var2.c = v55Var2;
                                sr8Var2.d = i7;
                                sr8Var2.e = z4;
                                sr8Var2.f = i8;
                                sr8Var2.g = i9;
                                sr8Var2.s = (sr8Var2.s << 2) | 2;
                                sr8Var2.c();
                            }
                        }
                        gwe.d(h6cVar);
                        v3f.e(h6cVar);
                        pof.b(h6cVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        g6c g6cVar4 = h6cVar.M1;
                        if (g6cVar4 == null) {
                            z2 = false;
                        } else {
                            g6cVar4.c = zBooleanValue;
                            gwe.d(h6cVar);
                            v3f.e(h6cVar);
                            pof.b(h6cVar);
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        euaVar.a(pta.n, new v4(null, new eda(this, 22)));
        cua.a(euaVar, r0);
    }

    @Override // defpackage.t08
    public final boolean P0() {
        return false;
    }

    public final sr8 a1() {
        i6c i6cVar = this.D1;
        sr8 sr8Var = this.K1;
        if (sr8Var == null) {
            sr8Var = new sr8(this.C1, i6cVar, this.E1, this.F1, this.G1, this.H1, this.I1);
            this.K1 = sr8Var;
        }
        sr8Var.getClass();
        return sr8Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[Catch: all -> 0x0097, TryCatch #0 {all -> 0x0097, blocks: (B:3:0x0005, B:5:0x0009, B:10:0x0011, B:13:0x0019, B:15:0x0028, B:16:0x002b, B:18:0x0036, B:20:0x0042, B:21:0x0049, B:22:0x0070, B:12:0x0015), top: B:28:0x0005 }] */
    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        sr8 sr8VarA1;
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            g6c g6cVar = this.M1;
            if (g6cVar == null) {
                sr8VarA1 = a1();
            } else {
                if (!g6cVar.c) {
                    g6cVar = null;
                }
                if (g6cVar == null || (sr8VarA1 = g6cVar.d) == null) {
                    sr8VarA1 = a1();
                }
            }
            sr8VarA1.d(ls7Var);
            boolean zB = sr8VarA1.b(j, ls7Var.getLayoutDirection());
            rr8 rr8Var = sr8VarA1.n;
            if (rr8Var != null) {
                rr8Var.b();
            }
            fo foVar = sr8VarA1.j;
            foVar.getClass();
            d5c d5cVar = foVar.d;
            long j2 = sr8VarA1.l;
            if (zB) {
                anf.h(this, 2).j1();
                HashMap map = this.J1;
                if (map == null) {
                    map = new HashMap(2);
                    this.J1 = map;
                }
                map.put(di.a, Integer.valueOf(Math.round(d5cVar.d(0))));
                map.put(di.b, Integer.valueOf(Math.round(d5cVar.d(d5cVar.g - 1))));
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            p09 p09VarZ = fs7Var.z(ojf.c(i, i, i2, i2));
            HashMap map2 = this.J1;
            map2.getClass();
            return ls7Var.w(i, i2, map2, new k1c(p09VarZ, 3));
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.dw6
    public final int e0(nl7 nl7Var, fs7 fs7Var, int i) {
        sr8 sr8VarA1;
        g6c g6cVar = this.M1;
        if (g6cVar == null) {
            sr8VarA1 = a1();
        } else {
            if (!g6cVar.c) {
                g6cVar = null;
            }
            if (g6cVar == null || (sr8VarA1 = g6cVar.d) == null) {
                sr8VarA1 = a1();
            }
        }
        sr8VarA1.d(nl7Var);
        return sr8VarA1.a(i, nl7Var.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.dw6
    public final int g(nl7 nl7Var, fs7 fs7Var, int i) {
        sr8 sr8VarA1;
        g6c g6cVar = this.M1;
        if (g6cVar == null) {
            sr8VarA1 = a1();
        } else {
            if (!g6cVar.c) {
                g6cVar = null;
            }
            if (g6cVar == null || (sr8VarA1 = g6cVar.d) == null) {
                sr8VarA1 = a1();
            }
        }
        sr8VarA1.d(nl7Var);
        return d8f.c(sr8VarA1.e(nl7Var.getLayoutDirection()).f());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // defpackage.dw6
    public final int o0(nl7 nl7Var, fs7 fs7Var, int i) {
        sr8 sr8VarA1;
        g6c g6cVar = this.M1;
        if (g6cVar == null) {
            sr8VarA1 = a1();
        } else {
            if (!g6cVar.c) {
                g6cVar = null;
            }
            if (g6cVar == null || (sr8VarA1 = g6cVar.d) == null) {
                sr8VarA1 = a1();
            }
        }
        sr8VarA1.d(nl7Var);
        return sr8VarA1.a(i, nl7Var.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0016  */
    @Override // defpackage.oc4
    public final void w0(nw6 nw6Var) {
        sr8 sr8VarA1;
        if (this.B1) {
            g6c g6cVar = this.M1;
            if (g6cVar == null) {
                sr8VarA1 = a1();
            } else {
                if (!g6cVar.c) {
                    g6cVar = null;
                }
                if (g6cVar == null || (sr8VarA1 = g6cVar.d) == null) {
                    sr8VarA1 = a1();
                }
            }
            fo foVar = sr8VarA1.j;
            if (foVar == null) {
                r86.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.K1 + ", textSubstitution=" + this.M1 + ')');
                rr3.d();
                return;
            }
            qi1 qi1VarB = nw6Var.a.b.B();
            boolean z = sr8VarA1.k;
            if (z) {
                long j = sr8VarA1.l;
                qi1VarB.i();
                qi1VarB.m(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
            }
            try {
                i6c i6cVar = this.D1;
                jhb jhbVar = i6cVar.a;
                g2c g2cVar = jhbVar.m;
                if (g2cVar == null) {
                    g2cVar = g2c.b;
                }
                g2c g2cVar2 = g2cVar;
                b3b b3bVar = jhbVar.n;
                if (b3bVar == null) {
                    b3bVar = b3b.d;
                }
                b3b b3bVar2 = b3bVar;
                qc4 qc4Var = jhbVar.p;
                if (qc4Var == null) {
                    qc4Var = tz4.a;
                }
                qc4 qc4Var2 = qc4Var;
                f11 f11VarB = jhbVar.a.b();
                if (f11VarB != null) {
                    foVar.g(qi1VarB, f11VarB, i6cVar.a.a.c(), b3bVar2, g2cVar2, qc4Var2);
                } else {
                    long jB = qv2.j;
                    if (jB == 16) {
                        jB = i6cVar.b() != 16 ? i6cVar.b() : qv2.b;
                    }
                    foVar.f(qi1VarB, jB, b3bVar2, g2cVar2, qc4Var2);
                }
            } finally {
                if (z) {
                    qi1VarB.o();
                }
            }
        }
    }
}
