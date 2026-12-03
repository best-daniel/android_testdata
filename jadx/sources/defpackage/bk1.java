package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bk1 extends utb implements bb5 {
    public AutoCloseable X;
    public int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ hk1 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk1(List list, jf3 jf3Var, boolean z, hk1 hk1Var, boolean z2, boolean z3, int i) {
        super(2, jf3Var);
        this.b = list;
        this.c = z;
        this.d = hk1Var;
        this.e = z2;
        this.f = z3;
        this.g = i;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new bk1(this.b, jf3Var, this.c, this.d, this.e, this.f, this.g);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((bk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad  */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d6, code lost:
    
        if (r0.q(1000000000, r12) == r9) goto L66;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
