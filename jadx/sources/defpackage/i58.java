package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.b;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i58 implements qqc {
    public final Context a;
    public final tv2 b;
    public final n08 c;
    public final pqc d;
    public final Executor e;
    public final ScheduledExecutorService g;
    public final hx3 h;
    public final ArrayDeque i;
    public final SparseArray j;
    public final boolean k;
    public List l;
    public gj4 m;
    public ix3 n;
    public ax3 o;
    public a8b p;
    public boolean q;
    public boolean r;
    public volatile boolean t;
    public long s = -9223372036854775807L;
    public final SparseArray f = new SparseArray();

    public i58(Context context, hx3 hx3Var, tv2 tv2Var, pqc pqcVar, Executor executor, boolean z) {
        this.a = context;
        this.b = tv2Var;
        this.d = pqcVar;
        this.e = executor;
        this.k = z;
        String str = mmc.a;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new m63("Effect:MultipleInputVideoGraph:Thread", 2));
        this.g = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        n08 n08Var = new n08(2);
        this.c = n08Var;
        hx3 hx3VarA = hx3Var.a();
        hx3VarA.b = n08Var;
        hx3VarA.c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.h = new hx3(!hx3VarA.a, n08Var, scheduledExecutorServiceNewSingleThreadScheduledExecutor, hx3VarA.d, hx3VarA.e, hx3VarA.f, hx3VarA.g);
        this.i = new ArrayDeque();
        this.j = new SparseArray();
        this.p = a8b.c;
        f45 f45Var = b66.b;
        this.l = up9.e;
        this.m = gj4.G1;
    }

    public final hqc a(int i) {
        String str = mmc.a;
        SparseArray sparseArray = this.f;
        crf.q(sparseArray.indexOfKey(i) >= 0);
        return (hqc) sparseArray.get(i);
    }

    @Override // defpackage.qqc
    public final void b() throws VideoFrameProcessingException {
        crf.q(this.f.size() == 0 && this.o == null && this.n == null && !this.r);
        ix3 ix3VarB = this.h.b(this.a, this.b, this.k, n74.a, new o26(this, 9));
        this.n = ix3VarB;
        d58 d58Var = new d58(this);
        SparseArray sparseArray = (SparseArray) ix3VarB.f.X;
        crf.q(sparseArray.indexOfKey(3) >= 0);
        ((l96) sparseArray.get(3)).a.E(d58Var);
        ax3 ax3Var = new ax3(this.a, this.c, this.g, new r26(this, 10), new d58(this));
        this.o = ax3Var;
        ax3Var.k = this.m;
    }

    @Override // defpackage.qqc
    public final void c() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.qqc
    public final boolean d(int i) {
        return ((ix3) a(i)).g();
    }

    @Override // defpackage.qqc
    public final int e(int i) {
        g1 g1Var = (g1) ((ix3) a(i)).f.Z;
        if (g1Var != null) {
            return g1Var.s();
        }
        return 0;
    }

    @Override // defpackage.qqc
    public final void f(int i, int i2, b bVar, List list, long j) {
        ((ix3) a(i)).h(i2, j, bVar, list);
    }

    @Override // defpackage.qqc
    public final void flush() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f;
            if (i >= sparseArray.size()) {
                return;
            }
            ((ix3) ((hqc) sparseArray.get(sparseArray.keyAt(i)))).e();
            i++;
        }
    }

    @Override // defpackage.qqc
    public final void g(List list) {
        this.l = list;
    }

    @Override // defpackage.qqc
    public final void h(gj4 gj4Var) {
        this.m = gj4Var;
        ax3 ax3Var = this.o;
        if (ax3Var != null) {
            ax3Var.k = gj4Var;
        }
    }

    @Override // defpackage.qqc
    public final void i(int i) {
        SparseArray sparseArray = this.f;
        String str = mmc.a;
        crf.q(!(sparseArray.indexOfKey(i) >= 0));
        ax3 ax3Var = this.o;
        ax3Var.getClass();
        synchronized (ax3Var) {
            crf.q(!mmc.i(ax3Var.f, i));
            ax3Var.f.put(i, new zw3());
            if (ax3Var.o == -1) {
                ax3Var.o = i;
            }
        }
        hx3 hx3VarA = this.h.a();
        vs3 vs3Var = new vs3(this, i, 3);
        hx3VarA.d = vs3Var;
        hx3VarA.e = 2;
        this.f.put(i, new hx3(!hx3VarA.a, hx3VarA.b, hx3VarA.c, vs3Var, 2, hx3VarA.f, hx3VarA.g).b(this.a, this.b, true, this.e, new the(this, i, 9)));
    }

    @Override // defpackage.qqc
    public final Surface j(int i) {
        SparseArray sparseArray = (SparseArray) ((ix3) a(i)).f.X;
        String str = mmc.a;
        crf.q(sparseArray.indexOfKey(1) >= 0);
        return ((l96) sparseArray.get(1)).a.q();
    }

    @Override // defpackage.qqc
    public final void k(long j) {
        ix3 ix3Var = this.n;
        ix3Var.getClass();
        crf.o("Calling this method is not allowed when renderFramesAutomatically is enabled", !ix3Var.j);
        ix3Var.g.g(new vw3(ix3Var, j, 1));
    }

    @Override // defpackage.qqc
    public final boolean l(int i, Bitmap bitmap, kc3 kc3Var) {
        return ((ix3) a(i)).f(bitmap, kc3Var);
    }

    @Override // defpackage.qqc
    public final boolean m() {
        return this.t;
    }

    @Override // defpackage.qqc
    public final void n(atb atbVar) {
        ix3 ix3Var = this.n;
        ix3Var.getClass();
        ix3Var.j(atbVar);
    }

    @Override // defpackage.qqc
    public final void o(int i) {
        ((ix3) a(i)).k();
    }

    public final void p() {
        boolean z;
        x7c x7cVar = (x7c) this.i.peek();
        if (x7cVar == null) {
            return;
        }
        ix3 ix3Var = this.n;
        ix3Var.getClass();
        ff5 ff5Var = x7cVar.a;
        int i = ff5Var.c;
        int i2 = ff5Var.d;
        a8b a8bVar = this.p;
        if (i != a8bVar.a || i2 != a8bVar.b) {
            e75 e75Var = new e75();
            e75Var.G = this.b;
            e75Var.v = i;
            e75Var.w = i2;
            ix3Var.h(3, 0L, new b(e75Var), this.l);
            this.p = new a8b(i, i2);
        }
        int i3 = x7cVar.a.a;
        long j = x7cVar.b;
        crf.q(!ix3Var.w);
        q63 q63Var = ix3Var.m;
        synchronized (q63Var) {
            z = q63Var.b;
        }
        if (!z || ix3Var.x) {
            return;
        }
        g1 g1Var = (g1) ix3Var.f.Z;
        g1Var.getClass();
        g1Var.z(i3, j);
        this.i.remove();
        if (this.q && this.i.isEmpty()) {
            ix3Var.k();
        }
    }

    @Override // defpackage.qqc
    public final void release() {
        if (this.r) {
            return;
        }
        for (int i = 0; i < this.f.size(); i++) {
            SparseArray sparseArray = this.f;
            ((ix3) ((hqc) sparseArray.get(sparseArray.keyAt(i)))).i();
        }
        ax3 ax3Var = this.o;
        int i2 = 1;
        if (ax3Var != null) {
            synchronized (ax3Var) {
                try {
                    ax3Var.e.e(new ww3(ax3Var, i2));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.o = null;
        }
        ix3 ix3Var = this.n;
        if (ix3Var != null) {
            ix3Var.i();
            this.n = null;
        }
        this.g.submit(new hw3(this, 26));
        this.g.shutdown();
        try {
            this.g.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            q8f.p("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.r = true;
    }
}
