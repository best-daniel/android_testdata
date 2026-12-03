package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class be1 {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    public final void a() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((be1) it.next()).a();
        }
    }

    public final void b() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((be1) it.next()).b();
        }
    }

    public final void c(String str) {
        str.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((be1) it.next()).c(str);
        }
    }

    public final void d(String str) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((be1) it.next()).d(str);
        }
    }

    public final void e(String str) {
        str.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((be1) it.next()).e(str);
        }
    }

    public final void f() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((be1) it.next()).f();
        }
    }
}
