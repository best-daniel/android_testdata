package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class by3 extends utb implements bb5 {
    public final /* synthetic */ dy3 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by3(dy3 dy3Var, jf3 jf3Var, ArrayList arrayList, int i, int i2, int i3) {
        super(2, jf3Var);
        this.a = dy3Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new by3(this.a, jf3Var, this.b, this.c, this.d, this.e);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((by3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        mwc.g(obj);
        return this.a.m().e(this.b, this.c, this.d, this.e);
    }
}
