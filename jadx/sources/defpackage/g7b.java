package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.b;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g7b implements qqc {
    public final Context a;
    public final hx3 b;
    public final tv2 c;
    public final pqc d;
    public final Executor e;
    public final boolean f;
    public hqc g;
    public atb h;
    public b66 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public g7b(Context context, hx3 hx3Var, tv2 tv2Var, pqc pqcVar, Executor executor, boolean z) {
        this.a = context;
        this.b = hx3Var;
        this.c = tv2Var;
        this.d = pqcVar;
        this.e = executor;
        f45 f45Var = b66.b;
        this.i = up9.e;
        this.f = z;
        this.l = -1;
    }

    @Override // defpackage.qqc
    public final void c() {
        this.g.getClass();
        throw new UnsupportedOperationException("Replaying when enableReplayableCache is set to false");
    }

    @Override // defpackage.qqc
    public final boolean d(int i) {
        this.g.getClass();
        return ((ix3) this.g).g();
    }

    @Override // defpackage.qqc
    public final int e(int i) {
        this.g.getClass();
        g1 g1Var = (g1) ((ix3) this.g).f.Z;
        if (g1Var != null) {
            return g1Var.s();
        }
        return 0;
    }

    @Override // defpackage.qqc
    public final void f(int i, int i2, b bVar, List list, long j) {
        this.g.getClass();
        hqc hqcVar = this.g;
        x56 x56Var = new x56(4);
        x56Var.d(list);
        x56Var.d(this.i);
        ((ix3) hqcVar).h(i2, j, bVar, x56Var.g());
    }

    @Override // defpackage.qqc
    public final void flush() {
        this.g.getClass();
        ((ix3) this.g).e();
    }

    @Override // defpackage.qqc
    public final void g(List list) {
        this.i = b66.q(list);
    }

    @Override // defpackage.qqc
    public final void h(gj4 gj4Var) {
        crf.c("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", gj4Var.equals(gj4.G1));
    }

    @Override // defpackage.qqc
    public final void i(int i) throws VideoFrameProcessingException {
        crf.q(this.g == null && !this.j);
        crf.o("This VideoGraph supports only one input.", this.l == -1);
        this.l = i;
        ix3 ix3VarB = this.b.b(this.a, this.c, this.f, n74.a, new zq(this));
        this.g = ix3VarB;
        atb atbVar = this.h;
        if (atbVar != null) {
            ix3VarB.j(atbVar);
        }
    }

    @Override // defpackage.qqc
    public final Surface j(int i) {
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((ix3) this.g).f.X;
        String str = mmc.a;
        crf.q(sparseArray.indexOfKey(1) >= 0);
        return ((l96) sparseArray.get(1)).a.q();
    }

    @Override // defpackage.qqc
    public final void k(long j) {
        this.g.getClass();
        ix3 ix3Var = (ix3) this.g;
        crf.o("Calling this method is not allowed when renderFramesAutomatically is enabled", !ix3Var.j);
        ix3Var.g.g(new vw3(ix3Var, j, 1));
    }

    @Override // defpackage.qqc
    public final boolean l(int i, Bitmap bitmap, kc3 kc3Var) {
        this.g.getClass();
        return ((ix3) this.g).f(bitmap, kc3Var);
    }

    @Override // defpackage.qqc
    public final boolean m() {
        return this.k;
    }

    @Override // defpackage.qqc
    public final void n(atb atbVar) {
        this.h = atbVar;
        hqc hqcVar = this.g;
        if (hqcVar != null) {
            ((ix3) hqcVar).j(atbVar);
        }
    }

    @Override // defpackage.qqc
    public final void o(int i) {
        this.g.getClass();
        ((ix3) this.g).k();
    }

    @Override // defpackage.qqc
    public final void release() {
        if (this.j) {
            return;
        }
        hqc hqcVar = this.g;
        if (hqcVar != null) {
            ((ix3) hqcVar).i();
        }
        this.j = true;
    }

    @Override // defpackage.qqc
    public final void b() {
    }
}
