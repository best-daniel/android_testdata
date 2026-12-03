package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ef2 extends utb implements bb5 {
    public final /* synthetic */ boolean A1;
    public final /* synthetic */ xh3 B1;
    public final /* synthetic */ yr C1;
    public final /* synthetic */ p24 X;
    public final /* synthetic */ y68 Y;
    public final /* synthetic */ y68 Z;
    public int a;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ma5 d;
    public final /* synthetic */ sd2 e;
    public final /* synthetic */ y68 f;
    public final /* synthetic */ ma5 g;
    public final /* synthetic */ ma5 y1;
    public final /* synthetic */ ma5 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef2(Bitmap bitmap, long j, ma5 ma5Var, sd2 sd2Var, y68 y68Var, ma5 ma5Var2, p24 p24Var, y68 y68Var2, y68 y68Var3, ma5 ma5Var3, ma5 ma5Var4, boolean z, xh3 xh3Var, yr yrVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.b = bitmap;
        this.c = j;
        this.d = ma5Var;
        this.e = sd2Var;
        this.f = y68Var;
        this.g = ma5Var2;
        this.X = p24Var;
        this.Y = y68Var2;
        this.Z = y68Var3;
        this.y1 = ma5Var3;
        this.z1 = ma5Var4;
        this.A1 = z;
        this.B1 = xh3Var;
        this.C1 = yrVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new ef2(this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, this.z1, this.A1, this.B1, this.C1, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((ef2) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        ma5 ma5Var = this.d;
        int i2 = 1;
        iic iicVar = iic.a;
        if (i == 0) {
            mwc.g(obj);
            Bitmap bitmap = this.b;
            if (bitmap != null) {
                y68 y68Var = this.f;
                if (((muc) y68Var.getValue()) == muc.a && !xa6.a(this.c, 0L)) {
                    kd2 kd2VarG = nwd.g(this.g, this.X, this.Y);
                    y68 y68Var2 = this.Z;
                    sd2 sd2Var = this.e;
                    if (kd2VarG == null) {
                        nwd.h(sd2Var, y68Var, y68Var2);
                        ma5Var.invoke();
                        return iicVar;
                    }
                    y68Var2.setValue(kd2VarG);
                    sd2Var.b(0.0f);
                    wye.e(this.B1, null, null, new jf2(nwd.f(this.y1, this.z1, this.A1, bitmap), this.e, this.C1, qf2.b, new fe2(y68Var, sd2Var, y68Var2, i2), this.Z, 1.0f, null), 3);
                    this.a = 1;
                    Object objB = al5.b(this);
                    zh3 zh3Var = zh3.a;
                    if (objB == zh3Var) {
                        return zh3Var;
                    }
                }
            }
            return iicVar;
        }
        if (i != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        ma5Var.invoke();
        return iicVar;
    }
}
