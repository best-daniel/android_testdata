package defpackage;

import android.util.Log;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bi5 implements Closeable {
    public Map A1;
    public final List B1;
    public final c90 C1;
    public us9 D1;
    public Map E1;
    public Map F1;
    public Map G1;
    public final List H1;
    public rbc I1;
    public final Object X;
    public volatile boolean Y;
    public rbc Z;
    public final me1 a;
    public final Map b;
    public final Map c;
    public final List d;
    public final xh3 e;
    public final cf3 f;
    public final v7 g;
    public us9 y1;
    public final Map z1;

    public bi5(me1 me1Var, Map map, Map map2, ArrayList arrayList, List list, xh3 xh3Var, oh3 oh3Var) {
        xh3Var.getClass();
        this.a = me1Var;
        this.b = map;
        this.c = map2;
        this.d = list;
        this.e = xh3Var;
        cf3 cf3VarA = qkf.a(jkf.u(oh3Var, new th3("CXCP-GraphLoop")));
        this.f = cf3VarA;
        int i = 0;
        Class<bi5> cls = bi5.class;
        v7 v7Var = new v7(new q1(1, this, cls, "finalizeUnprocessedCommands", "finalizeUnprocessedCommands(Ljava/util/List;)V", i, 17), new v22(2, this, cls, "process", "process(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, 7));
        jf3 jf3Var = null;
        if (!((c90) v7Var.d).a()) {
            oq3.j("ProcessingQueue cannot be re-started!");
            throw null;
        }
        if (wye.e(cf3VarA, null, null, new m64(v7Var, jf3Var, 27), 3).isCancelled()) {
            v7Var.O(null);
        }
        this.g = v7Var;
        this.X = new Object();
        cn4 cn4Var = cn4.a;
        this.z1 = cn4Var;
        this.C1 = xud.b(true);
        this.E1 = cn4Var;
        this.F1 = cn4Var;
        this.G1 = map2;
        this.H1 = arrayList;
    }

    public final void a(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            us9 us9Var = (us9) arrayList.get(i);
            List list = this.H1;
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((ss9) list.get(i2)).D(us9Var);
            }
        }
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            us9 us9Var2 = (us9) arrayList.get(i3);
            int size4 = us9Var2.d.size();
            for (int i4 = 0; i4 < size4; i4++) {
                ((ss9) us9Var2.d.get(i4)).D(us9Var2);
            }
        }
    }

    public final boolean c(boolean z, List list, Map map) throws Throwable {
        Map mapB;
        rbc rbcVar = this.I1;
        if (rbcVar == null) {
            return false;
        }
        Map map2 = this.E1;
        if (map.isEmpty()) {
            mapB = this.G1;
        } else {
            go7 go7Var = new go7();
            Map map3 = this.F1;
            map3.getClass();
            go7Var.putAll(map3);
            go7Var.putAll(map);
            go7Var.putAll(this.c);
            mapB = go7Var.b();
        }
        boolean zX = rbcVar.X(z, list, this.b, map2, mapB, this.H1);
        if (!zX) {
            if (z) {
                Log.w("CXCP", "Failed to repeat with " + jv2.j0(list));
                return zX;
            }
            if (map.isEmpty()) {
                Log.w("CXCP", "Failed to submit capture with " + list);
                return zX;
            }
            Log.w("CXCP", "Failed to trigger with " + jv2.j0(list) + " and " + map);
        }
        return zX;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.X) {
            try {
                if (this.Y) {
                    return;
                }
                this.Y = true;
                rbc rbcVar = this.Z;
                int i = 0;
                jf3 jf3Var = null;
                if (rbcVar != null) {
                    wye.e(this.e, null, null, new yh5(rbcVar, jf3Var, i), 3);
                }
                this.Z = null;
                this.g.U(oh5.c);
                int size = this.d.size();
                while (i < size) {
                    ((xh5) this.d.get(i)).b();
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final us9 f() {
        us9 us9Var;
        synchronized (this.X) {
            us9Var = this.y1;
        }
        return us9Var;
    }

    public final void h(List list, int i, ph5 ph5Var, boolean z) {
        if (this.C1.b() && c(false, ph5Var.a, cn4.a)) {
            list.remove(i);
            return;
        }
        if (!z || i <= 0) {
            return;
        }
        int i2 = i - 1;
        if (((vh5) list.get(i2)) instanceof sh5) {
            i(i2, list, false);
        } else {
            oq3.j("Check failed.");
        }
    }

    public final void i(int i, List list, boolean z) {
        int i2;
        int i3 = i;
        while (true) {
            int i4 = 0;
            if (-1 >= i3) {
                if (!z || (i2 = i + 1) >= list.size()) {
                    return;
                }
                vh5 vh5Var = (vh5) list.get(i2);
                if (vh5Var instanceof ph5) {
                    h(list, i2, (ph5) vh5Var, false);
                    return;
                } else {
                    if (vh5Var instanceof uh5) {
                        s(list, i2, (uh5) vh5Var);
                        return;
                    }
                    return;
                }
            }
            vh5 vh5Var2 = (vh5) list.get(i3);
            if (vh5Var2 instanceof sh5) {
                us9 us9Var = ((sh5) vh5Var2).a;
                if (c(true, kv2.m(us9Var), cn4.a)) {
                    this.D1 = us9Var;
                    list.remove(i3);
                    while (i4 < i3) {
                        if (((vh5) list.get(i4)) instanceof sh5) {
                            list.remove(i4);
                            i3--;
                        } else {
                            i4++;
                        }
                    }
                    return;
                }
            }
            i3--;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00be -> B:37:0x00da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d6 -> B:36:0x00d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00e7 -> B:39:0x00e8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object l(java.util.List r18, int r19, defpackage.th5 r20, defpackage.jf3 r21) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi5.l(java.util.List, int, th5, jf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf A[PHI: r3 r9 r12
      0x00cf: PHI (r3v5 int) = (r3v3 int), (r3v8 int) binds: [B:32:0x0097, B:47:0x00cd] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r9v8 java.util.List) = (r9v7 java.util.List), (r9v9 java.util.List) binds: [B:32:0x0097, B:47:0x00cd] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r12v6 int) = (r12v5 int), (r12v7 int) binds: [B:32:0x0097, B:47:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0097 -> B:48:0x00cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00bb -> B:47:0x00cd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ca -> B:47:0x00cd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object p(java.util.List r12, defpackage.jf3 r13) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi5.p(java.util.List, jf3):java.lang.Object");
    }

    public final void s(List list, int i, uh5 uh5Var) {
        us9 us9Var = this.D1;
        if (us9Var == null && i == 0) {
            list.remove(i);
            return;
        }
        if (this.C1.b() && us9Var != null && c(false, kv2.m(us9Var), uh5Var.a)) {
            list.remove(i);
            return;
        }
        if (i > 0) {
            int i2 = i - 1;
            if (((vh5) list.get(i2)) instanceof sh5) {
                i(i2, list, false);
            } else {
                oq3.j("Check failed.");
            }
        }
    }

    public final boolean t() {
        Boolean boolValueOf;
        rbc rbcVar = this.I1;
        if (rbcVar == null) {
            return false;
        }
        us9 us9Var = this.D1;
        if (us9Var != null) {
            boolValueOf = Boolean.valueOf(rbcVar.X(true, kv2.m(us9Var), this.b, this.E1, this.G1, this.H1));
        } else {
            boolValueOf = null;
        }
        return rg6.d(boolValueOf, Boolean.TRUE);
    }

    public final String toString() {
        return "GraphLoop(" + this.a + ')';
    }

    public final void u(boolean z) {
        this.C1.a = z ? 1 : 0;
        if (z) {
            this.g.U(oh5.b);
        }
    }

    public final void z(rbc rbcVar) {
        synchronized (this.X) {
            rbc rbcVar2 = this.Z;
            this.Z = rbcVar;
            if (this.Y) {
                jf3 jf3Var = null;
                this.Z = null;
                if (rbcVar != null) {
                    wye.e(this.e, null, null, new yh5(rbcVar, jf3Var, 1), 3);
                }
                return;
            }
            if (rbcVar2 != rbcVar) {
                this.g.U(new th5(rbcVar2, rbcVar));
            }
            if (rbcVar == null) {
                int size = this.d.size();
                for (int i = 0; i < size; i++) {
                    ((xh5) this.d.get(i)).a();
                }
            }
        }
    }
}
