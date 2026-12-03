package defpackage;

import androidx.compose.runtime.j;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dr8 implements tja {
    public final rz6 A;
    public final y68 B;
    public final y68 C;
    public final y68 D;
    public final y68 E;
    public final y68 F;
    public final y68 G;
    public boolean a;
    public vq8 b;
    public final y68 c;
    public final z71 d;
    public int e;
    public int f;
    public long g;
    public long h;
    public float i;
    public float j;
    public final jv3 k;
    public final boolean l;
    public final y68 m;
    public p24 n;
    public int o;
    public final s58 p;
    public final q58 q;
    public final q58 r;
    public final c34 s;
    public final c34 t;
    public final uz6 u;
    public final nq8 v;
    public final r26 w;
    public final ll0 x;
    public final y68 y;
    public final fy6 z;

    public dr8(int i, float f) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            r86.a("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        this.c = j.f(new nh8(0L));
        this.d = new z71(i, f, this);
        this.e = i;
        this.g = Long.MAX_VALUE;
        final int i2 = 0;
        this.k = new jv3(new Function1(this) { // from class: zq8
            public final /* synthetic */ dr8 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Long] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                vq8 vq8Var;
                int i3 = i2;
                iic iicVar = iic.a;
                vq8 vq8Var2 = null;
                dr8 dr8Var = this.b;
                switch (i3) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jE = fpd.e(dr8Var);
                        float f2 = dr8Var.i + fFloatValue;
                        long jP = qr7.p(f2);
                        dr8Var.i = f2 - jP;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j = jE + jP;
                            long jE2 = pj1.e(j, dr8Var.h, dr8Var.g);
                            ?? r0 = j != jE2;
                            long j2 = jE2 - jE;
                            float f3 = j2;
                            dr8Var.j = f3;
                            if (Math.abs(j2) != 0) {
                                ((tbb) dr8Var.F).setValue(Boolean.valueOf(f3 > 0.0f));
                                ((tbb) dr8Var.G).setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i4 = (int) j2;
                            int i5 = -i4;
                            vq8 vq8VarD = ((vq8) ((tbb) dr8Var.m).getValue()).d(i5);
                            if (vq8VarD == null || (vq8Var = dr8Var.b) == null) {
                                vq8Var2 = vq8VarD;
                            } else {
                                vq8 vq8VarD2 = vq8Var.d(i5);
                                if (vq8VarD2 != null) {
                                    dr8Var.b = vq8VarD2;
                                    vq8Var2 = vq8VarD;
                                }
                            }
                            if (vq8Var2 != null) {
                                dr8Var.h(vq8Var2, dr8Var.a, true);
                                dr8Var.B.setValue(iicVar);
                            } else {
                                z71 z71Var = dr8Var.d;
                                dr8 dr8Var2 = (dr8) z71Var.c;
                                mbb mbbVar = (mbb) z71Var.e;
                                mbbVar.m(mbbVar.k() + (dr8Var2.o() != 0 ? i4 / dr8Var2.o() : 0.0f));
                                lw6 lw6Var = (lw6) ((tbb) dr8Var.y).getValue();
                                if (lw6Var != null) {
                                    lw6Var.l();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j2);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        sz6 sz6Var = (sz6) obj;
                        abb abbVarP = xze.p();
                        Function1 function1E = abbVarP != null ? abbVarP.e() : null;
                        abb abbVarT = xze.t(abbVarP);
                        try {
                            sz6Var.a(dr8Var.e);
                            return iicVar;
                        } finally {
                            xze.v(abbVarP, abbVarT, function1E);
                        }
                }
            }
        });
        final int i3 = 1;
        this.l = true;
        this.m = j.e(fr8.b, pt2.g);
        this.n = fr8.a;
        this.p = new s58();
        this.q = j.c(-1);
        this.r = j.c(i);
        gj4 gj4Var = gj4.F1;
        em1 em1Var = new em1(this, 3);
        yaa yaaVar = vbb.a;
        this.s = new c34(em1Var, gj4Var);
        this.t = new c34(new em1(this, 4), gj4Var);
        uz6 uz6Var = new uz6(new Function1(this) { // from class: zq8
            public final /* synthetic */ dr8 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Long] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                vq8 vq8Var;
                int i4 = i3;
                iic iicVar = iic.a;
                vq8 vq8Var2 = null;
                dr8 dr8Var = this.b;
                switch (i4) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jE = fpd.e(dr8Var);
                        float f2 = dr8Var.i + fFloatValue;
                        long jP = qr7.p(f2);
                        dr8Var.i = f2 - jP;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j = jE + jP;
                            long jE2 = pj1.e(j, dr8Var.h, dr8Var.g);
                            ?? r0 = j != jE2;
                            long j2 = jE2 - jE;
                            float f3 = j2;
                            dr8Var.j = f3;
                            if (Math.abs(j2) != 0) {
                                ((tbb) dr8Var.F).setValue(Boolean.valueOf(f3 > 0.0f));
                                ((tbb) dr8Var.G).setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i5 = (int) j2;
                            int i6 = -i5;
                            vq8 vq8VarD = ((vq8) ((tbb) dr8Var.m).getValue()).d(i6);
                            if (vq8VarD == null || (vq8Var = dr8Var.b) == null) {
                                vq8Var2 = vq8VarD;
                            } else {
                                vq8 vq8VarD2 = vq8Var.d(i6);
                                if (vq8VarD2 != null) {
                                    dr8Var.b = vq8VarD2;
                                    vq8Var2 = vq8VarD;
                                }
                            }
                            if (vq8Var2 != null) {
                                dr8Var.h(vq8Var2, dr8Var.a, true);
                                dr8Var.B.setValue(iicVar);
                            } else {
                                z71 z71Var = dr8Var.d;
                                dr8 dr8Var2 = (dr8) z71Var.c;
                                mbb mbbVar = (mbb) z71Var.e;
                                mbbVar.m(mbbVar.k() + (dr8Var2.o() != 0 ? i5 / dr8Var2.o() : 0.0f));
                                lw6 lw6Var = (lw6) ((tbb) dr8Var.y).getValue();
                                if (lw6Var != null) {
                                    lw6Var.l();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j2);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        sz6 sz6Var = (sz6) obj;
                        abb abbVarP = xze.p();
                        Function1 function1E = abbVarP != null ? abbVarP.e() : null;
                        abb abbVarT = xze.t(abbVarP);
                        try {
                            sz6Var.a(dr8Var.e);
                            return iicVar;
                        } finally {
                            xze.v(abbVarP, abbVarT, function1E);
                        }
                }
            }
        });
        this.u = uz6Var;
        this.v = new nq8(new r26(this, 11), uz6Var, new em1(this, 5));
        this.w = new r26(5);
        this.x = new ll0();
        this.y = j.f(null);
        this.z = new fy6(this, 2);
        dd3.b(0, 0, 0, 0, 15);
        this.A = new rz6();
        this.B = mmf.e();
        this.C = mmf.e();
        Boolean bool = Boolean.FALSE;
        this.D = j.f(bool);
        this.E = j.f(bool);
        this.F = j.f(bool);
        this.G = j.f(bool);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r9.c(r7, r8, r0) == r5) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object s(defpackage.dr8 r6, defpackage.f78 r7, defpackage.bb5 r8, defpackage.kf3 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.cr8
            if (r0 == 0) goto L13
            r0 = r9
            cr8 r0 = (defpackage.cr8) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            cr8 r0 = new cr8
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.d
            int r1 = r0.f
            r2 = 0
            r3 = 2
            r4 = 1
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L40
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            dr8 r6 = r0.a
            defpackage.mwc.g(r9)
            goto L7b
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r2
        L33:
            utb r6 = r0.c
            r8 = r6
            bb5 r8 = (defpackage.bb5) r8
            f78 r7 = r0.b
            dr8 r6 = r0.a
            defpackage.mwc.g(r9)
            goto L55
        L40:
            defpackage.mwc.g(r9)
            r0.a = r6
            r0.b = r7
            r9 = r8
            utb r9 = (defpackage.utb) r9
            r0.c = r9
            r0.f = r4
            java.lang.Object r9 = r6.i(r0)
            if (r9 != r5) goto L55
            goto L7a
        L55:
            jv3 r9 = r6.k
            boolean r9 = r9.a()
            if (r9 != 0) goto L6a
            z71 r9 = r6.d
            int r9 = r9.c()
            q58 r1 = r6.r
            obb r1 = (defpackage.obb) r1
            r1.m(r9)
        L6a:
            jv3 r9 = r6.k
            r0.a = r6
            r0.b = r2
            r0.c = r2
            r0.f = r3
            java.lang.Object r7 = r9.c(r7, r8, r0)
            if (r7 != r5) goto L7b
        L7a:
            return r5
        L7b:
            q58 r6 = r6.q
            obb r6 = (defpackage.obb) r6
            r7 = -1
            r6.m(r7)
            iic r6 = defpackage.iic.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr8.s(dr8, f78, bb5, kf3):java.lang.Object");
    }

    public static Object t(dr8 dr8Var, int i, utb utbVar) {
        dr8Var.getClass();
        Object objC = dr8Var.c(f78.a, new v11(dr8Var, i, null, 12), utbVar);
        return objC == zh3.a ? objC : iic.a;
    }

    @Override // defpackage.tja
    public final boolean a() {
        return this.k.a();
    }

    @Override // defpackage.tja
    public final boolean b() {
        return ((Boolean) ((tbb) this.E).getValue()).booleanValue();
    }

    @Override // defpackage.tja
    public final Object c(f78 f78Var, bb5 bb5Var, kf3 kf3Var) {
        return s(this, f78Var, bb5Var, kf3Var);
    }

    @Override // defpackage.tja
    public final boolean d() {
        return ((Boolean) ((tbb) this.D).getValue()).booleanValue();
    }

    @Override // defpackage.tja
    public final float e(float f) {
        return this.k.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(int i, rib ribVar, kf3 kf3Var) {
        ar8 ar8Var;
        int i2;
        rib ribVar2;
        if (kf3Var instanceof ar8) {
            ar8Var = (ar8) kf3Var;
            int i3 = ar8Var.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ar8Var.e = i3 - Integer.MIN_VALUE;
            } else {
                ar8Var = new ar8(this, kf3Var);
            }
        } else {
            ar8Var = new ar8(this, kf3Var);
        }
        ar8 ar8Var2 = ar8Var;
        Object obj = ar8Var2.c;
        int i4 = ar8Var2.e;
        iic iicVar = iic.a;
        Object obj2 = zh3.a;
        if (i4 == 0) {
            mwc.g(obj);
            if ((i != this.d.c() || k() != 0.0f) && m() != 0) {
                ar8Var2.b = ribVar;
                ar8Var2.a = i;
                ar8Var2.e = 1;
                if (i(ar8Var2) != obj2) {
                    i2 = i;
                    ribVar2 = ribVar;
                }
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                mwc.g(obj);
                return iicVar;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = ar8Var2.a;
        rib ribVar3 = ar8Var2.b;
        mwc.g(obj);
        ribVar2 = ribVar3;
        bb5 br8Var = new br8(this, j(i2), o() * 0.0f, ribVar2, null);
        ar8Var2.b = null;
        ar8Var2.e = 2;
        return c(f78.a, br8Var, ar8Var2) == obj2 ? obj2 : iicVar;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:127:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:130:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:133:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:145:0x0310 A[Catch: all -> 0x034c, TryCatch #0 {all -> 0x034c, blocks: (B:137:0x02ee, B:140:0x02f7, B:143:0x0304, B:145:0x0310, B:153:0x0346, B:151:0x0340, B:148:0x0328), top: B:169:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0327  */
    /* JADX WARN: Code duplicated, block: B:148:0x0328 A[Catch: all -> 0x034c, TryCatch #0 {all -> 0x034c, blocks: (B:137:0x02ee, B:140:0x02f7, B:143:0x0304, B:145:0x0310, B:153:0x0346, B:151:0x0340, B:148:0x0328), top: B:169:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:150:0x033f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0340 A[Catch: all -> 0x034c, TryCatch #0 {all -> 0x034c, blocks: (B:137:0x02ee, B:140:0x02f7, B:143:0x0304, B:145:0x0310, B:153:0x0346, B:151:0x0340, B:148:0x0328), top: B:169:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0361  */
    /* JADX WARN: Code duplicated, block: B:161:0x0368  */
    /* JADX WARN: Code duplicated, block: B:164:0x0384  */
    /* JADX WARN: Code duplicated, block: B:169:0x02ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:96:0x021f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0226 A[LOOP:1: B:97:0x0224->B:98:0x0226, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r5v23, types: [int] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v57 */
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
    public final void h(vq8 vq8Var, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        Object obj;
        boolean z7;
        boolean z8;
        i61 i61Var;
        List list;
        int size;
        int i2;
        ?? r5;
        ?? r11;
        ?? r8;
        float f;
        long jE;
        long jD;
        long j;
        int i3;
        List list2 = vq8Var.a;
        int i4 = vq8Var.l;
        qs7 qs7Var = vq8Var.i;
        qs7 qs7Var2 = vq8Var.j;
        float f2 = vq8Var.k;
        this.u.e = list2.size();
        int i5 = vq8Var.b;
        this.o = vq8Var.c + i5;
        if (!z && this.a) {
            this.b = vq8Var;
            return;
        }
        boolean z9 = true;
        if (z) {
            this.a = true;
        }
        nq8 nq8Var = this.v;
        boolean z10 = this.l;
        z71 z71Var = this.d;
        if (!z2) {
            z71Var.getClass();
            z71Var.f = qs7Var2 != null ? qs7Var2.d : null;
            if (z71Var.b || !list2.isEmpty()) {
                z71Var.b = true;
                int i6 = qs7Var2 != null ? qs7Var2.a : 0;
                ((obb) ((q58) z71Var.d)).m(i6);
                ((nz6) z71Var.g).c(i6);
                ((mbb) z71Var.e).m(f2);
            }
            if (z10) {
                boolean z11 = z10;
                i46 i46Var = nq8Var.o;
                o58 o58Var = nq8Var.e;
                i46Var.b = vq8Var;
                i46Var.c = nq8Var.n;
                r26 r26Var = nq8Var.a;
                int i7 = nq8Var.g;
                int i8 = -1;
                float f3 = 0.0f;
                if (i7 != -1 && i7 != i46Var.x()) {
                    nq8Var.l = true;
                    if (i46Var.p()) {
                        int i9 = nq8Var.h;
                        if (i9 < 0) {
                            i9 = 0;
                        }
                        nq8Var.h = i9;
                        int iX = i46Var.s().a.isEmpty() ? -1 : i46Var.x() - 1;
                        if (iX != -1) {
                            int i10 = nq8Var.i;
                            if (i10 <= iX) {
                                iX = i10;
                            }
                            nq8Var.i = iX;
                        }
                        if (nq8Var.f <= 0.0f) {
                            nq8Var.f(i46Var.r(), nq8Var.m - 1);
                        } else {
                            nq8Var.f(0, i46Var.o());
                        }
                    }
                }
                nq8Var.m = i46Var.x();
                if (i46Var.p()) {
                    int size2 = i46Var.s().r.size() + i46Var.s().a.size() + i46Var.s().q.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        int size3 = i46Var.s().q.size();
                        float f4 = f3;
                        int size4 = i46Var.s().a.size();
                        if (i11 < size3) {
                            i = ((qs7) i46Var.s().q.get(i11)).a;
                        } else if (i11 < size3 || i11 >= size3 + size4) {
                            i = i11 >= size3 + size4 ? ((qs7) i46Var.s().r.get((i11 - size3) - size4)).a : i8;
                        } else {
                            i = ((qs7) i46Var.s().a.get(i11 - size3)).a;
                        }
                        int size5 = i46Var.s().q.size();
                        int size6 = i46Var.s().a.size();
                        if (i11 < size5) {
                            obj = ((qs7) i46Var.s().q.get(i11)).d;
                        } else if (i11 < size5 || i11 >= size5 + size6) {
                            obj = i11 >= size5 + size6 ? ((qs7) i46Var.s().r.get((i11 - size5) - size6)).d : i61.c;
                        } else {
                            obj = ((qs7) i46Var.s().a.get(i11 - size5)).d;
                        }
                        int i12 = i46Var.s().b;
                        if (i != -1) {
                            if (o58Var.a(i)) {
                                Object objB = o58Var.b(i);
                                objB.getClass();
                                int i13 = ((i61) objB).b;
                                Object objB2 = o58Var.b(i);
                                objB2.getClass();
                                z7 = z11;
                                Object obj2 = ((i61) objB2).a;
                                if (i13 != i12 || !rg6.d(obj2, obj)) {
                                    z8 = true;
                                    nq8Var.l = true;
                                }
                                i61Var = (i61) o58Var.b(i);
                                if (i61Var != null) {
                                    i61Var.b = i12;
                                    i61Var.a = obj;
                                } else {
                                    i61Var = new i61();
                                    i61Var.a = obj;
                                    i61Var.b = i12;
                                }
                                o58Var.i(i, i61Var);
                                nq8Var.h = Math.min(nq8Var.h, i);
                                nq8Var.i = Math.max(nq8Var.i, i);
                                list = (List) nq8Var.b.g(i);
                                if (list != null) {
                                    size = list.size();
                                    for (i2 = 0; i2 < size; i2++) {
                                        ((tz6) list.get(i2)).cancel();
                                    }
                                }
                            } else {
                                z7 = z11;
                            }
                            z8 = true;
                            i61Var = (i61) o58Var.b(i);
                            if (i61Var != null) {
                                i61Var.b = i12;
                                i61Var.a = obj;
                            } else {
                                i61Var = new i61();
                                i61Var.a = obj;
                                i61Var.b = i12;
                            }
                            o58Var.i(i, i61Var);
                            nq8Var.h = Math.min(nq8Var.h, i);
                            nq8Var.i = Math.max(nq8Var.i, i);
                            list = (List) nq8Var.b.g(i);
                            if (list != null) {
                                size = list.size();
                                while (i2 < size) {
                                    ((tz6) list.get(i2)).cancel();
                                }
                            }
                        } else {
                            z7 = z11;
                            z8 = true;
                        }
                        i11++;
                        f3 = f4;
                        z9 = z8;
                        z11 = z7;
                        i8 = -1;
                    }
                    z3 = z11;
                    z4 = z9;
                    float f5 = f3;
                    if (nq8Var.l) {
                        boolean z12 = nq8Var.f <= f5 ? z4 : false;
                        if (i46Var.p()) {
                            lof.d(i46Var.s());
                            z6 = false;
                            nq8Var.d(i46Var, i46Var.o(), i46Var.r(), i46Var.s().t != null ? ((dr8) r26Var.b).o : 0, i46Var.t(), i46Var.u(), 0.0f, z12);
                        } else {
                            z6 = false;
                        }
                        nq8Var.l = z6;
                        z5 = z6;
                    } else {
                        z5 = false;
                    }
                } else {
                    z3 = z11;
                    z4 = true;
                    z5 = false;
                    nq8Var.g();
                }
                nq8Var.g = i46Var.x();
                r5 = z5;
            }
            ((tbb) this.m).setValue(vq8Var);
            ((tbb) this.D).setValue(Boolean.valueOf(vq8Var.m));
            if (qs7Var != null) {
                i3 = qs7Var.a;
            } else {
                r11 = r5;
            }
            if (r11 == 0 || i4 != 0) {
                r11 = i3;
                r8 = z4;
            } else {
                r8 = r5;
            }
            ((tbb) this.E).setValue(Boolean.valueOf((boolean) r8));
            if (qs7Var != null) {
                this.e = qs7Var.a;
            }
            this.f = i4;
            abb abbVarP = xze.p();
            Function1 function1E = abbVarP != null ? abbVarP.e() : null;
            abb abbVarT = xze.t(abbVarP);
            if (z3) {
                try {
                    if (vq8Var.h < m() && Math.abs(this.j) > 0.5f) {
                        f = this.j;
                        if (l().e == an8.a) {
                            if (Math.signum(f) == Math.signum(-Float.intBitsToFloat((int) (p() & 4294967295L)))) {
                                if (q()) {
                                }
                            }
                        } else if (Math.signum(f) == Math.signum(-Float.intBitsToFloat((int) (p() >> 32)))) {
                            if (q()) {
                            }
                        }
                        nq8Var.e(this.j, vq8Var);
                    }
                } catch (Throwable th) {
                    xze.v(abbVarP, abbVarT, function1E);
                    throw th;
                }
            }
            xze.v(abbVarP, abbVarT, function1E);
            this.g = fr8.a(vq8Var, m());
            m();
            if (vq8Var.e == an8.b) {
                jE = vq8Var.e() >> 32;
            } else {
                jE = vq8Var.e() & 4294967295L;
            }
            int i14 = (int) jE;
            jD = pj1.d(vq8Var.n.u(i14, i5, -vq8Var.f, vq8Var.d), r5, i14);
            j = this.g;
            if (jD > j) {
                jD = j;
            }
            this.h = jD;
        }
        ((mbb) z71Var.e).m(f2);
        z4 = true;
        z3 = z10;
        r5 = 0;
        ((tbb) this.m).setValue(vq8Var);
        ((tbb) this.D).setValue(Boolean.valueOf(vq8Var.m));
        if (qs7Var != null) {
            i3 = qs7Var.a;
        } else {
            r11 = r5;
        }
        if (r11 == 0) {
            r11 = i3;
            r8 = z4;
        } else {
            r11 = i3;
            r8 = z4;
        }
        ((tbb) this.E).setValue(Boolean.valueOf((boolean) r8));
        if (qs7Var != null) {
            this.e = qs7Var.a;
        }
        this.f = i4;
        abb abbVarP2 = xze.p();
        Function1 function1E2 = abbVarP2 != null ? abbVarP2.e() : null;
        abb abbVarT2 = xze.t(abbVarP2);
        if (z3) {
            if (vq8Var.h < m()) {
                f = this.j;
                if (l().e == an8.a) {
                    if (Math.signum(f) == Math.signum(-Float.intBitsToFloat((int) (p() & 4294967295L)))) {
                        if (q()) {
                        }
                    }
                } else if (Math.signum(f) == Math.signum(-Float.intBitsToFloat((int) (p() >> 32)))) {
                    if (q()) {
                    }
                }
                nq8Var.e(this.j, vq8Var);
            }
        }
        xze.v(abbVarP2, abbVarT2, function1E2);
        this.g = fr8.a(vq8Var, m());
        m();
        if (vq8Var.e == an8.b) {
            jE = vq8Var.e() >> 32;
        } else {
            jE = vq8Var.e() & 4294967295L;
        }
        int i15 = (int) jE;
        jD = pj1.d(vq8Var.n.u(i15, i5, -vq8Var.f, vq8Var.d), r5, i15);
        j = this.g;
        if (jD > j) {
            jD = j;
        }
        this.h = jD;
    }

    public final Object i(kf3 kf3Var) {
        Object objI;
        return (((tbb) this.m).getValue() == fr8.b && (objI = this.x.i(kf3Var)) == zh3.a) ? objI : iic.a;
    }

    public final int j(int i) {
        if (m() > 0) {
            return pj1.d(i, 0, m() - 1);
        }
        return 0;
    }

    public final float k() {
        return ((mbb) this.d.e).k();
    }

    public final vq8 l() {
        return (vq8) ((tbb) this.m).getValue();
    }

    public abstract int m();

    public final int n() {
        return ((vq8) ((tbb) this.m).getValue()).b;
    }

    public final int o() {
        return ((vq8) ((tbb) this.m).getValue()).c + n();
    }

    public final long p() {
        return ((nh8) ((tbb) this.c).getValue()).a;
    }

    public final boolean q() {
        return ((int) Float.intBitsToFloat((int) (p() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (p() & 4294967295L))) == 0;
    }

    public final void r(int i, float f) {
        if (this.k.a()) {
            wye.e(((vq8) ((tbb) this.m).getValue()).s, null, null, new rq8(this, null, 2), 3);
        }
        u(f, i, false);
    }

    public final void u(float f, int i, boolean z) {
        z71 z71Var = this.d;
        int iC = z71Var.c();
        mbb mbbVar = (mbb) z71Var.e;
        if (iC != i || mbbVar.k() != f) {
            this.v.g();
        }
        ((obb) ((q58) z71Var.d)).m(i);
        ((nz6) z71Var.g).c(i);
        mbbVar.m(f);
        z71Var.f = null;
        if (!z) {
            this.C.setValue(iic.a);
            return;
        }
        lw6 lw6Var = (lw6) ((tbb) this.y).getValue();
        if (lw6Var != null) {
            lw6Var.l();
        }
    }
}
