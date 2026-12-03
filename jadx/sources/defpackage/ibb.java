package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ibb implements Set, cq6 {
    public final zbb a;
    public final /* synthetic */ int b;

    public ibb(zbb zbbVar, int i) {
        this.b = i;
        this.a = zbbVar;
    }

    private final boolean a(Collection collection) {
        hx8 hx8Var;
        int i;
        abb abbVarH;
        boolean zA;
        Set setA0 = jv2.A0(collection);
        zbb zbbVar = this.a;
        boolean z = false;
        do {
            synchronized (rmf.a) {
                ybb ybbVar = (ybb) hbb.f(zbbVar.a);
                hx8Var = ybbVar.c;
                i = ybbVar.d;
            }
            hx8Var.getClass();
            jx8 jx8VarB = hx8Var.b();
            Iterator it = zbbVar.b.iterator();
            while (((nlb) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((nlb) it).next();
                if (!setA0.contains(entry.getKey())) {
                    jx8VarB.remove(entry.getKey());
                    z = true;
                }
            }
            hx8 hx8VarB = jx8VarB.b();
            if (rg6.d(hx8VarB, hx8Var)) {
                break;
            }
            ybb ybbVar2 = zbbVar.a;
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = zbb.a((ybb) hbb.w(ybbVar2, zbbVar, abbVarH), i, hx8VarB);
            }
            hbb.l(abbVarH, zbbVar);
        } while (!zA);
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.b) {
            case 0:
                rmf.h();
                throw null;
            case 1:
                rmf.h();
                throw null;
            default:
                rmf.h();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.b) {
            case 0:
                rmf.h();
                throw null;
            case 1:
                rmf.h();
                throw null;
            default:
                rmf.h();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.b;
        zbb zbbVar = this.a;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof yp6) && !(obj instanceof aq6))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return rg6.d(zbbVar.get(entry.getKey()), entry.getValue());
            case 1:
                return zbbVar.containsKey(obj);
            default:
                return zbbVar.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        int i = this.b;
        zbb zbbVar = this.a;
        switch (i) {
            case 0:
                Collection collection2 = collection;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!contains((Map.Entry) it.next())) {
                            return false;
                        }
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        if (!zbbVar.containsKey(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if (!(collection4 instanceof Collection) || !collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (it3.hasNext()) {
                        if (!zbbVar.containsValue(it3.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i = this.b;
        zbb zbbVar = this.a;
        switch (i) {
            case 0:
                return new nlb(zbbVar, ((j66) zbbVar.b().c.entrySet()).iterator(), 0);
            case 1:
                return new nlb(zbbVar, ((j66) zbbVar.b().c.entrySet()).iterator(), 1);
            default:
                return new nlb(zbbVar, ((j66) zbbVar.b().c.entrySet()).iterator(), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v8 java.lang.Object, still in use, count: 2, list:
          (r3v8 java.lang.Object) from 0x002e: PHI (r3 I:??) = (r3v3 java.lang.Object), (r3v8 java.lang.Object) binds: [B:10:0x002d, B:30:0x002e] A[DONT_GENERATE, DONT_INLINE]
          (r3v8 java.lang.Object) from 0x0020: CHECK_CAST (java.util.Map$Entry) (r3v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = r5.b
            r1 = 0
            r2 = 1
            zbb r5 = r5.a
            switch(r0) {
                case 0: goto L43;
                case 1: goto L3b;
                default: goto L9;
            }
        L9:
            ibb r0 = r5.b
            java.util.Iterator r0 = r0.iterator()
        Lf:
            r3 = r0
            nlb r3 = (defpackage.nlb) r3
            boolean r3 = r3.hasNext()
            if (r3 == 0) goto L2d
            r3 = r0
            nlb r3 = (defpackage.nlb) r3
            java.lang.Object r3 = r3.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            boolean r4 = defpackage.rg6.d(r4, r6)
            if (r4 == 0) goto Lf
            goto L2e
        L2d:
            r3 = 0
        L2e:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 == 0) goto L3a
            java.lang.Object r6 = r3.getKey()
            r5.remove(r6)
            r1 = r2
        L3a:
            return r1
        L3b:
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L42
            r1 = r2
        L42:
            return r1
        L43:
            boolean r0 = r6 instanceof java.util.Map.Entry
            if (r0 == 0) goto L5c
            boolean r0 = r6 instanceof defpackage.yp6
            if (r0 == 0) goto L4f
            boolean r0 = r6 instanceof defpackage.aq6
            if (r0 == 0) goto L5c
        L4f:
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getKey()
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L5c
            r1 = r2
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibb.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        hx8 hx8Var;
        int i;
        abb abbVarH;
        boolean zA;
        boolean z = false;
        switch (this.b) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.a.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.a.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                }
            default:
                Set setA0 = jv2.A0(collection);
                zbb zbbVar = this.a;
                do {
                    synchronized (rmf.a) {
                        ybb ybbVar = (ybb) hbb.f(zbbVar.a);
                        hx8Var = ybbVar.c;
                        i = ybbVar.d;
                    }
                    hx8Var.getClass();
                    jx8 jx8VarB = hx8Var.b();
                    Iterator it3 = zbbVar.b.iterator();
                    while (((nlb) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((nlb) it3).next();
                        if (setA0.contains(entry.getValue())) {
                            jx8VarB.remove(entry.getKey());
                            z = true;
                        }
                    }
                    hx8 hx8VarB = jx8VarB.b();
                    if (!rg6.d(hx8VarB, hx8Var)) {
                        ybb ybbVar2 = zbbVar.a;
                        synchronized (hbb.c) {
                            abbVarH = hbb.h();
                            zA = zbb.a((ybb) hbb.w(ybbVar2, zbbVar, abbVarH), i, hx8VarB);
                        }
                        hbb.l(abbVarH, zbbVar);
                    }
                    return z;
                } while (!zA);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        hx8 hx8Var;
        int i;
        abb abbVarH;
        boolean zA;
        hx8 hx8Var2;
        int i2;
        abb abbVarH2;
        boolean zA2;
        boolean z = false;
        switch (this.b) {
            case 0:
                Collection<Map.Entry> collection2 = collection;
                int iD = kq7.d(kv2.d(collection2, 10));
                if (iD < 16) {
                    iD = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
                for (Map.Entry entry : collection2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                zbb zbbVar = this.a;
                do {
                    synchronized (rmf.a) {
                        ybb ybbVar = (ybb) hbb.f(zbbVar.a);
                        hx8Var = ybbVar.c;
                        i = ybbVar.d;
                    }
                    hx8Var.getClass();
                    jx8 jx8VarB = hx8Var.b();
                    Iterator it = zbbVar.b.iterator();
                    while (((nlb) it).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((nlb) it).next();
                        if (!linkedHashMap.containsKey(entry2.getKey()) || !rg6.d(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                            jx8VarB.remove(entry2.getKey());
                            z = true;
                        }
                    }
                    hx8 hx8VarB = jx8VarB.b();
                    if (!rg6.d(hx8VarB, hx8Var)) {
                        ybb ybbVar2 = zbbVar.a;
                        synchronized (hbb.c) {
                            abbVarH = hbb.h();
                            zA = zbb.a((ybb) hbb.w(ybbVar2, zbbVar, abbVarH), i, hx8VarB);
                        }
                        hbb.l(abbVarH, zbbVar);
                    }
                    return z;
                } while (!zA);
                return z;
            case 1:
                return a(collection);
            default:
                Set setA0 = jv2.A0(collection);
                zbb zbbVar2 = this.a;
                do {
                    synchronized (rmf.a) {
                        ybb ybbVar3 = (ybb) hbb.f(zbbVar2.a);
                        hx8Var2 = ybbVar3.c;
                        i2 = ybbVar3.d;
                    }
                    hx8Var2.getClass();
                    jx8 jx8VarB2 = hx8Var2.b();
                    Iterator it2 = zbbVar2.b.iterator();
                    while (((nlb) it2).hasNext()) {
                        Map.Entry entry3 = (Map.Entry) ((nlb) it2).next();
                        if (!setA0.contains(entry3.getValue())) {
                            jx8VarB2.remove(entry3.getKey());
                            z = true;
                        }
                    }
                    hx8 hx8VarB2 = jx8VarB2.b();
                    if (!rg6.d(hx8VarB2, hx8Var2)) {
                        ybb ybbVar4 = zbbVar2.a;
                        synchronized (hbb.c) {
                            abbVarH2 = hbb.h();
                            zA2 = zbb.a((ybb) hbb.w(ybbVar4, zbbVar2, abbVarH2), i2, hx8VarB2);
                        }
                        hbb.l(abbVarH2, zbbVar2);
                    }
                    return z;
                } while (!zA2);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return use.k(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return use.l(this, objArr);
    }
}
