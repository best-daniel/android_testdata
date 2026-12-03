package com.bumptech.glide.load.engine;

import defpackage.l7b;
import defpackage.m0f;
import defpackage.op4;
import defpackage.qp4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {
    public final /* synthetic */ int a;
    public final l7b b;
    public final /* synthetic */ qp4 c;

    public /* synthetic */ b(qp4 qp4Var, l7b l7bVar, int i) {
        this.a = i;
        this.c = qp4Var;
        this.b = l7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                l7b l7bVar = this.b;
                l7bVar.b.a();
                synchronized (l7bVar.c) {
                    synchronized (this.c) {
                        try {
                            if (this.c.a.a.contains(new op4(this.b, m0f.b))) {
                                qp4 qp4Var = this.c;
                                l7b l7bVar2 = this.b;
                                qp4Var.getClass();
                                try {
                                    l7bVar2.g(qp4Var.D1, 5);
                                } catch (Throwable th) {
                                    throw new CallbackException(th);
                                }
                            }
                            this.c.b();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return;
            default:
                l7b l7bVar3 = this.b;
                l7bVar3.b.a();
                synchronized (l7bVar3.c) {
                    synchronized (this.c) {
                        try {
                            if (this.c.a.a.contains(new op4(this.b, m0f.b))) {
                                this.c.F1.b();
                                qp4 qp4Var2 = this.c;
                                l7b l7bVar4 = this.b;
                                qp4Var2.getClass();
                                try {
                                    l7bVar4.i(qp4Var2.F1, qp4Var2.B1);
                                    this.c.g(this.b);
                                } catch (Throwable th3) {
                                    throw new CallbackException(th3);
                                }
                            }
                            this.c.b();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return;
        }
    }
}
