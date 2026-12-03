package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cce implements o8e {
    public static final t5e E;
    public static final t5e F;
    public static final f7e G;
    public static final Random H;
    public static final boolean I;
    public final /* synthetic */ z71 A;
    public final /* synthetic */ u1e B;
    public final /* synthetic */ p2e C;
    public final /* synthetic */ dp4 D;
    public final z71 a;
    public final Executor b;
    public final n7e c;
    public final ScheduledExecutorService d;
    public final y5e e;
    public final mfe f;
    public final bbe g;
    public final boolean h;
    public final Object i;
    public final bfe j;
    public final long k;
    public final long l;
    public final lfe m;
    public final ebe n;
    public volatile efe o;
    public final AtomicBoolean p;
    public final AtomicInteger q;
    public final AtomicInteger r;
    public s4e s;
    public long t;
    public q8e u;
    public s7b v;
    public s7b w;
    public long x;
    public f7e y;
    public boolean z;

    static {
        s5e s5eVar = y5e.d;
        BitSet bitSet = v5e.c;
        E = new t5e("grpc-previous-rpc-attempts", s5eVar);
        F = new t5e("grpc-retry-pushback-ms", s5eVar);
        G = f7e.f.e("Stream thrown away because RetriableStream committed");
        H = new Random();
        Logger logger = abe.a;
        I = b3e.a("GRPC_EXPERIMENTAL_XDS_RLS_LB", true);
    }

    public cce(dp4 dp4Var, z71 z71Var, y5e y5eVar, u1e u1eVar, mfe mfeVar, bbe bbeVar, p2e p2eVar) {
        this.A = z71Var;
        this.B = u1eVar;
        this.C = p2eVar;
        Objects.requireNonNull(dp4Var);
        this.D = dp4Var;
        sce sceVar = (sce) dp4Var.b;
        bfe bfeVar = sceVar.S;
        long j = sceVar.T;
        long j2 = sceVar.U;
        Executor executor = u1eVar.b;
        executor = executor == null ? sceVar.j : executor;
        ScheduledExecutorService scheduledExecutorService = sceVar.h.a.a.d;
        lfe lfeVar = (lfe) dp4Var.a;
        this.c = new n7e(new nee());
        this.i = new Object();
        this.n = new ebe();
        this.o = new efe(new ArrayList(8), Collections.EMPTY_LIST, null, null, false, false, false, 0);
        this.p = new AtomicBoolean();
        this.q = new AtomicInteger();
        this.r = new AtomicInteger();
        this.a = z71Var;
        this.j = bfeVar;
        this.k = j;
        this.l = j2;
        this.b = executor;
        this.d = scheduledExecutorService;
        this.e = y5eVar;
        this.f = mfeVar;
        if (mfeVar != null) {
            this.x = mfeVar.b;
        }
        this.g = bbeVar;
        crf.c("Should not provide both retryPolicy and hedgingPolicy", mfeVar == null || bbeVar == null);
        this.h = bbeVar != null;
        this.m = lfeVar;
    }

    @Override // defpackage.o8e
    public final void a(int i) {
        o(new wee(this, i, 1));
    }

    @Override // defpackage.jge
    public final void b(int i) {
        efe efeVar = this.o;
        if (efeVar.a) {
            efeVar.f.a.b(i);
        } else {
            o(new wee(this, i, 2));
        }
    }

    @Override // defpackage.o8e
    public final void c(int i) {
        o(new wee(this, i, 0));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0068 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:27:0x0047, B:29:0x0057, B:31:0x005b, B:35:0x0068, B:38:0x0072), top: B:50:0x0047 }] */
    @Override // defpackage.o8e
    public final void d(q8e q8eVar) {
        f7e f7eVar;
        s7b s7bVar;
        this.u = q8eVar;
        pvc pvcVar = ((sce) this.D.b).E;
        synchronized (pvcVar.d) {
            try {
                f7eVar = (f7e) pvcVar.b;
                s7bVar = null;
                if (f7eVar == null) {
                    ((HashSet) pvcVar.e).add(this);
                    f7eVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (f7eVar != null) {
            e(f7eVar);
            return;
        }
        synchronized (this.i) {
            this.o.b.add(new dfe(this));
        }
        kfe kfeVarM = m(0, false, false);
        if (kfeVarM == null) {
            return;
        }
        if (this.h) {
            Object obj = this.i;
            synchronized (obj) {
                try {
                    this.o = this.o.b(kfeVarM);
                    if (p(this.o)) {
                        lfe lfeVar = this.m;
                        if (lfeVar == null) {
                            s7bVar = new s7b(obj);
                            this.w = s7bVar;
                        } else {
                            if (lfeVar.d.get() > lfeVar.b) {
                                s7bVar = new s7b(obj);
                                this.w = s7bVar;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (s7bVar != null) {
                s7bVar.K(this.d.schedule(new w9e(6, this, s7bVar), this.g.b, TimeUnit.NANOSECONDS));
            }
        }
        n(kfeVarM);
    }

    @Override // defpackage.o8e
    public final void e(f7e f7eVar) {
        kfe kfeVar;
        kfe kfeVar2 = new kfe(0);
        kfeVar2.a = new kde();
        oee oeeVarL = l(kfeVar2);
        Object obj = this.i;
        if (oeeVarL != null) {
            synchronized (obj) {
                this.o = this.o.a(kfeVar2);
            }
            oeeVarL.run();
            r(f7eVar, p8e.a, new y5e());
            return;
        }
        synchronized (obj) {
            try {
                if (this.o.c.contains(this.o.f)) {
                    kfeVar = this.o.f;
                } else {
                    this.y = f7eVar;
                    kfeVar = null;
                }
                efe efeVar = this.o;
                this.o = new efe(efeVar.b, efeVar.c, efeVar.d, efeVar.f, true, efeVar.a, efeVar.h, efeVar.e);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (kfeVar != null) {
            kfeVar.a.e(f7eVar);
        }
    }

    @Override // defpackage.jge
    public final void f(hje hjeVar) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // defpackage.jge
    public final void g() {
        efe efeVar = this.o;
        if (efeVar.a) {
            efeVar.f.a.g();
        } else {
            o(new vee(0));
        }
    }

    @Override // defpackage.o8e
    public final void h(s2e s2eVar) {
        o(new uee(this, s2eVar, 1));
    }

    @Override // defpackage.jge
    public final void i(i2e i2eVar) {
        o(new uee(this, i2eVar, 0));
    }

    @Override // defpackage.o8e
    public final void j(ebe ebeVar) {
        efe efeVar;
        synchronized (this.i) {
            ebeVar.a(this.n, "closed");
            efeVar = this.o;
        }
        kfe kfeVar = efeVar.f;
        if (kfeVar != null) {
            ebe ebeVar2 = new ebe();
            kfeVar.a.j(ebeVar2);
            ebeVar.a(ebeVar2, "committed");
            return;
        }
        ebe ebeVar3 = new ebe();
        for (kfe kfeVar2 : efeVar.c) {
            ebe ebeVar4 = new ebe();
            kfeVar2.a.j(ebeVar4);
            ebeVar3.a.add(String.valueOf(ebeVar4));
        }
        ebeVar.a(ebeVar3, "open");
    }

    @Override // defpackage.o8e
    public final void k(u2e u2eVar) {
        o(new uee(this, u2eVar, 2));
    }

    public final oee l(kfe kfeVar) {
        List list;
        boolean z;
        Collection collectionSingleton;
        Future future;
        Future future2;
        synchronized (this.i) {
            try {
                if (this.o.f != null) {
                    return null;
                }
                Collection collection = this.o.c;
                efe efeVar = this.o;
                crf.o("Already committed", efeVar.f == null);
                List list2 = efeVar.b;
                if (efeVar.c.contains(kfeVar)) {
                    list = null;
                    collectionSingleton = Collections.singleton(kfeVar);
                    z = true;
                } else {
                    list = list2;
                    z = false;
                    collectionSingleton = Collections.EMPTY_LIST;
                }
                this.o = new efe(list, collectionSingleton, efeVar.d, kfeVar, efeVar.g, z, efeVar.h, efeVar.e);
                this.j.a.addAndGet(-this.t);
                s7b s7bVar = this.v;
                boolean z2 = s7bVar == null;
                boolean z3 = s7bVar != null ? s7bVar.b : false;
                boolean z4 = z2;
                boolean z5 = !z4;
                if (z4) {
                    future = null;
                } else {
                    s7bVar.b = true;
                    future = (Future) s7bVar.d;
                    this.v = null;
                }
                s7b s7bVar2 = this.w;
                if (s7bVar2 != null) {
                    s7bVar2.b = true;
                    Future future3 = (Future) s7bVar2.d;
                    this.w = null;
                    future2 = future3;
                } else {
                    future2 = null;
                }
                return new oee(this, collection, kfeVar, z5, future, z3, future2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final kfe m(int i, boolean z, boolean z2) {
        AtomicInteger atomicInteger;
        int i2;
        do {
            atomicInteger = this.r;
            i2 = atomicInteger.get();
            if (i2 < 0) {
                return null;
            }
        } while (!atomicInteger.compareAndSet(i2, i2 + 1));
        kfe kfeVar = new kfe(i);
        yee yeeVar = new yee(this, new afe(this, kfeVar));
        y5e y5eVar = new y5e();
        y5eVar.d(this.e);
        if (i > 0) {
            y5eVar.b(E, String.valueOf(i));
        }
        u1e u1eVar = this.B;
        u1eVar.getClass();
        List list = u1eVar.d;
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(yeeVar);
        s1e s1eVarD = u1e.d(u1eVar);
        s1eVarD.d = Collections.unmodifiableList(arrayList);
        u1e u1eVar2 = new u1e(s1eVarD);
        e2e[] e2eVarArrE = abe.e(u1eVar2, y5eVar, i, z, z2);
        p2e p2eVar = this.C;
        p2e p2eVarA = p2eVar.a();
        try {
            o8e o8eVarA = ((sce) this.D.b).D.a(this.A, y5eVar, u1eVar2, e2eVarArrE);
            p2eVar.b(p2eVarA);
            kfeVar.a = o8eVarA;
            return kfeVar;
        } catch (Throwable th) {
            p2eVar.b(p2eVarA);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
    
        r2 = r3.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008e, code lost:
    
        if (r5 >= r2) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
    
        r7 = (defpackage.zee) r3.get(r5);
        r7.a(r10);
        r4 = r4 | (r7 instanceof defpackage.dfe);
        r7 = r9.o;
        r8 = r7.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a0, code lost:
    
        if (r8 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a2, code lost:
    
        if (r8 != r10) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a4, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a8, code lost:
    
        if (r7.g == false) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(defpackage.kfe r10) {
        /*
            r9 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r4 = r2
            r3 = r1
        L5:
            java.lang.Object r5 = r9.i
            monitor-enter(r5)
            efe r6 = r9.o     // Catch: java.lang.Throwable -> L12
            kfe r7 = r6.f     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L15
            if (r7 == r10) goto L15
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            goto L39
        L12:
            r9 = move-exception
            goto Lad
        L15:
            boolean r7 = r6.g     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L1b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            goto L39
        L1b:
            java.util.List r7 = r6.b     // Catch: java.lang.Throwable -> L12
            int r8 = r7.size()     // Catch: java.lang.Throwable -> L12
            if (r2 != r8) goto L62
            efe r1 = r6.a(r10)     // Catch: java.lang.Throwable -> L12
            r9.o = r1     // Catch: java.lang.Throwable -> L12
            boolean r1 = r9.zzm()     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L31
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L31:
            o9d r1 = new o9d     // Catch: java.lang.Throwable -> L12
            r2 = 17
            r1.<init>(r9, r2)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
        L39:
            if (r1 == 0) goto L44
            n7e r9 = r9.c
            r9.b(r1)
            r9.a()
            return
        L44:
            if (r4 != 0) goto L51
            o8e r1 = r10.a
            m7e r2 = new m7e
            r3 = 4
            r2.<init>(r9, r10, r0, r3)
            r1.d(r2)
        L51:
            o8e r0 = r10.a
            efe r1 = r9.o
            kfe r1 = r1.f
            if (r1 != r10) goto L5c
            f7e r9 = r9.y
            goto L5e
        L5c:
            f7e r9 = defpackage.cce.G
        L5e:
            r0.e(r9)
            return
        L62:
            boolean r6 = r10.b     // Catch: java.lang.Throwable -> L12
            if (r6 == 0) goto L68
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L68:
            int r6 = r2 + 128
            int r8 = r7.size()     // Catch: java.lang.Throwable -> L12
            int r6 = java.lang.Math.min(r6, r8)     // Catch: java.lang.Throwable -> L12
            if (r3 != 0) goto L7e
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L12
            java.util.List r2 = r7.subList(r2, r6)     // Catch: java.lang.Throwable -> L12
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L12
            goto L88
        L7e:
            r3.clear()     // Catch: java.lang.Throwable -> L12
            java.util.List r2 = r7.subList(r2, r6)     // Catch: java.lang.Throwable -> L12
            r3.addAll(r2)     // Catch: java.lang.Throwable -> L12
        L88:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            int r2 = r3.size()
            r5 = r0
        L8e:
            if (r5 >= r2) goto Laa
            java.lang.Object r7 = r3.get(r5)
            zee r7 = (defpackage.zee) r7
            r7.a(r10)
            boolean r7 = r7 instanceof defpackage.dfe
            r4 = r4 | r7
            efe r7 = r9.o
            kfe r8 = r7.f
            if (r8 == 0) goto La4
            if (r8 != r10) goto Laa
        La4:
            boolean r7 = r7.g
            int r5 = r5 + 1
            if (r7 == 0) goto L8e
        Laa:
            r2 = r6
            goto L5
        Lad:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cce.n(kfe):void");
    }

    public final void o(zee zeeVar) {
        Collection collection;
        synchronized (this.i) {
            try {
                if (!this.o.a) {
                    this.o.b.add(zeeVar);
                }
                collection = this.o.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zeeVar.a((kfe) it.next());
        }
    }

    public final boolean p(efe efeVar) {
        return efeVar.f == null && efeVar.e < this.g.a && !efeVar.h;
    }

    public final void q() {
        Future future;
        synchronized (this.i) {
            try {
                s7b s7bVar = this.w;
                future = null;
                if (s7bVar != null) {
                    s7bVar.b = true;
                    Future future2 = (Future) s7bVar.d;
                    this.w = null;
                    future = future2;
                }
                efe efeVar = this.o;
                if (!efeVar.h) {
                    efeVar = new efe(efeVar.b, efeVar.c, efeVar.d, efeVar.f, efeVar.g, efeVar.a, true, efeVar.e);
                }
                this.o = efeVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    public final void r(f7e f7eVar, p8e p8eVar, y5e y5eVar) {
        this.s = new s4e(2, f7eVar, p8eVar, y5eVar);
        if (this.r.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            cn1 cn1Var = new cn1(this, f7eVar, p8eVar, y5eVar, 5);
            n7e n7eVar = this.c;
            n7eVar.b(cn1Var);
            n7eVar.a();
        }
    }

    public final void s(Object obj) {
        efe efeVar = this.o;
        if (efeVar.a) {
            efeVar.f.a.f(this.a.h(obj));
        } else {
            o(new xee(this, obj));
        }
    }

    public final void t(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            q();
            return;
        }
        Object obj = this.i;
        synchronized (obj) {
            try {
                s7b s7bVar = this.w;
                if (s7bVar == null) {
                    return;
                }
                s7bVar.b = true;
                Future future = (Future) s7bVar.d;
                s7b s7bVar2 = new s7b(obj);
                this.w = s7bVar2;
                if (future != null) {
                    future.cancel(false);
                }
                s7bVar2.K(this.d.schedule(new w9e(6, this, s7bVar2), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.o8e
    public final void zzk() {
        o(new vee(1));
    }

    @Override // defpackage.jge
    public final boolean zzm() {
        Iterator it = this.o.c.iterator();
        while (it.hasNext()) {
            if (((kfe) it.next()).a.zzm()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.jge
    public final void zzr() {
        o(new vee(2));
    }
}
