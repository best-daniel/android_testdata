package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0c extends utb implements bb5 {
    public int a;
    public int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ g0c d;
    public final /* synthetic */ String e;
    public final /* synthetic */ double f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0c(int i, g0c g0cVar, String str, double d, long j, jf3 jf3Var) {
        super(2, jf3Var);
        this.c = i;
        this.d = g0cVar;
        this.e = str;
        this.f = d;
        this.g = j;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new f0c(this.c, this.d, this.e, this.f, this.g, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((f0c) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0036 -> B:16:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = r5.b
            r1 = 1
            if (r0 == 0) goto L14
            if (r0 != r1) goto Ld
            int r0 = r5.a
            defpackage.mwc.g(r6)
            goto L39
        Ld:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r5)
            r5 = 0
            return r5
        L14:
            defpackage.mwc.g(r6)
            int r6 = r5.c
            r0 = r6
        L1a:
            if (r0 <= 0) goto L3c
            g0c r6 = r5.d
            ol5 r6 = r6.c
            java.lang.String r2 = r5.e
            double r3 = r5.f
            r6.a(r3, r2)
            if (r0 > r1) goto L2a
            goto L3c
        L2a:
            r5.a = r0
            r5.b = r1
            long r2 = r5.g
            java.lang.Object r6 = defpackage.zmf.d(r2, r5)
            zh3 r2 = defpackage.zh3.a
            if (r6 != r2) goto L39
            return r2
        L39:
            int r0 = r0 + (-1)
            goto L1a
        L3c:
            iic r5 = defpackage.iic.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f0c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
