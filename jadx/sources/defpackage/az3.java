package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class az3 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ dm6 c;
    public final /* synthetic */ Function1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ az3(dm6 dm6Var, Function1 function1, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = dm6Var;
        this.d = function1;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Function1 function1 = this.d;
        dm6 dm6Var = this.c;
        switch (i) {
            case 0:
                return new az3(dm6Var, function1, jf3Var, 0);
            default:
                return new az3(dm6Var, function1, jf3Var, 1);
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
        return ((az3) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r9 == r5) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r9 == r5) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
    
        if (r9 == r5) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0076, code lost:
    
        if (r1.invoke(r8) == r5) goto L42;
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
            kotlin.jvm.functions.Function1 r1 = r8.d
            dm6 r2 = r8.c
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            zh3 r5 = defpackage.zh3.a
            r6 = 1
            r7 = 2
            switch(r0) {
                case 0: goto L4c;
                default: goto L10;
            }
        L10:
            int r0 = r8.b
            if (r0 == 0) goto L24
            if (r0 == r6) goto L20
            if (r0 != r7) goto L1c
            defpackage.mwc.g(r9)     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L4a
            goto L44
        L1c:
            defpackage.oq3.j(r4)
            goto L49
        L20:
            defpackage.mwc.g(r9)
            goto L32
        L24:
            defpackage.mwc.g(r9)
            if (r2 == 0) goto L34
            r8.b = r6
            java.lang.Object r9 = r2.join(r8)
            if (r9 != r5) goto L32
            goto L3c
        L32:
            iic r9 = (defpackage.iic) r9
        L34:
            r8.b = r7     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L4a
            java.lang.Object r9 = r1.invoke(r8)     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L4a
            if (r9 != r5) goto L44
        L3c:
            r3 = r5
            goto L49
        L3e:
            r8 = move-exception
            ev9 r9 = new ev9
            r9.<init>(r8)
        L44:
            gv9 r3 = new gv9
            r3.<init>(r9)
        L49:
            return r3
        L4a:
            r8 = move-exception
            throw r8
        L4c:
            int r0 = r8.b
            if (r0 == 0) goto L60
            if (r0 == r6) goto L5c
            if (r0 != r7) goto L58
            defpackage.mwc.g(r9)
            goto L7a
        L58:
            defpackage.oq3.j(r4)
            goto L7c
        L5c:
            defpackage.mwc.g(r9)
            goto L6e
        L60:
            defpackage.mwc.g(r9)
            if (r2 == 0) goto L70
            r8.b = r6
            java.lang.Object r9 = r2.join(r8)
            if (r9 != r5) goto L6e
            goto L78
        L6e:
            iic r9 = (defpackage.iic) r9
        L70:
            r8.b = r7
            java.lang.Object r8 = r1.invoke(r8)
            if (r8 != r5) goto L7a
        L78:
            r3 = r5
            goto L7c
        L7a:
            iic r3 = defpackage.iic.a
        L7c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
