package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import defpackage.brf;
import defpackage.cq0;
import defpackage.i7d;
import defpackage.jv9;
import defpackage.m8d;
import defpackage.ne;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasePendingResult<R extends jv9> {
    public static final ne j = new ne(12);
    public jv9 e;
    public Status f;
    public volatile boolean g;
    public boolean h;
    public final Object a = new Object();
    public final CountDownLatch b = new CountDownLatch(1);
    public final ArrayList c = new ArrayList();
    public final AtomicReference d = new AtomicReference();
    public boolean i = false;

    public BasePendingResult(i7d i7dVar) {
        new cq0(i7dVar != null ? i7dVar.a.g : Looper.getMainLooper(), 1);
        new WeakReference(i7dVar);
    }

    public final void a(m8d m8dVar) {
        synchronized (this.a) {
            try {
                if (d()) {
                    m8dVar.a(this.f);
                } else {
                    this.c.add(m8dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract jv9 b(Status status);

    public final void c(Status status) {
        synchronized (this.a) {
            try {
                if (!d()) {
                    e(b(status));
                    this.h = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        return this.b.getCount() == 0;
    }

    public final void e(jv9 jv9Var) {
        synchronized (this.a) {
            try {
                if (this.h) {
                    return;
                }
                d();
                brf.j("Results have already been set", !d());
                brf.j("Result has already been consumed", !this.g);
                this.e = jv9Var;
                this.f = jv9Var.getStatus();
                this.b.countDown();
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((m8d) arrayList.get(i)).a(this.f);
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
