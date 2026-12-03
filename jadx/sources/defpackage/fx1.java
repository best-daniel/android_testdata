package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fx1 extends utb implements bb5 {
    public final /* synthetic */ o32 X;
    public r28 a;
    public float b;
    public int c;
    public final /* synthetic */ y28 d;
    public final /* synthetic */ yr e;
    public final /* synthetic */ xh3 f;
    public final /* synthetic */ Function1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx1(y28 y28Var, yr yrVar, xh3 xh3Var, Function1 function1, o32 o32Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = y28Var;
        this.e = yrVar;
        this.f = xh3Var;
        this.g = function1;
        this.X = o32Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new fx1(this.d, this.e, this.f, this.g, this.X, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((fx1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ea, code lost:
    
        if (defpackage.zmf.d((long) (r1 * 1000.0d), r14) == r11) goto L46;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
