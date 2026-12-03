package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fa extends utb implements Function1 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fa(Object obj, jf3 jf3Var, int i) {
        super(1, jf3Var);
        this.a = i;
        this.c = obj;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                return new fa((q34) obj, jf3Var, 0);
            case 1:
                return new fa((db1) obj, jf3Var, 1);
            case 2:
                return new fa((hk1) obj, jf3Var, 2);
            case 3:
                return new fa((m54) obj, jf3Var, 3);
            case 4:
                return new fa((wx3) obj, jf3Var, 4);
            case 5:
                return new fa((h4b) obj, jf3Var, 5);
            case 6:
                return new fa((da) obj, jf3Var, 6);
            case 7:
                return new fa((vy3) obj, jf3Var, 7);
            case 8:
                return new fa((tq5) obj, jf3Var, 8);
            case 9:
                return new fa((rd6) obj, jf3Var, 9);
            case 10:
                return new fa((ita) obj, jf3Var, 10);
            case 11:
                return new fa((z29) obj, jf3Var, 11);
            case 12:
                return new fa((l3c) obj, jf3Var, 12);
            case 13:
                return new fa((x9c) obj, jf3Var, 13);
            default:
                return new fa((wkc) obj, jf3Var, 14);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        jf3 jf3Var = (jf3) obj;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
        }
        return ((fa) create(jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e7, code lost:
    
        if (r9 == r4) goto L62;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
