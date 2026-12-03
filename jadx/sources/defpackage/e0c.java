package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e0c extends utb implements bb5 {
    public final /* synthetic */ long X;
    public int a;
    public int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ g0c e;
    public final /* synthetic */ String f;
    public final /* synthetic */ double g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0c(int i, int i2, g0c g0cVar, String str, double d, long j, jf3 jf3Var) {
        super(2, jf3Var);
        this.c = i;
        this.d = i2;
        this.e = g0cVar;
        this.f = str;
        this.g = d;
        this.X = j;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new e0c(this.c, this.d, this.e, this.f, this.g, this.X, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((e0c) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0038 -> B:17:0x003b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.b
            int r1 = r6.d
            r2 = 1
            if (r0 == 0) goto L16
            if (r0 != r2) goto Lf
            int r0 = r6.a
            defpackage.mwc.g(r7)
            goto L3b
        Lf:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            r6 = 0
            return r6
        L16:
            defpackage.mwc.g(r7)
            int r7 = r6.c
            if (r7 > r1) goto L40
            r0 = r7
        L1e:
            g0c r7 = r6.e
            ol5 r7 = r7.c
            java.lang.String r3 = r6.f
            double r4 = r6.g
            r7.a(r4, r3)
            if (r0 < r1) goto L2c
            goto L40
        L2c:
            r6.a = r0
            r6.b = r2
            long r3 = r6.X
            java.lang.Object r7 = defpackage.zmf.d(r3, r6)
            zh3 r3 = defpackage.zh3.a
            if (r7 != r3) goto L3b
            return r3
        L3b:
            if (r0 == r1) goto L40
            int r0 = r0 + 1
            goto L1e
        L40:
            iic r6 = defpackage.iic.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
