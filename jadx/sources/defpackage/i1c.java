package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i1c extends t08 implements dw6, oc4, tta {
    public su C1;
    public i6c D1;
    public v55 E1;
    public Function1 F1;
    public int G1;
    public boolean H1;
    public int I1;
    public int J1;
    public List K1;
    public Function1 L1;
    public tsa M1;
    public ph0 N1;
    public Function1 O1;
    public Map P1;
    public p48 Q1;
    public g1c R1;
    public h1c S1;

    public i1c(su suVar, i6c i6cVar, v55 v55Var, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function2, tsa tsaVar, ph0 ph0Var, Function1 function3) {
        this.C1 = suVar;
        this.D1 = i6cVar;
        this.E1 = v55Var;
        this.F1 = function1;
        this.G1 = i;
        this.H1 = z;
        this.I1 = i2;
        this.J1 = i3;
        this.K1 = list;
        this.L1 = function2;
        this.M1 = tsaVar;
        this.N1 = ph0Var;
        this.O1 = function3;
    }

    @Override // defpackage.dw6
    public final int A0(nl7 nl7Var, fs7 fs7Var, int i) {
        return d8f.c(c1(nl7Var).e(nl7Var.getLayoutDirection()).e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [g1c] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // defpackage.tta
    public final void J0(eua euaVar) {
        g1c g1cVar = this.R1;
        ?? r0 = g1cVar;
        if (g1cVar == null) {
            final int i = 0;
            ?? r1 = new Function1(this) { // from class: g1c
                public final /* synthetic */ i1c b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean z;
                    int i2 = i;
                    f5c f5cVar = null;
                    i1c i1cVar = this.b;
                    switch (i2) {
                        case 0:
                            List list = (List) obj;
                            f5c f5cVar2 = i1cVar.b1().o;
                            if (f5cVar2 != null) {
                                e5c e5cVar = f5cVar2.a;
                                f5c f5cVar3 = new f5c(new e5c(e5cVar.a, i6c.e(i1cVar.D1, qv2.j, 0L, null, null, 0L, 0, 0L, 16777214), e5cVar.c, e5cVar.d, e5cVar.e, e5cVar.f, e5cVar.g, e5cVar.h, e5cVar.i, e5cVar.j), f5cVar2.b, f5cVar2.c);
                                list.add(f5cVar3);
                                f5cVar = f5cVar3;
                            }
                            return Boolean.valueOf(f5cVar != null);
                        case 1:
                            su suVar = (su) obj;
                            h1c h1cVar = i1cVar.S1;
                            bn4 bn4Var = bn4.a;
                            if (h1cVar == null) {
                                h1c h1cVar2 = new h1c(i1cVar.C1, suVar);
                                p48 p48Var = new p48(suVar, i1cVar.D1, i1cVar.E1, i1cVar.G1, i1cVar.H1, i1cVar.I1, i1cVar.J1, bn4Var, i1cVar.N1);
                                p48Var.d(i1cVar.b1().k);
                                h1cVar2.d = p48Var;
                                i1cVar.S1 = h1cVar2;
                            } else if (!rg6.d(suVar, h1cVar.b)) {
                                h1cVar.b = suVar;
                                p48 p48Var2 = h1cVar.d;
                                if (p48Var2 != null) {
                                    i6c i6cVar = i1cVar.D1;
                                    v55 v55Var = i1cVar.E1;
                                    int i3 = i1cVar.G1;
                                    boolean z2 = i1cVar.H1;
                                    int i4 = i1cVar.I1;
                                    int i5 = i1cVar.J1;
                                    ph0 ph0Var = i1cVar.N1;
                                    p48Var2.a = suVar;
                                    p48Var2.f(i6cVar);
                                    p48Var2.b = v55Var;
                                    p48Var2.c = i3;
                                    p48Var2.d = z2;
                                    p48Var2.e = i4;
                                    p48Var2.f = i5;
                                    p48Var2.g = bn4Var;
                                    p48Var2.h = ph0Var;
                                    p48Var2.s = (p48Var2.s << 2) | 2;
                                    p48Var2.m = null;
                                    p48Var2.o = null;
                                    p48Var2.q = -1;
                                    p48Var2.p = -1;
                                    p48Var2.r = null;
                                }
                            }
                            gwe.d(i1cVar);
                            v3f.e(i1cVar);
                            pof.b(i1cVar);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            h1c h1cVar3 = i1cVar.S1;
                            if (h1cVar3 == null) {
                                z = false;
                            } else {
                                Function1 function1 = i1cVar.O1;
                                if (function1 != null) {
                                    function1.invoke(h1cVar3);
                                }
                                h1c h1cVar4 = i1cVar.S1;
                                if (h1cVar4 != null) {
                                    h1cVar4.c = zBooleanValue;
                                }
                                gwe.d(i1cVar);
                                v3f.e(i1cVar);
                                pof.b(i1cVar);
                                z = true;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.R1 = r1;
            r0 = r1;
        }
        su suVar = this.C1;
        fq6[] fq6VarArr = cua.a;
        euaVar.a(aua.C, kv2.m(suVar));
        h1c h1cVar = this.S1;
        if (h1cVar != null) {
            su suVar2 = h1cVar.b;
            dua duaVar = aua.D;
            fq6[] fq6VarArr2 = cua.a;
            fq6 fq6Var = fq6VarArr2[16];
            euaVar.a(duaVar, suVar2);
            boolean z = h1cVar.c;
            dua duaVar2 = aua.E;
            fq6 fq6Var2 = fq6VarArr2[17];
            euaVar.a(duaVar2, Boolean.valueOf(z));
        }
        final int i2 = 1;
        euaVar.a(pta.l, new v4(null, new Function1(this) { // from class: g1c
            public final /* synthetic */ i1c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z2;
                int i3 = i2;
                f5c f5cVar = null;
                i1c i1cVar = this.b;
                switch (i3) {
                    case 0:
                        List list = (List) obj;
                        f5c f5cVar2 = i1cVar.b1().o;
                        if (f5cVar2 != null) {
                            e5c e5cVar = f5cVar2.a;
                            f5c f5cVar3 = new f5c(new e5c(e5cVar.a, i6c.e(i1cVar.D1, qv2.j, 0L, null, null, 0L, 0, 0L, 16777214), e5cVar.c, e5cVar.d, e5cVar.e, e5cVar.f, e5cVar.g, e5cVar.h, e5cVar.i, e5cVar.j), f5cVar2.b, f5cVar2.c);
                            list.add(f5cVar3);
                            f5cVar = f5cVar3;
                        }
                        return Boolean.valueOf(f5cVar != null);
                    case 1:
                        su suVar3 = (su) obj;
                        h1c h1cVar2 = i1cVar.S1;
                        bn4 bn4Var = bn4.a;
                        if (h1cVar2 == null) {
                            h1c h1cVar3 = new h1c(i1cVar.C1, suVar3);
                            p48 p48Var = new p48(suVar3, i1cVar.D1, i1cVar.E1, i1cVar.G1, i1cVar.H1, i1cVar.I1, i1cVar.J1, bn4Var, i1cVar.N1);
                            p48Var.d(i1cVar.b1().k);
                            h1cVar3.d = p48Var;
                            i1cVar.S1 = h1cVar3;
                        } else if (!rg6.d(suVar3, h1cVar2.b)) {
                            h1cVar2.b = suVar3;
                            p48 p48Var2 = h1cVar2.d;
                            if (p48Var2 != null) {
                                i6c i6cVar = i1cVar.D1;
                                v55 v55Var = i1cVar.E1;
                                int i4 = i1cVar.G1;
                                boolean z3 = i1cVar.H1;
                                int i5 = i1cVar.I1;
                                int i6 = i1cVar.J1;
                                ph0 ph0Var = i1cVar.N1;
                                p48Var2.a = suVar3;
                                p48Var2.f(i6cVar);
                                p48Var2.b = v55Var;
                                p48Var2.c = i4;
                                p48Var2.d = z3;
                                p48Var2.e = i5;
                                p48Var2.f = i6;
                                p48Var2.g = bn4Var;
                                p48Var2.h = ph0Var;
                                p48Var2.s = (p48Var2.s << 2) | 2;
                                p48Var2.m = null;
                                p48Var2.o = null;
                                p48Var2.q = -1;
                                p48Var2.p = -1;
                                p48Var2.r = null;
                            }
                        }
                        gwe.d(i1cVar);
                        v3f.e(i1cVar);
                        pof.b(i1cVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        h1c h1cVar4 = i1cVar.S1;
                        if (h1cVar4 == null) {
                            z2 = false;
                        } else {
                            Function1 function1 = i1cVar.O1;
                            if (function1 != null) {
                                function1.invoke(h1cVar4);
                            }
                            h1c h1cVar5 = i1cVar.S1;
                            if (h1cVar5 != null) {
                                h1cVar5.c = zBooleanValue;
                            }
                            gwe.d(i1cVar);
                            v3f.e(i1cVar);
                            pof.b(i1cVar);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final int i3 = 2;
        euaVar.a(pta.m, new v4(null, new Function1(this) { // from class: g1c
            public final /* synthetic */ i1c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z2;
                int i4 = i3;
                f5c f5cVar = null;
                i1c i1cVar = this.b;
                switch (i4) {
                    case 0:
                        List list = (List) obj;
                        f5c f5cVar2 = i1cVar.b1().o;
                        if (f5cVar2 != null) {
                            e5c e5cVar = f5cVar2.a;
                            f5c f5cVar3 = new f5c(new e5c(e5cVar.a, i6c.e(i1cVar.D1, qv2.j, 0L, null, null, 0L, 0, 0L, 16777214), e5cVar.c, e5cVar.d, e5cVar.e, e5cVar.f, e5cVar.g, e5cVar.h, e5cVar.i, e5cVar.j), f5cVar2.b, f5cVar2.c);
                            list.add(f5cVar3);
                            f5cVar = f5cVar3;
                        }
                        return Boolean.valueOf(f5cVar != null);
                    case 1:
                        su suVar3 = (su) obj;
                        h1c h1cVar2 = i1cVar.S1;
                        bn4 bn4Var = bn4.a;
                        if (h1cVar2 == null) {
                            h1c h1cVar3 = new h1c(i1cVar.C1, suVar3);
                            p48 p48Var = new p48(suVar3, i1cVar.D1, i1cVar.E1, i1cVar.G1, i1cVar.H1, i1cVar.I1, i1cVar.J1, bn4Var, i1cVar.N1);
                            p48Var.d(i1cVar.b1().k);
                            h1cVar3.d = p48Var;
                            i1cVar.S1 = h1cVar3;
                        } else if (!rg6.d(suVar3, h1cVar2.b)) {
                            h1cVar2.b = suVar3;
                            p48 p48Var2 = h1cVar2.d;
                            if (p48Var2 != null) {
                                i6c i6cVar = i1cVar.D1;
                                v55 v55Var = i1cVar.E1;
                                int i5 = i1cVar.G1;
                                boolean z3 = i1cVar.H1;
                                int i6 = i1cVar.I1;
                                int i7 = i1cVar.J1;
                                ph0 ph0Var = i1cVar.N1;
                                p48Var2.a = suVar3;
                                p48Var2.f(i6cVar);
                                p48Var2.b = v55Var;
                                p48Var2.c = i5;
                                p48Var2.d = z3;
                                p48Var2.e = i6;
                                p48Var2.f = i7;
                                p48Var2.g = bn4Var;
                                p48Var2.h = ph0Var;
                                p48Var2.s = (p48Var2.s << 2) | 2;
                                p48Var2.m = null;
                                p48Var2.o = null;
                                p48Var2.q = -1;
                                p48Var2.p = -1;
                                p48Var2.r = null;
                            }
                        }
                        gwe.d(i1cVar);
                        v3f.e(i1cVar);
                        pof.b(i1cVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        h1c h1cVar4 = i1cVar.S1;
                        if (h1cVar4 == null) {
                            z2 = false;
                        } else {
                            Function1 function1 = i1cVar.O1;
                            if (function1 != null) {
                                function1.invoke(h1cVar4);
                            }
                            h1c h1cVar5 = i1cVar.S1;
                            if (h1cVar5 != null) {
                                h1cVar5.c = zBooleanValue;
                            }
                            gwe.d(i1cVar);
                            v3f.e(i1cVar);
                            pof.b(i1cVar);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        euaVar.a(pta.n, new v4(null, new eda(this, 18)));
        cua.a(euaVar, r0);
    }

    @Override // defpackage.t08
    public final boolean P0() {
        return false;
    }

    public final void a1(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            p48 p48VarB1 = b1();
            su suVar = this.C1;
            i6c i6cVar = this.D1;
            v55 v55Var = this.E1;
            int i = this.G1;
            boolean z5 = this.H1;
            int i2 = this.I1;
            int i3 = this.J1;
            List list = this.K1;
            ph0 ph0Var = this.N1;
            p48VarB1.a = suVar;
            p48VarB1.f(i6cVar);
            p48VarB1.b = v55Var;
            p48VarB1.c = i;
            p48VarB1.d = z5;
            p48VarB1.e = i2;
            p48VarB1.f = i3;
            p48VarB1.g = list;
            p48VarB1.h = ph0Var;
            p48VarB1.s = (p48VarB1.s << 2) | 2;
            p48VarB1.m = null;
            p48VarB1.o = null;
            p48VarB1.q = -1;
            p48VarB1.p = -1;
            p48VarB1.r = null;
        }
        if (this.B1) {
            if (z2 || (z && this.R1 != null)) {
                gwe.d(this);
            }
            if (z2 || z3 || z4) {
                v3f.e(this);
                pof.b(this);
            }
            if (z) {
                pof.b(this);
            }
        }
    }

    public final p48 b1() {
        p48 p48Var = this.Q1;
        if (p48Var == null) {
            p48 p48Var2 = new p48(this.C1, this.D1, this.E1, this.G1, this.H1, this.I1, this.J1, this.K1, this.N1);
            this.Q1 = p48Var2;
            p48Var = p48Var2;
        }
        p48Var.getClass();
        return p48Var;
    }

    public final p48 c1(p24 p24Var) {
        p48 p48Var;
        h1c h1cVar = this.S1;
        if (h1cVar != null && h1cVar.c && (p48Var = h1cVar.d) != null) {
            p48Var.d(p24Var);
            return p48Var;
        }
        p48 p48VarB1 = b1();
        p48VarB1.d(p24Var);
        return p48VarB1;
    }

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            p48 p48VarC1 = c1(ls7Var);
            boolean zC = p48VarC1.c(j, ls7Var.getLayoutDirection());
            f5c f5cVar = p48VarC1.o;
            if (f5cVar == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + p48VarC1);
            }
            long j2 = f5cVar.c;
            f5cVar.b.a.b();
            if (zC) {
                anf.h(this, 2).j1();
                Function1 function1 = this.F1;
                if (function1 != null) {
                    function1.invoke(f5cVar);
                }
                tsa tsaVar = this.M1;
                if (tsaVar != null) {
                    tsaVar.c(f5cVar);
                }
                Map linkedHashMap = this.P1;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                linkedHashMap.put(di.a, Integer.valueOf(Math.round(f5cVar.d)));
                linkedHashMap.put(di.b, Integer.valueOf(Math.round(f5cVar.e)));
                this.P1 = linkedHashMap;
            }
            Function1 function2 = this.L1;
            if (function2 != null) {
                function2.invoke(f5cVar.f);
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            p09 p09VarZ = fs7Var.z(ojf.c(i, i, i2, i2));
            Map map = this.P1;
            map.getClass();
            ks7 ks7VarW = ls7Var.w(i, i2, map, new e2(p09VarZ, 29));
            Trace.endSection();
            return ks7VarW;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean d1(Function1 function1, Function1 function2, tsa tsaVar, Function1 function3) {
        boolean z;
        if (this.F1 != function1) {
            this.F1 = function1;
            z = true;
        } else {
            z = false;
        }
        if (this.L1 != function2) {
            this.L1 = function2;
            z = true;
        }
        if (!rg6.d(this.M1, tsaVar)) {
            this.M1 = tsaVar;
            z = true;
        }
        if (this.O1 == function3) {
            return z;
        }
        this.O1 = function3;
        return true;
    }

    @Override // defpackage.dw6
    public final int e0(nl7 nl7Var, fs7 fs7Var, int i) {
        return c1(nl7Var).a(i, nl7Var.getLayoutDirection());
    }

    public final boolean e1(i6c i6cVar, List list, int i, int i2, boolean z, v55 v55Var, int i3, ph0 ph0Var) {
        boolean z2 = !this.D1.c(i6cVar);
        this.D1 = i6cVar;
        if (!rg6.d(this.K1, list)) {
            this.K1 = list;
            z2 = true;
        }
        if (this.J1 != i) {
            this.J1 = i;
            z2 = true;
        }
        if (this.I1 != i2) {
            this.I1 = i2;
            z2 = true;
        }
        if (this.H1 != z) {
            this.H1 = z;
            z2 = true;
        }
        if (!rg6.d(this.E1, v55Var)) {
            this.E1 = v55Var;
            z2 = true;
        }
        if (this.G1 != i3) {
            this.G1 = i3;
            z2 = true;
        }
        if (rg6.d(this.N1, ph0Var)) {
            return z2;
        }
        this.N1 = ph0Var;
        return true;
    }

    public final boolean f1(su suVar) {
        boolean zD = rg6.d(this.C1.b, suVar.b);
        boolean z = (zD && rg6.d(this.C1.a, suVar.a)) ? false : true;
        if (z) {
            this.C1 = suVar;
        }
        if (!zD) {
            this.S1 = null;
        }
        return z;
    }

    @Override // defpackage.dw6
    public final int g(nl7 nl7Var, fs7 fs7Var, int i) {
        return d8f.c(c1(nl7Var).e(nl7Var.getLayoutDirection()).f());
    }

    @Override // defpackage.dw6
    public final int o0(nl7 nl7Var, fs7 fs7Var, int i) {
        return c1(nl7Var).a(i, nl7Var.getLayoutDirection());
    }

    /* JADX WARN: Failed to calculate best type for var: r4v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v16 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v16 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v17 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v16 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // defpackage.oc4
    public final void w0(defpackage.nw6 r23) {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i1c.w0(nw6):void");
    }
}
