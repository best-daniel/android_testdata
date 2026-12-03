package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g09 extends utb implements bb5 {
    public final /* synthetic */ long X;
    public final /* synthetic */ dt0 Y;
    public final /* synthetic */ Context Z;
    public lr8 a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ j09 d;
    public final /* synthetic */ rd6 e;
    public final /* synthetic */ String f;
    public final /* synthetic */ l09 g;
    public final /* synthetic */ int y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g09(j09 j09Var, rd6 rd6Var, String str, l09 l09Var, long j, dt0 dt0Var, Context context, int i, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = j09Var;
        this.e = rd6Var;
        this.f = str;
        this.g = l09Var;
        this.X = j;
        this.Y = dt0Var;
        this.Z = context;
        this.y1 = i;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        g09 g09Var = new g09(this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, jf3Var);
        g09Var.c = obj;
        return g09Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((g09) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00df, code lost:
    
        if (r0 == r14) goto L51;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g09.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
