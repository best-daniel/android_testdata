package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class el1 extends utb implements bb5 {
    public final /* synthetic */ boolean[] X;
    public int a;
    public int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ w4b d;
    public final /* synthetic */ ma5 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ iha g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el1(boolean z, w4b w4bVar, ma5 ma5Var, boolean z2, iha ihaVar, boolean[] zArr, jf3 jf3Var) {
        super(2, jf3Var);
        this.c = z;
        this.d = w4bVar;
        this.e = ma5Var;
        this.f = z2;
        this.g = ihaVar;
        this.X = zArr;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new el1(this.c, this.d, this.e, this.f, this.g, this.X, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((el1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x009f A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        if (r8.d(r11) == r9) goto L49;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            int r0 = r11.b
            r1 = 0
            iic r2 = defpackage.iic.a
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            w4b r8 = r11.d
            zh3 r9 = defpackage.zh3.a
            if (r0 == 0) goto L37
            if (r0 == r7) goto L33
            if (r0 == r6) goto L2f
            if (r0 == r5) goto L2b
            if (r0 == r4) goto L24
            if (r0 != r3) goto L1e
            defpackage.mwc.g(r12)
            return r2
        L1e:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r11)
            return r1
        L24:
            int r0 = r11.a
            defpackage.mwc.g(r12)
            goto L94
        L2b:
            defpackage.mwc.g(r12)
            return r2
        L2f:
            defpackage.mwc.g(r12)
            return r2
        L33:
            defpackage.mwc.g(r12)
            goto L47
        L37:
            defpackage.mwc.g(r12)
            boolean r12 = r11.c
            if (r12 != 0) goto L4d
            r11.b = r7
            java.lang.Object r12 = r8.d(r11)
            if (r12 != r9) goto L47
            goto L9e
        L47:
            ma5 r11 = r11.e
            r11.invoke()
            return r2
        L4d:
            boolean r12 = r11.f
            r0 = 0
            if (r12 != 0) goto L59
            iha r12 = r11.g
            iha r10 = defpackage.iha.b
            if (r12 != r10) goto L59
            goto L5a
        L59:
            r7 = r0
        L5a:
            boolean[] r12 = r11.X
            boolean r12 = r12[r0]
            if (r12 == 0) goto L76
            r11.a = r7
            if (r7 == 0) goto L6d
            r11.b = r6
            java.lang.Object r11 = r8.b(r11)
            if (r11 != r9) goto L9f
            goto L9e
        L6d:
            r11.b = r5
            java.lang.Object r11 = r8.g(r11)
            if (r11 != r9) goto L9f
            goto L9e
        L76:
            if (r7 == 0) goto L9f
            dl1 r12 = new dl1
            r12.<init>(r8, r0)
            yp3 r12 = defpackage.m0f.e(r12)
            p8 r0 = new p8
            r5 = 8
            r0.<init>(r6, r1, r5)
            r11.a = r7
            r11.b = r4
            java.lang.Object r12 = defpackage.pj1.g(r12, r0, r11)
            if (r12 != r9) goto L93
            goto L9e
        L93:
            r0 = r7
        L94:
            r11.a = r0
            r11.b = r3
            java.lang.Object r11 = r8.b(r11)
            if (r11 != r9) goto L9f
        L9e:
            return r9
        L9f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
