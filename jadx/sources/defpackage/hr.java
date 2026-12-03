package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hr extends utb implements bb5 {
    public final /* synthetic */ int a = 1;
    public int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(boolean z, long j, y68 y68Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.c = z;
        this.d = j;
        this.e = y68Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                long j = this.d;
                return new hr(this.c, (kr) obj2, j, jf3Var);
            default:
                return new hr(this.c, this.d, (y68) obj2, jf3Var);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((hr) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
    
        if (r0 == r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        if (r0 == r7) goto L32;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            int r0 = r10.a
            iic r6 = defpackage.iic.a
            boolean r1 = r10.c
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            zh3 r7 = defpackage.zh3.a
            r4 = 1
            java.lang.Object r8 = r10.e
            switch(r0) {
                case 0: goto L43;
                default: goto L11;
            }
        L11:
            y68 r8 = (defpackage.y68) r8
            int r0 = r10.b
            if (r0 == 0) goto L22
            if (r0 != r4) goto L1d
            defpackage.mwc.g(r11)
            goto L33
        L1d:
            defpackage.oq3.j(r3)
            r6 = r2
            goto L42
        L22:
            defpackage.mwc.g(r11)
            if (r1 == 0) goto L3b
            r10.b = r4
            long r0 = r10.d
            java.lang.Object r0 = defpackage.zmf.d(r0, r10)
            if (r0 != r7) goto L33
            r6 = r7
            goto L42
        L33:
            java.util.Set r0 = defpackage.i1a.a
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r8.setValue(r0)
            goto L42
        L3b:
            java.util.Set r0 = defpackage.i1a.a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r8.setValue(r0)
        L42:
            return r6
        L43:
            int r0 = r10.b
            r9 = 2
            if (r0 == 0) goto L5b
            if (r0 == r4) goto L56
            if (r0 != r9) goto L51
            defpackage.mwc.g(r11)
            r0 = r11
            goto L86
        L51:
            defpackage.oq3.j(r3)
            r6 = r2
            goto L8a
        L56:
            defpackage.mwc.g(r11)
            r0 = r11
            goto L72
        L5b:
            defpackage.mwc.g(r11)
            kr r8 = (defpackage.kr) r8
            pc8 r0 = r8.a
            if (r1 != 0) goto L77
            r10.b = r4
            r1 = 0
            long r3 = r10.d
            r5 = r10
            java.lang.Object r0 = r0.a(r1, r3, r5)
            if (r0 != r7) goto L72
            goto L84
        L72:
            uoc r0 = (defpackage.uoc) r0
            long r0 = r0.a
            goto L8a
        L77:
            r10.b = r9
            long r1 = r10.d
            r3 = 0
            r5 = r10
            java.lang.Object r0 = r0.a(r1, r3, r5)
            if (r0 != r7) goto L86
        L84:
            r6 = r7
            goto L8a
        L86:
            uoc r0 = (defpackage.uoc) r0
            long r0 = r0.a
        L8a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hr.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(boolean z, kr krVar, long j, jf3 jf3Var) {
        super(2, jf3Var);
        this.c = z;
        this.e = krVar;
        this.d = j;
    }
}
