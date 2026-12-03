package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutInfo;
import defpackage.cw4;
import defpackage.nd3;
import defpackage.x0d;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class MulticastConsumer implements nd3 {
    public final Context a;
    public x0d c;
    public final ReentrantLock b = new ReentrantLock();
    public final LinkedHashSet d = new LinkedHashSet();

    public MulticastConsumer(Context context) {
        this.a = context;
    }

    public final void a(nd3 nd3Var) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            x0d x0dVar = this.c;
            if (x0dVar != null) {
                nd3Var.accept(x0dVar);
            }
            this.d.add(nd3Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.nd3
    public void accept(WindowLayoutInfo windowLayoutInfo) {
        windowLayoutInfo.getClass();
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            x0d x0dVarC = cw4.c(this.a, windowLayoutInfo);
            this.c = x0dVarC;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((nd3) it.next()).accept(x0dVarC);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
