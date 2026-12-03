package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bl2 extends utb implements bb5 {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ cl2 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ f05 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl2(boolean z, cl2 cl2Var, float f, float f2, f05 f05Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.b = z;
        this.c = cl2Var;
        this.d = f;
        this.e = f2;
        this.f = f05Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new bl2(this.b, this.c, this.d, this.e, this.f, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((bl2) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
    
        if (defpackage.yr.a(r2, r3, r11.f, null, null, r11, 12) == r10) goto L17;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            cl2 r0 = r11.c
            y68 r1 = r0.l
            yr r2 = r0.i
            int r3 = r11.a
            float r9 = r11.e
            r4 = 2
            r5 = 1
            zh3 r10 = defpackage.zh3.a
            if (r3 == 0) goto L23
            if (r3 == r5) goto L1f
            if (r3 != r4) goto L18
            defpackage.mwc.g(r12)
            goto L57
        L18:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r11)
            r11 = 0
            return r11
        L1f:
            defpackage.mwc.g(r12)
            goto L3a
        L23:
            defpackage.mwc.g(r12)
            boolean r12 = r11.b
            if (r12 != 0) goto L3a
            java.lang.Float r12 = new java.lang.Float
            float r3 = r11.d
            r12.<init>(r3)
            r11.a = r5
            java.lang.Object r12 = r2.g(r11, r12)
            if (r12 != r10) goto L3a
            goto L56
        L3a:
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r3 = r1
            tbb r3 = (defpackage.tbb) r3
            r3.setValue(r12)
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r9)
            r11.a = r4
            f05 r4 = r11.f
            r5 = 0
            r6 = 0
            r8 = 12
            r7 = r11
            java.lang.Object r11 = defpackage.yr.a(r2, r3, r4, r5, r6, r7, r8)
            if (r11 != r10) goto L57
        L56:
            return r10
        L57:
            mbb r11 = r0.k
            r11.m(r9)
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            tbb r1 = (defpackage.tbb) r1
            r1.setValue(r11)
            iic r11 = defpackage.iic.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
