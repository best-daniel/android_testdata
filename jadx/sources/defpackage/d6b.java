package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d6b implements bzc {
    public static volatile d6b c;
    public static final ReentrantLock d = new ReentrantLock();
    public final fv4 a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();

    public d6b(b6b b6bVar) {
        this.a = b6bVar;
        if (b6bVar != null) {
            b6bVar.d(new o26(this, 22));
        }
    }

    @Override // defpackage.bzc
    public final void a(nd3 nd3Var) {
        synchronized (d) {
            try {
                if (this.a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = this.b.iterator();
                it.getClass();
                while (it.hasNext()) {
                    c6b c6bVar = (c6b) it.next();
                    if (c6bVar.c == nd3Var) {
                        arrayList.add(c6bVar);
                    }
                }
                this.b.removeAll(arrayList);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    Activity activity = ((c6b) obj).a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((c6b) it2.next()).a.equals(activity)) {
                                }
                            }
                        }
                    }
                    fv4 fv4Var = this.a;
                    if (fv4Var != null) {
                        ((b6b) fv4Var).b(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bzc
    public final void b(Context context, Executor executor, nd3 nd3Var) {
        Object next;
        WindowManager.LayoutParams attributes;
        iBinder = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        bn4 bn4Var = bn4.a;
        if (activity == null) {
            nd3Var.accept(new x0d(bn4Var));
            return;
        }
        ReentrantLock reentrantLock = d;
        reentrantLock.lock();
        try {
            fv4 fv4Var = this.a;
            if (fv4Var == null) {
                nd3Var.accept(new x0d(bn4Var));
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.b;
            boolean z = false;
            if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    if (((c6b) it.next()).a.equals(activity)) {
                        z = true;
                        break;
                    }
                }
            }
            c6b c6bVar = new c6b(activity, executor, nd3Var);
            copyOnWriteArrayList.add(c6bVar);
            if (z) {
                Iterator it2 = copyOnWriteArrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!activity.equals(((c6b) next).a));
                c6b c6bVar2 = (c6b) next;
                x0d x0dVar = c6bVar2 != null ? c6bVar2.d : null;
                if (x0dVar != null) {
                    c6bVar.d = x0dVar;
                    c6bVar.b.execute(new dn7(23, c6bVar, x0dVar));
                }
            } else {
                b6b b6bVar = (b6b) fv4Var;
                Window window = activity.getWindow();
                if (window != null && (attributes = window.getAttributes()) != null) {
                    iBinder = attributes.token;
                }
                if (iBinder != null) {
                    b6bVar.c(iBinder, activity);
                } else {
                    activity.getWindow().getDecorView().addOnAttachStateChangeListener(new f85(b6bVar, activity));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
