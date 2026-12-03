package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ff2 extends utb implements bb5 {
    public final /* synthetic */ sd2 X;
    public final /* synthetic */ y68 Y;
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ long b;
    public final /* synthetic */ ma5 c;
    public final /* synthetic */ y68 d;
    public final /* synthetic */ ma5 e;
    public final /* synthetic */ p24 f;
    public final /* synthetic */ y68 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff2(Bitmap bitmap, long j, ma5 ma5Var, y68 y68Var, ma5 ma5Var2, p24 p24Var, y68 y68Var2, sd2 sd2Var, y68 y68Var3, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = bitmap;
        this.b = j;
        this.c = ma5Var;
        this.d = y68Var;
        this.e = ma5Var2;
        this.f = p24Var;
        this.g = y68Var2;
        this.X = sd2Var;
        this.Y = y68Var3;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new ff2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        ff2 ff2Var = (ff2) create((xh3) obj, (jf3) obj2);
        iic iicVar = iic.a;
        ff2Var.invokeSuspend(iicVar);
        return iicVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        mwc.g(obj);
        if (this.a == null) {
            y68 y68Var = this.d;
            if (((muc) y68Var.getValue()) == muc.a && !xa6.a(this.b, 0L)) {
                if (nwd.g(this.e, this.f, this.g) == null) {
                    nwd.h(this.X, y68Var, this.Y);
                    this.c.invoke();
                }
            }
        }
        return iic.a;
    }
}
