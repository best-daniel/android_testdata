package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cy3 extends utb implements bb5 {
    public final /* synthetic */ long X;
    public int a;
    public final /* synthetic */ dy3 b;
    public final /* synthetic */ List c;
    public final /* synthetic */ List d;
    public final /* synthetic */ List e;
    public final /* synthetic */ sh7 f;
    public final /* synthetic */ pd g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy3(dy3 dy3Var, jf3 jf3Var, List list, List list2, List list3, sh7 sh7Var, pd pdVar, long j) {
        super(2, jf3Var);
        this.b = dy3Var;
        this.c = list;
        this.d = list2;
        this.e = list3;
        this.f = sh7Var;
        this.g = pdVar;
        this.X = j;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new cy3(this.b, jf3Var, this.c, this.d, this.e, this.f, this.g, this.X);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((cy3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        wx3 wx3VarA = this.b.m().a(this.c, this.d, this.e, this.f, this.g, this.X);
        this.a = 1;
        Object objW = ((i13) wx3VarA).w(this);
        zh3 zh3Var = zh3.a;
        return objW == zh3Var ? zh3Var : objW;
    }
}
