package defpackage;

import android.graphics.Bitmap;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hf2 implements PointerInputEventHandler {
    public final /* synthetic */ p24 a;
    public final /* synthetic */ usc b;
    public final /* synthetic */ y68 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ l5d e;
    public final /* synthetic */ long f;
    public final /* synthetic */ ma5 g;
    public final /* synthetic */ Bitmap h;
    public final /* synthetic */ xh3 i;
    public final /* synthetic */ ma5 j;
    public final /* synthetic */ y68 k;
    public final /* synthetic */ ma5 l;
    public final /* synthetic */ y68 m;
    public final /* synthetic */ sd2 n;
    public final /* synthetic */ yr o;
    public final /* synthetic */ ma5 p;
    public final /* synthetic */ y68 q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ yr s;
    public final /* synthetic */ ma5 t;
    public final /* synthetic */ ma5 u;
    public final /* synthetic */ ma5 v;
    public final /* synthetic */ y68 w;

    public hf2(p24 p24Var, usc uscVar, y68 y68Var, boolean z, l5d l5dVar, long j, ma5 ma5Var, Bitmap bitmap, xh3 xh3Var, ma5 ma5Var2, y68 y68Var2, ma5 ma5Var3, y68 y68Var3, sd2 sd2Var, yr yrVar, ma5 ma5Var4, y68 y68Var4, boolean z2, yr yrVar2, ma5 ma5Var5, ma5 ma5Var6, ma5 ma5Var7, y68 y68Var5) {
        this.a = p24Var;
        this.b = uscVar;
        this.c = y68Var;
        this.d = z;
        this.e = l5dVar;
        this.f = j;
        this.g = ma5Var;
        this.h = bitmap;
        this.i = xh3Var;
        this.j = ma5Var2;
        this.k = y68Var2;
        this.l = ma5Var3;
        this.m = y68Var3;
        this.n = sd2Var;
        this.o = yrVar;
        this.p = ma5Var4;
        this.q = y68Var4;
        this.r = z2;
        this.s = yrVar2;
        this.t = ma5Var5;
        this.u = ma5Var6;
        this.v = ma5Var7;
        this.w = y68Var5;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(f59 f59Var, jf3 jf3Var) {
        y68 y68Var = this.c;
        if (((muc) y68Var.getValue()) == muc.e) {
            return iic.a;
        }
        float fC = (float) (((double) this.a.c()) * 12.0d);
        return pn7.c(f59Var, new gf2(this.d, this.e, this.f, this.b.a(), this.g, fC, this.h, this.a, y68Var, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, null), jf3Var);
    }
}
