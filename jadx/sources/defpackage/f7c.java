package defpackage;

import android.os.Handler;
import android.util.Log;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f7c {
    public final xh3 a;
    public final xh3 b;
    public final oh3 c;
    public final oh3 d;
    public final Executor e;
    public final oh3 f;
    public final xub g;
    public final xub h;

    public f7c(xh3 xh3Var, xh3 xh3Var2, Executor executor, oh3 oh3Var, Executor executor2, oh3 oh3Var2, Executor executor3, oh3 oh3Var3, ma5 ma5Var, wr9 wr9Var) {
        xh3Var.getClass();
        xh3Var2.getClass();
        this.a = xh3Var;
        this.b = xh3Var2;
        this.c = oh3Var;
        this.d = oh3Var2;
        this.e = executor3;
        this.f = oh3Var3;
        this.g = new xub(new t69(5, ma5Var));
        this.h = new xub(new eda(wr9Var, 24));
    }

    public final Handler a() {
        return (Handler) this.g.getValue();
    }

    public final Object b(long j, Function1 function1) {
        try {
            return xye.g(this.c, new mf0(this, function1, j, (jf3) null, 8));
        } catch (InterruptedException e) {
            Log.i("CXCP", "runBlockingCheckedOrNull cancelled by thread interruption", e);
            return null;
        }
    }
}
