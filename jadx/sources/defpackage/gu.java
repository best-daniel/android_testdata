package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gu implements ykb {
    public final xec a;
    public final y68 b;
    public mu c;
    public long d;
    public long e;
    public boolean f;

    public gu(xec xecVar, Object obj, mu muVar, long j, long j2, boolean z) {
        mu muVarB;
        this.a = xecVar;
        this.b = j.f(obj);
        if (muVar != null) {
            muVarB = zid.b(muVar);
        } else {
            muVarB = (mu) xecVar.a.invoke(obj);
            muVarB.d();
        }
        this.c = muVarB;
        this.d = j;
        this.e = j2;
        this.f = z;
    }

    public final Object c() {
        return this.a.b.invoke(this.c);
    }

    @Override // defpackage.ykb
    public final Object getValue() {
        return ((tbb) this.b).getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + ((tbb) this.b).getValue() + ", velocity=" + c() + ", isRunning=" + this.f + ", lastFrameTimeNanos=" + this.d + ", finishedTimeNanos=" + this.e + ')';
    }

    public /* synthetic */ gu(xec xecVar, Object obj, mu muVar, int i) {
        this(xecVar, obj, (i & 4) != 0 ? null : muVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
