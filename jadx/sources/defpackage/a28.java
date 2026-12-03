package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a28 extends utb implements bb5 {
    public final /* synthetic */ yr X;
    public final /* synthetic */ double Y;
    public final /* synthetic */ f05 Z;
    public double a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ double d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ f05 g;
    public final /* synthetic */ y68 y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a28(double d, boolean z, boolean z2, f05 f05Var, yr yrVar, double d2, f05 f05Var2, y68 y68Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = d;
        this.e = z;
        this.f = z2;
        this.g = f05Var;
        this.X = yrVar;
        this.Y = d2;
        this.Z = f05Var2;
        this.y1 = y68Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        a28 a28Var = new a28(this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, jf3Var);
        a28Var.c = obj;
        return a28Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((a28) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b4 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        if (r14.g(r15, r1) == r9) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        if (defpackage.c28.h(r0, r14, (float) r12, r1, r15) == r9) goto L38;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            java.lang.Object r0 = r15.c
            xh3 r0 = (defpackage.xh3) r0
            int r1 = r15.b
            iic r7 = defpackage.iic.a
            r2 = 4
            r3 = 3
            r4 = 2
            r6 = 1
            r8 = 0
            zh3 r9 = defpackage.zh3.a
            if (r1 == 0) goto L2d
            if (r1 == r6) goto L27
            if (r1 == r4) goto L27
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1d
            defpackage.mwc.g(r16)
            return r7
        L1d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r0)
            return r8
        L23:
            defpackage.mwc.g(r16)
            return r7
        L27:
            double r0 = r15.a
            defpackage.mwc.g(r16)
            goto L7f
        L2d:
            defpackage.mwc.g(r16)
            nf4 r1 = defpackage.c28.a
            y68 r1 = r15.y1
            java.lang.Object r10 = r1.getValue()
            java.lang.Number r10 = (java.lang.Number) r10
            double r10 = r10.doubleValue()
            double r12 = r15.d
            java.lang.Double r14 = java.lang.Double.valueOf(r12)
            r1.setValue(r14)
            int r1 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r1 <= 0) goto Lb4
            boolean r1 = r15.e
            if (r1 == 0) goto L54
            boolean r1 = r15.f
            if (r1 == 0) goto L54
            goto Lb4
        L54:
            double r12 = r15.Y
            f05 r1 = r15.g
            yr r14 = r15.X
            if (r1 != 0) goto L71
            float r0 = (float) r12
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r0)
            r15.c = r8
            r15.a = r10
            r15.b = r6
            java.lang.Object r0 = r14.g(r15, r1)
            if (r0 != r9) goto L6f
            goto Lb3
        L6f:
            r0 = r10
            goto L7f
        L71:
            float r6 = (float) r12
            r15.c = r8
            r15.a = r10
            r15.b = r4
            java.lang.Object r0 = defpackage.c28.h(r0, r14, r6, r1, r15)
            if (r0 != r9) goto L6f
            goto Lb3
        L7f:
            r4 = 1065353216(0x3f800000, float:1.0)
            f05 r6 = r15.Z
            yr r10 = r15.X
            if (r6 != 0) goto L99
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r4)
            r15.c = r8
            r15.a = r0
            r15.b = r3
            java.lang.Object r0 = r10.g(r15, r2)
            if (r0 != r9) goto Lb4
            goto Lb3
        L99:
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r4)
            r15.c = r8
            r15.a = r0
            r15.b = r2
            f05 r2 = r15.Z
            r1 = r3
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r15
            r0 = r10
            java.lang.Object r0 = defpackage.yr.a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r9) goto Lb4
        Lb3:
            return r9
        Lb4:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a28.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
