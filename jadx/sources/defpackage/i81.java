package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i81 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ s81 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i81(s81 s81Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = s81Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        s81 s81Var = this.c;
        switch (i) {
            case 0:
                return new i81(s81Var, jf3Var, 0);
            default:
                return new i81(s81Var, jf3Var, 1);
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
        return ((i81) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (r4.f(r9, r8) == r3) goto L20;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.a
            r1 = 0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            zh3 r3 = defpackage.zh3.a
            s81 r4 = r8.c
            r5 = 1
            switch(r0) {
                case 0: goto L6b;
                default: goto Ld;
            }
        Ld:
            int r0 = r8.b
            r6 = 0
            r7 = 2
            if (r0 == 0) goto L23
            if (r0 == r5) goto L1f
            if (r0 != r7) goto L1b
            defpackage.mwc.g(r9)
            goto L65
        L1b:
            defpackage.oq3.j(r2)
            goto L6a
        L1f:
            defpackage.mwc.g(r9)
            goto L39
        L23:
            defpackage.mwc.g(r9)
            i13 r9 = r4.D1
            i13 r0 = r4.E1
            wx3[] r1 = new defpackage.wx3[r7]
            r1[r6] = r9
            r1[r5] = r0
            r8.b = r5
            java.lang.Object r9 = defpackage.xse.d(r1, r8)
            if (r9 != r3) goto L39
            goto L63
        L39:
            lpc r9 = r4.I1
            a71 r0 = r4.b
            r0.getClass()
            p71 r0 = r4.A1
            java.util.ArrayList r1 = r4.B1
            boolean r9 = r9.d(r6, r0, r1)
            if (r9 == 0) goto L68
            java.lang.String r9 = defpackage.ho4.a
            java.util.ArrayList r9 = r4.B1
            p71 r9 = defpackage.bqf.c(r9)
            if (r9 == 0) goto L68
            java.lang.String r0 = "s81"
            java.lang.String r1 = "Requesting switch to speaker for video call."
            android.util.Log.i(r0, r1)
            r8.b = r7
            java.lang.Object r8 = r4.f(r9, r8)
            if (r8 != r3) goto L65
        L63:
            r1 = r3
            goto L6a
        L65:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            goto L6a
        L68:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
        L6a:
            return r1
        L6b:
            int r0 = r8.b
            if (r0 == 0) goto L79
            if (r0 != r5) goto L75
            defpackage.mwc.g(r9)
            goto L8f
        L75:
            defpackage.oq3.j(r2)
            goto L91
        L79:
            defpackage.mwc.g(r9)
            a71 r9 = r4.b
            r9.getClass()
            v68 r9 = r4.X
            r8.b = r5
            y81 r0 = defpackage.y81.a
            java.lang.Object r8 = r9.emit(r0, r8)
            if (r8 != r3) goto L8f
            r1 = r3
            goto L91
        L8f:
            iic r1 = defpackage.iic.a
        L91:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i81.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
