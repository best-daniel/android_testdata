package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b75 extends dv9 implements bb5 {
    public final /* synthetic */ int b;
    public int c;
    public Object d;
    public Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b75(Object obj, Object obj2, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.b = i;
        this.e = obj;
        this.f = obj2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.b;
        Object obj2 = this.f;
        switch (i) {
            case 0:
                b75 b75Var = new b75((lh3) this.e, (bb5) obj2, jf3Var, 0);
                b75Var.d = obj;
                return b75Var;
            case 1:
                b75 b75Var2 = new b75((j2c) obj2, jf3Var, 1);
                b75Var2.d = obj;
                return b75Var2;
            case 2:
                b75 b75Var3 = new b75((ma5) obj2, jf3Var, 2);
                b75Var3.e = obj;
                return b75Var3;
            case 3:
                b75 b75Var4 = new b75((ita) this.e, (nsa) obj2, jf3Var, 3);
                b75Var4.d = obj;
                return b75Var4;
            default:
                b75 b75Var5 = new b75((u49) this.e, (oo9) obj2, jf3Var, 4);
                b75Var5.d = obj;
                return b75Var5;
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.b;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((b75) create((ztb) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                return ((b75) create((ztb) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 2:
                return ((b75) create((xua) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((b75) create((ztb) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((b75) create((ztb) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0231 A[Catch: CancellationException -> 0x0217, TRY_ENTER, TryCatch #1 {CancellationException -> 0x0217, blocks: (B:121:0x0231, B:124:0x023f, B:111:0x0212, B:116:0x021f), top: B:139:0x01f6 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x023e  */
    /* JADX WARN: Code duplicated, block: B:124:0x023f A[Catch: CancellationException -> 0x0217, PHI: r5
      0x023f: PHI (r5v3 ztb) = (r5v34 ztb), (r5v35 ztb) binds: [B:122:0x023c, B:116:0x021f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0217, blocks: (B:121:0x0231, B:124:0x023f, B:111:0x0212, B:116:0x021f), top: B:139:0x01f6 }] */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x0248 -> B:119:0x022b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x025a -> B:119:0x022b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a6 -> B:34:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x016a -> B:75:0x016b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x01c2 -> B:92:0x01c6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:123:0x023e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b75.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b75(Object obj, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.b = i;
        this.f = obj;
    }
}
