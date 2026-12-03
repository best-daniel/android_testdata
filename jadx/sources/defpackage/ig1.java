package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ig1 {
    public final Executor a;
    public final dl5 b;
    public ScheduledFuture e;
    public i9 f;
    public ng1 g;
    public ss1 h;
    public lx0 i;
    public final Object c = new Object();
    public final Object d = new Object();
    public final hg1 j = new hg1(this, 0);
    public volatile List k = bn4.a;
    public final AtomicBoolean l = new AtomicBoolean(false);
    public final CopyOnWriteArrayList m = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList n = new CopyOnWriteArrayList();
    public final LinkedHashMap o = new LinkedHashMap();

    public ig1(Executor executor, dl5 dl5Var) {
        this.a = executor;
        this.b = dl5Var;
    }

    public final void a(String str) {
        ng1 ng1Var = this.g;
        if (ng1Var == null) {
            return;
        }
        try {
            ye1 ye1VarQ = ng1Var.b(str).q();
            ye1VarQ.getClass();
            e(ye1VarQ);
        } catch (IllegalArgumentException unused) {
            s9f.r("CameraPresencePrvdr", "CameraInternal not found for " + str + ". Cannot setup state observer.");
        }
    }

    public final void b(Set set, Set set2) {
        boolean zIsEmpty = set.isEmpty();
        CopyOnWriteArrayList<gg1> copyOnWriteArrayList = this.n;
        if (!zIsEmpty) {
            s9f.m("CameraPresencePrvdr", "Notifying " + set.size() + " cameras added.");
            for (gg1 gg1Var : copyOnWriteArrayList) {
                gg1Var.b.execute(new hh(2, gg1Var, set));
            }
        }
        if (set2.isEmpty()) {
            return;
        }
        s9f.m("CameraPresencePrvdr", "Notifying " + set2.size() + " cameras removed.");
        for (gg1 gg1Var2 : copyOnWriteArrayList) {
            gg1Var2.b.execute(new ql(12, gg1Var2, set2));
        }
    }

    public final void c(String str) {
        synchronized (this.c) {
            hh8 hh8Var = (hh8) this.o.remove(str);
            ng1 ng1Var = this.g;
            if (hh8Var != null && ng1Var != null) {
                try {
                    ((dl5) pn7.e()).execute(new ql(13, ng1Var.b(str), hh8Var));
                    s9f.g("CameraPresencePrvdr", "Removed state observer for: " + str);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
    }

    public final void d(int i, List list) {
        if (i > 0 && this.l.get()) {
            this.e = this.b.schedule(new fg1(this, list, i, 0), i == 3 ? 0L : 400L, TimeUnit.MILLISECONDS);
        } else if (i <= 0) {
            s9f.r("CameraPresencePrvdr", "Exhausted all retries for camera list refresh.");
        }
    }

    public final void e(ye1 ye1Var) {
        final String strG = ye1Var.g();
        strG.getClass();
        if (this.l.get()) {
            synchronized (this.c) {
                if (this.o.containsKey(strG)) {
                    return;
                }
                hh8 hh8Var = new hh8() { // from class: eg1
                    @Override // defpackage.hh8
                    public final void a(Object obj) {
                        uh0 uh0Var = (uh0) obj;
                        ig1 ig1Var = this.a;
                        if (!ig1Var.l.get()) {
                            s9f.g("CameraPresencePrvdr", "Ignore camera state change handling since already stop monitoring");
                            return;
                        }
                        if (uh0Var.b != null) {
                            StringBuilder sbR = hh3.r("Camera ", strG, " state changed to ");
                            sbR.append(ch0.z(uh0Var.a));
                            sbR.append(" with error: ");
                            vh0 vh0Var = uh0Var.b;
                            sbR.append(vh0Var != null ? Integer.valueOf(vh0Var.a) : null);
                            sbR.append(". Triggering refresh.");
                            s9f.r("CameraPresencePrvdr", sbR.toString());
                            ig1Var.a.execute(new dg1(ig1Var, 2));
                        }
                    }
                };
                ((dl5) pn7.e()).execute(new ql(14, ye1Var, hh8Var));
                this.o.put(strG, hh8Var);
                s9f.g("CameraPresencePrvdr", "Registered state observer for camera: ".concat(strG));
            }
        }
    }

    public final void f() {
        if (!this.l.getAndSet(false)) {
            s9f.g("CameraPresencePrvdr", "Shutdown called when not monitoring. Ignoring.");
            return;
        }
        s9f.m("CameraPresencePrvdr", "Shutting down CameraPresenceProvider monitoring.");
        synchronized (this.d) {
            try {
                ScheduledFuture scheduledFuture = this.e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        ss1 ss1Var = this.h;
        if (ss1Var != null) {
            ss1Var.q(this.j);
        }
        synchronized (this.c) {
            if (!this.o.isEmpty()) {
                Map mapP = jq7.p(this.o);
                this.o.clear();
                ng1 ng1Var = this.g;
                if (ng1Var != null) {
                    LinkedHashSet<af1> linkedHashSetC = ng1Var.c();
                    ArrayList arrayList = new ArrayList();
                    for (af1 af1Var : linkedHashSetC) {
                        ye1 ye1VarQ = af1Var != null ? af1Var.q() : null;
                        if (ye1VarQ != null) {
                            arrayList.add(ye1VarQ);
                        }
                    }
                    s9f.g("CameraPresencePrvdr", "Clearing all " + mapP.size() + " state observers.");
                    for (Map.Entry entry : mapP.entrySet()) {
                        ((dl5) pn7.e()).execute(new l1(5, arrayList, (hh8) entry.getValue(), (String) entry.getKey()));
                    }
                }
            }
        }
        this.i = null;
        this.m.clear();
        this.n.clear();
        this.k = bn4.a;
        this.f = null;
        this.g = null;
    }

    public final void g(lx0 lx0Var, i9 i9Var, ng1 ng1Var) {
        i9Var.getClass();
        ng1Var.getClass();
        int i = 1;
        if (this.l.compareAndSet(false, true)) {
            s9f.m("CameraPresencePrvdr", "Starting CameraPresenceProvider monitoring.");
            this.i = lx0Var;
            Set<String> setD = i9Var.d();
            ArrayList arrayList = new ArrayList(kv2.d(setD, 10));
            for (String str : setD) {
                str.getClass();
                arrayList.add(i1f.b(str, null, null));
            }
            this.k = arrayList;
            this.f = i9Var;
            this.g = ng1Var;
            this.h = (ss1) i9Var.g;
            this.a.execute(new dg1(this, i));
            ss1 ss1Var = this.h;
            if (ss1Var != null) {
                ss1Var.d(new eva(this.a), this.j);
            }
        }
    }
}
