package defpackage;

import androidx.media3.common.b;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b1c extends g1 {
    public rbc d;
    public d58 e;
    public n95 f;
    public final we5 g;

    public b1c(we5 we5Var, dqc dqcVar) {
        super(dqcVar);
        this.g = we5Var;
    }

    @Override // defpackage.g1
    public final void D(n95 n95Var, boolean z) {
        this.f = n95Var;
    }

    @Override // defpackage.g1
    public final void E(d58 d58Var) {
        this.e = d58Var;
    }

    @Override // defpackage.g1
    public final void F(lv3 lv3Var) {
        this.d = new rbc(this.g, lv3Var, (dqc) this.b);
    }

    @Override // defpackage.g1
    public final void G() {
        ((dqc) this.b).f(new ex3(this, 2), true);
    }

    @Override // defpackage.g1
    public final synchronized void i() {
        rbc rbcVar = this.d;
        rbcVar.getClass();
        rbcVar.o();
        super.i();
    }

    @Override // defpackage.bf5
    public final void k() {
        this.d.getClass();
        dqc dqcVar = (dqc) this.b;
        rbc rbcVar = this.d;
        Objects.requireNonNull(rbcVar);
        dqcVar.f(new ex3(rbcVar, 1), true);
    }

    @Override // defpackage.bf5
    public final void m(ff5 ff5Var) {
        ((dqc) this.b).f(new no1(5, this, ff5Var), true);
    }

    @Override // defpackage.g1
    public final int s() {
        int size;
        rbc rbcVar = this.d;
        rbcVar.getClass();
        synchronized (rbcVar) {
            size = ((ArrayDeque) rbcVar.f).size();
        }
        return size;
    }

    @Override // defpackage.g1
    public final void z(final int i, final long j) {
        final n95 n95Var = this.f;
        n95Var.getClass();
        this.e.getClass();
        ((dqc) this.b).f(new cqc() { // from class: a1c
            @Override // defpackage.cqc
            public final void run() {
                b1c b1cVar = this.a;
                int i2 = i;
                n95 n95Var2 = n95Var;
                long j2 = j;
                b bVar = n95Var2.a;
                ff5 ff5Var = new ff5(i2, -1, bVar.w, bVar.x);
                rbc rbcVar = b1cVar.d;
                rbcVar.getClass();
                rbcVar.D(ff5Var, j2);
                LinkedHashMap linkedHashMap = mq3.a;
                synchronized (mq3.class) {
                }
            }
        }, true);
    }

    @Override // defpackage.g1
    public final void B() {
    }
}
