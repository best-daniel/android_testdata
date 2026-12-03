package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hxb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public hxb(Handler handler) {
        this.a = handler;
    }

    public static gxb e() {
        gxb gxbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                gxbVar = arrayList.isEmpty() ? new gxb() : (gxb) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return gxbVar;
    }

    public final gxb a(int i) {
        gxb gxbVarE = e();
        gxbVarE.a = this.a.obtainMessage(i);
        return gxbVarE;
    }

    public final gxb b(int i, int i2, int i3) {
        gxb gxbVarE = e();
        gxbVarE.a = this.a.obtainMessage(i, i2, i3);
        return gxbVarE;
    }

    public final gxb c(int i, int i2, Object obj, int i3) {
        gxb gxbVarE = e();
        gxbVarE.a = this.a.obtainMessage(i, i2, i3, obj);
        return gxbVarE;
    }

    public final gxb d(int i, Object obj) {
        gxb gxbVarE = e();
        gxbVarE.a = this.a.obtainMessage(i, obj);
        return gxbVarE;
    }

    public final void f(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void g(int i) {
        crf.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void i(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
