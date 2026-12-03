package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.navigation.NavBackStackEntryState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ha8 {
    public int A;
    public final ArrayList B;
    public final c4b C;
    public final Context a;
    public final Activity b;
    public ea8 c;
    public Bundle d;
    public Parcelable[] e;
    public boolean f;
    public final f40 g;
    public final clb h;
    public final clb i;
    public final am9 j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public final LinkedHashMap m;
    public final LinkedHashMap n;
    public a37 o;
    public u98 p;
    public final CopyOnWriteArrayList q;
    public h27 r;
    public final p98 s;
    public final eo0 t;
    public final boolean u;
    public final vb8 v;
    public final LinkedHashMap w;
    public Function1 x;
    public r98 y;
    public final LinkedHashMap z;

    public ha8(Context context) {
        context.getClass();
        this.a = context;
        for (Object obj : zua.e(e43.G1, context)) {
            if (((Context) obj) instanceof Activity) {
                this.b = (Activity) obj;
                this.g = new f40();
                bn4 bn4Var = bn4.a;
                this.h = anf.a(bn4Var);
                clb clbVarA = anf.a(bn4Var);
                this.i = clbVarA;
                this.j = qj1.c(clbVarA);
                this.k = new LinkedHashMap();
                this.l = new LinkedHashMap();
                this.m = new LinkedHashMap();
                this.n = new LinkedHashMap();
                this.q = new CopyOnWriteArrayList();
                this.r = h27.b;
                this.s = new p98(this, 0);
                this.t = new eo0(this, 2);
                this.u = true;
                vb8 vb8Var = new vb8();
                this.v = vb8Var;
                this.w = new LinkedHashMap();
                this.z = new LinkedHashMap();
                vb8Var.a(new ga8(vb8Var));
                vb8Var.a(new kb(this.a));
                this.B = new ArrayList();
                new xub(new qo(this, 21));
                this.C = hmf.b(1, 0, d21.b, 2);
            }
        }
        obj = null;
        this.b = (Activity) obj;
        this.g = new f40();
        bn4 bn4Var2 = bn4.a;
        this.h = anf.a(bn4Var2);
        clb clbVarA2 = anf.a(bn4Var2);
        this.i = clbVarA2;
        this.j = qj1.c(clbVarA2);
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.q = new CopyOnWriteArrayList();
        this.r = h27.b;
        this.s = new p98(this, 0);
        this.t = new eo0(this, 2);
        this.u = true;
        vb8 vb8Var2 = new vb8();
        this.v = vb8Var2;
        this.w = new LinkedHashMap();
        this.z = new LinkedHashMap();
        vb8Var2.a(new ga8(vb8Var2));
        vb8Var2.a(new kb(this.a));
        this.B = new ArrayList();
        new xub(new qo(this, 21));
        this.C = hmf.b(1, 0, d21.b, 2);
    }

    public static ba8 d(ba8 ba8Var, int i, boolean z, ba8 ba8Var2) {
        ea8 ea8Var;
        if (ba8Var.f == i && (ba8Var2 == null || (ba8Var.equals(ba8Var2) && rg6.d(ba8Var.b, ba8Var2.b)))) {
            return ba8Var;
        }
        if (ba8Var instanceof ea8) {
            ea8Var = (ea8) ba8Var;
        } else {
            ea8Var = ba8Var.b;
            ea8Var.getClass();
        }
        return ea8Var.i(i, ea8Var, z, ba8Var2);
    }

    public static /* synthetic */ void m(ha8 ha8Var, n98 n98Var) {
        ha8Var.l(n98Var, false, new f40());
    }

    public final void a(ba8 ba8Var, Bundle bundle, n98 n98Var, List list) {
        Object objPrevious;
        Object objPrevious2;
        ba8 ba8Var2 = n98Var.b;
        boolean z = ba8Var2 instanceof k44;
        f40 f40Var = this.g;
        if (!z) {
            while (!f40Var.isEmpty() && (((n98) f40Var.last()).b instanceof k44) && k(((n98) f40Var.last()).b.f, true, false)) {
            }
        }
        f40<n98> f40Var2 = new f40();
        boolean z2 = ba8Var instanceof ea8;
        Context context = this.a;
        Object obj = null;
        if (z2) {
            ba8 ba8Var3 = ba8Var2;
            do {
                ba8Var3.getClass();
                ba8Var3 = ba8Var3.b;
                if (ba8Var3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!rg6.d(((n98) objPrevious2).b, ba8Var3));
                    n98 n98VarB = (n98) objPrevious2;
                    if (n98VarB == null) {
                        n98VarB = dy6.b(context, ba8Var3, bundle, g(), this.p);
                    }
                    f40Var2.addFirst(n98VarB);
                    if (!f40Var.isEmpty() && ((n98) f40Var.last()).b == ba8Var3) {
                        m(this, (n98) f40Var.last());
                    }
                }
                if (ba8Var3 == null) {
                    break;
                }
            } while (ba8Var3 != ba8Var);
        }
        ba8 ba8Var4 = f40Var2.isEmpty() ? ba8Var2 : ((n98) f40Var2.first()).b;
        while (ba8Var4 != null && c(ba8Var4.f, ba8Var4) != ba8Var4) {
            ba8Var4 = ba8Var4.b;
            if (ba8Var4 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!rg6.d(((n98) objPrevious).b, ba8Var4));
                n98 n98VarB2 = (n98) objPrevious;
                if (n98VarB2 == null) {
                    n98VarB2 = dy6.b(context, ba8Var4, ba8Var4.a(bundle2), g(), this.p);
                }
                f40Var2.addFirst(n98VarB2);
            }
        }
        if (!f40Var2.isEmpty()) {
            ba8Var2 = ((n98) f40Var2.first()).b;
        }
        while (!f40Var.isEmpty() && (((n98) f40Var.last()).b instanceof ea8)) {
            ba8 ba8Var5 = ((n98) f40Var.last()).b;
            ba8Var5.getClass();
            if (ymf.e(((ea8) ba8Var5).Z, ba8Var2.f) != null) {
                break;
            } else {
                m(this, (n98) f40Var.last());
            }
        }
        n98 n98Var2 = (n98) f40Var.i();
        if (n98Var2 == null) {
            n98Var2 = (n98) f40Var2.i();
        }
        if (!rg6.d(n98Var2 != null ? n98Var2.b : null, this.c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                ba8 ba8Var6 = ((n98) objPrevious3).b;
                ea8 ea8Var = this.c;
                ea8Var.getClass();
                if (rg6.d(ba8Var6, ea8Var)) {
                    obj = objPrevious3;
                    break;
                }
            }
            n98 n98VarB3 = (n98) obj;
            if (n98VarB3 == null) {
                ea8 ea8Var2 = this.c;
                ea8Var2.getClass();
                ea8 ea8Var3 = this.c;
                ea8Var3.getClass();
                n98VarB3 = dy6.b(context, ea8Var2, ea8Var3.a(bundle), g(), this.p);
            }
            f40Var2.addFirst(n98VarB3);
        }
        for (n98 n98Var3 : f40Var2) {
            Object obj2 = this.w.get(this.v.b(n98Var3.b.a));
            if (obj2 == null) {
                lb8.h(ch0.l(new StringBuilder("NavigatorBackStack for "), ba8Var.a, " should already be created"));
                return;
            }
            ((q98) obj2).a(n98Var3);
        }
        f40Var.addAll(f40Var2);
        f40Var.addLast(n98Var);
        ArrayList arrayListF0 = jv2.f0(f40Var2, n98Var);
        int size = arrayListF0.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListF0.get(i);
            i++;
            n98 n98Var4 = (n98) obj3;
            ea8 ea8Var4 = n98Var4.b.b;
            if (ea8Var4 != null) {
                i(n98Var4, e(ea8Var4.f));
            }
        }
    }

    public final boolean b() {
        f40 f40Var;
        while (true) {
            f40Var = this.g;
            if (f40Var.isEmpty() || !(((n98) f40Var.last()).b instanceof ea8)) {
                break;
            }
            m(this, (n98) f40Var.last());
        }
        n98 n98Var = (n98) f40Var.n();
        ArrayList arrayList = this.B;
        if (n98Var != null) {
            arrayList.add(n98Var);
        }
        this.A++;
        q();
        int i = this.A - 1;
        this.A = i;
        if (i == 0) {
            ArrayList arrayListX0 = jv2.x0(arrayList);
            arrayList.clear();
            int size = arrayListX0.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListX0.get(i2);
                i2++;
                n98 n98Var2 = (n98) obj;
                Iterator it = this.q.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        lb8.a();
                        return false;
                    }
                    ba8 ba8Var = n98Var2.b;
                    n98Var2.a();
                    throw null;
                }
                this.C.d(n98Var2);
            }
            ArrayList arrayList2 = new ArrayList(f40Var);
            clb clbVar = this.h;
            clbVar.getClass();
            clbVar.k(null, arrayList2);
            ArrayList arrayListN = n();
            clb clbVar2 = this.i;
            clbVar2.getClass();
            clbVar2.k(null, arrayListN);
        }
        return n98Var != null;
    }

    public final ba8 c(int i, ba8 ba8Var) {
        ba8 ba8Var2;
        ea8 ea8Var = this.c;
        if (ea8Var == null) {
            return null;
        }
        if (ea8Var.f == i) {
            if (ba8Var == null) {
                return ea8Var;
            }
            if (rg6.d(ea8Var, ba8Var) && ba8Var.b == null) {
                return this.c;
            }
        }
        n98 n98Var = (n98) this.g.n();
        if (n98Var == null || (ba8Var2 = n98Var.b) == null) {
            ba8Var2 = this.c;
            ba8Var2.getClass();
        }
        return d(ba8Var2, i, false, ba8Var);
    }

    public final n98 e(int i) {
        Object objPrevious;
        f40 f40Var = this.g;
        ListIterator listIterator = f40Var.listIterator(f40Var.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((n98) objPrevious).b.f != i);
        n98 n98Var = (n98) objPrevious;
        if (n98Var != null) {
            return n98Var;
        }
        StringBuilder sbM = px3.m(i, "No destination with ID ", " is on the NavController's back stack. The current destination is ");
        n98 n98Var2 = (n98) f40Var.n();
        sbM.append(n98Var2 != null ? n98Var2.b : null);
        throw new IllegalArgumentException(sbM.toString().toString());
    }

    public final ea8 f() {
        ea8 ea8Var = this.c;
        if (ea8Var != null) {
            ea8Var.getClass();
            return ea8Var;
        }
        oq3.j("You must call setGraph() before calling getGraph()");
        return null;
    }

    public final h27 g() {
        return this.o == null ? h27.c : this.r;
    }

    public final ea8 h(f40 f40Var) {
        ba8 ba8Var;
        n98 n98Var = (n98) f40Var.n();
        if (n98Var == null || (ba8Var = n98Var.b) == null) {
            ba8Var = this.c;
            ba8Var.getClass();
        }
        if (ba8Var instanceof ea8) {
            return (ea8) ba8Var;
        }
        ea8 ea8Var = ba8Var.b;
        ea8Var.getClass();
        return ea8Var;
    }

    public final void i(n98 n98Var, n98 n98Var2) {
        this.k.put(n98Var, n98Var2);
        LinkedHashMap linkedHashMap = this.l;
        if (linkedHashMap.get(n98Var2) == null) {
            linkedHashMap.put(n98Var2, new AtomicInteger(0));
        }
        Object obj = linkedHashMap.get(n98Var2);
        obj.getClass();
        ((AtomicInteger) obj).incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:112:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    /* JADX WARN: Code duplicated, block: B:120:? A[LOOP:7: B:72:0x01b4->B:120:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0106 A[LOOP:4: B:51:0x00fe->B:53:0x0106, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x0158  */
    /* JADX WARN: Code duplicated, block: B:59:0x0164  */
    /* JADX WARN: Code duplicated, block: B:64:0x017b  */
    /* JADX WARN: Code duplicated, block: B:67:0x018e  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ba A[Catch: all -> 0x01cf, TryCatch #0 {all -> 0x01cf, blocks: (B:71:0x019e, B:72:0x01b4, B:74:0x01ba, B:76:0x01ca, B:80:0x01d2), top: B:101:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x0211  */
    public final void j(ba8 ba8Var, Bundle bundle, pa8 pa8Var) {
        boolean z;
        boolean zK;
        vb8 vb8Var;
        jo9 jo9Var;
        int iNextIndex;
        ba8 ba8Var2;
        f40<n98> f40Var;
        qb8 qb8VarB;
        ba8 ba8Var3;
        ReentrantLock reentrantLock;
        ListIterator listIterator;
        int iNextIndex2;
        ea8 ea8Var;
        LinkedHashMap linkedHashMap = this.w;
        Iterator it = linkedHashMap.values().iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            } else {
                ((q98) it.next()).d = true;
            }
        }
        jo9 jo9Var2 = new jo9();
        if (pa8Var != null) {
            boolean z2 = pa8Var.e;
            boolean z3 = pa8Var.d;
            int i = pa8Var.c;
            if (i != -1) {
                zK = k(i, z3, z2);
            } else {
                zK = false;
            }
        } else {
            zK = false;
        }
        Bundle bundleA = ba8Var.a(bundle);
        if (pa8Var == null || !pa8Var.b) {
            vb8Var = this.v;
            if (pa8Var == null && pa8Var.a) {
                f40 f40Var2 = this.g;
                n98 n98Var = (n98) f40Var2.n();
                ListIterator listIterator2 = f40Var2.listIterator(f40Var2.a());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        if (((n98) listIterator2.previous()).b == ba8Var) {
                            iNextIndex = listIterator2.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex == -1) {
                    jo9Var = jo9Var2;
                    z = false;
                } else if (ba8Var instanceof ea8) {
                    int i2 = ea8.B1;
                    List listG = zua.g(new syb(zua.e(e43.L1, (ea8) ba8Var), e43.J1, 1));
                    if (f40Var2.c - iNextIndex == listG.size()) {
                        List listSubList = f40Var2.subList(iNextIndex, f40Var2.c);
                        ArrayList arrayList = new ArrayList(kv2.d(listSubList, 10));
                        Iterator it2 = listSubList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(Integer.valueOf(((n98) it2.next()).b.f));
                        }
                        if (arrayList.equals(listG)) {
                            f40Var = new f40();
                            while (f40Var2.size() - 1 >= iNextIndex) {
                                n98 n98Var2 = (n98) ov2.F(f40Var2);
                                p(n98Var2);
                                n98 n98Var3 = new n98(n98Var2.a, n98Var2.b, n98Var2.b.a(bundle), n98Var2.d, n98Var2.e, n98Var2.f, n98Var2.g);
                                n98Var3.d = n98Var2.d;
                                h27 h27Var = n98Var2.y1;
                                h27Var.getClass();
                                n98Var3.y1 = h27Var;
                                n98Var3.b();
                                f40Var.addFirst(n98Var3);
                                jo9Var2 = jo9Var2;
                            }
                            jo9Var = jo9Var2;
                            for (n98 n98Var4 : f40Var) {
                                ea8Var = n98Var4.b.b;
                                if (ea8Var != null) {
                                    i(n98Var4, e(ea8Var.f));
                                }
                                f40Var2.addLast(n98Var4);
                            }
                            for (n98 n98Var5 : f40Var) {
                                qb8VarB = vb8Var.b(n98Var5.b.a);
                                ba8Var3 = n98Var5.b;
                                if (ba8Var3 == null) {
                                    ba8Var3 = null;
                                }
                                if (ba8Var3 == null) {
                                    qb8VarB.c(ba8Var3);
                                    q98 q98VarB = qb8VarB.b();
                                    reentrantLock = q98VarB.a;
                                    reentrantLock.lock();
                                    try {
                                        ArrayList arrayListX0 = jv2.x0((Collection) q98VarB.e.a.getValue());
                                        listIterator = arrayListX0.listIterator(arrayListX0.size());
                                        while (true) {
                                            if (listIterator.hasPrevious()) {
                                                if (((n98) listIterator.previous()).f.equals(n98Var5.f)) {
                                                    iNextIndex2 = listIterator.nextIndex();
                                                    break;
                                                }
                                            } else {
                                                iNextIndex2 = -1;
                                                break;
                                            }
                                        }
                                        arrayListX0.set(iNextIndex2, n98Var5);
                                        q98VarB.b.k(null, arrayListX0);
                                        reentrantLock.unlock();
                                    } catch (Throwable th) {
                                        reentrantLock.unlock();
                                        throw th;
                                    }
                                }
                            }
                        }
                    }
                    jo9Var = jo9Var2;
                    z = false;
                } else if (n98Var == null || (ba8Var2 = n98Var.b) == null || ba8Var.f != ba8Var2.f) {
                    jo9Var = jo9Var2;
                    z = false;
                } else {
                    f40Var = new f40();
                    while (f40Var2.size() - 1 >= iNextIndex) {
                        n98 n98Var6 = (n98) ov2.F(f40Var2);
                        p(n98Var6);
                        n98 n98Var7 = new n98(n98Var6.a, n98Var6.b, n98Var6.b.a(bundle), n98Var6.d, n98Var6.e, n98Var6.f, n98Var6.g);
                        n98Var7.d = n98Var6.d;
                        h27 h27Var2 = n98Var6.y1;
                        h27Var2.getClass();
                        n98Var7.y1 = h27Var2;
                        n98Var7.b();
                        f40Var.addFirst(n98Var7);
                        jo9Var2 = jo9Var2;
                    }
                    jo9Var = jo9Var2;
                    while (r1.hasNext()) {
                        ea8Var = n98Var4.b.b;
                        if (ea8Var != null) {
                            i(n98Var4, e(ea8Var.f));
                        }
                        f40Var2.addLast(n98Var4);
                    }
                    while (r0.hasNext()) {
                        qb8VarB = vb8Var.b(n98Var5.b.a);
                        ba8Var3 = n98Var5.b;
                        if (ba8Var3 == null) {
                            ba8Var3 = null;
                        }
                        if (ba8Var3 == null) {
                            qb8VarB.c(ba8Var3);
                            q98 q98VarB2 = qb8VarB.b();
                            reentrantLock = q98VarB2.a;
                            reentrantLock.lock();
                            ArrayList arrayListX1 = jv2.x0((Collection) q98VarB2.e.a.getValue());
                            listIterator = arrayListX1.listIterator(arrayListX1.size());
                            while (true) {
                                if (listIterator.hasPrevious()) {
                                    if (((n98) listIterator.previous()).f.equals(n98Var5.f)) {
                                        iNextIndex2 = listIterator.nextIndex();
                                        break;
                                    }
                                } else {
                                    iNextIndex2 = -1;
                                    break;
                                }
                            }
                            arrayListX1.set(iNextIndex2, n98Var5);
                            q98VarB2.b.k(null, arrayListX1);
                            reentrantLock.unlock();
                        }
                    }
                }
            } else {
                jo9Var = jo9Var2;
                z = false;
            }
            if (z) {
                jo9Var2 = jo9Var;
            } else {
                n98 n98VarB = dy6.b(this.a, ba8Var, bundleA, g(), this.p);
                qb8 qb8VarB2 = vb8Var.b(ba8Var.a);
                List listM = kv2.m(n98VarB);
                jo9Var2 = jo9Var;
                this.x = new sf7(jo9Var2, this, ba8Var, bundleA, 1);
                qb8VarB2.d(listM, pa8Var);
                this.x = null;
            }
        } else if (this.m.containsKey(Integer.valueOf(ba8Var.f))) {
            jo9Var2.a = o(ba8Var.f, bundleA, pa8Var);
            z = false;
        } else {
            vb8Var = this.v;
            if (pa8Var == null) {
                jo9Var = jo9Var2;
                z = false;
            } else {
                jo9Var = jo9Var2;
                z = false;
            }
            if (z) {
                n98 n98VarB2 = dy6.b(this.a, ba8Var, bundleA, g(), this.p);
                qb8 qb8VarB3 = vb8Var.b(ba8Var.a);
                List listM2 = kv2.m(n98VarB2);
                jo9Var2 = jo9Var;
                this.x = new sf7(jo9Var2, this, ba8Var, bundleA, 1);
                qb8VarB3.d(listM2, pa8Var);
                this.x = null;
            } else {
                jo9Var2 = jo9Var;
            }
        }
        r();
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            ((q98) it3.next()).d = false;
        }
        if (zK || jo9Var2.a || z) {
            b();
        } else {
            q();
        }
    }

    public final boolean k(int i, boolean z, boolean z2) {
        ba8 ba8Var;
        boolean z3;
        f40 f40Var = this.g;
        if (f40Var.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = jv2.i0(f40Var).iterator();
        while (true) {
            if (!it.hasNext()) {
                ba8Var = null;
                break;
            }
            ba8 ba8Var2 = ((n98) it.next()).b;
            qb8 qb8VarB = this.v.b(ba8Var2.a);
            if (z || ba8Var2.f != i) {
                arrayList.add(qb8VarB);
            }
            if (ba8Var2.f == i) {
                ba8Var = ba8Var2;
                break;
            }
        }
        if (ba8Var == null) {
            int i2 = ba8.Y;
            Log.i("NavController", "Ignoring popBackStack to destination " + xkf.d(this.a, i) + " as it was not found on the current back stack");
            return false;
        }
        jo9 jo9Var = new jo9();
        f40 f40Var2 = new f40();
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z3 = z2;
                break;
            }
            int i4 = i3 + 1;
            qb8 qb8Var = (qb8) arrayList.get(i3);
            jo9 jo9Var2 = new jo9();
            n98 n98Var = (n98) f40Var.last();
            z3 = z2;
            this.y = new r98(jo9Var2, jo9Var, this, z3, f40Var2);
            qb8Var.e(n98Var, z3);
            this.y = null;
            if (!jo9Var2.a) {
                break;
            }
            i3 = i4;
        }
        if (z3) {
            LinkedHashMap linkedHashMap = this.m;
            if (!z) {
                wz4 wz4Var = new wz4(new syb(zua.e(e43.H1, ba8Var), new s98(this, 0), 0));
                while (wz4Var.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((ba8) wz4Var.next()).f);
                    NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) f40Var2.i();
                    linkedHashMap.put(numValueOf, navBackStackEntryState != null ? navBackStackEntryState.a : null);
                }
            }
            if (!f40Var2.isEmpty()) {
                NavBackStackEntryState navBackStackEntryState2 = (NavBackStackEntryState) f40Var2.first();
                int i5 = navBackStackEntryState2.b;
                String str = navBackStackEntryState2.a;
                wz4 wz4Var2 = new wz4(new syb(zua.e(e43.I1, c(i5, null)), new s98(this, 1), 0));
                while (wz4Var2.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(((ba8) wz4Var2.next()).f), str);
                }
                if (linkedHashMap.values().contains(str)) {
                    this.n.put(str, f40Var2);
                }
            }
        }
        r();
        return jo9Var.a;
    }

    public final void l(n98 n98Var, boolean z, f40 f40Var) {
        u98 u98Var;
        Set set;
        f40 f40Var2 = this.g;
        n98 n98Var2 = (n98) f40Var2.last();
        if (!rg6.d(n98Var2, n98Var)) {
            StringBuilder sb = new StringBuilder("Attempted to pop ");
            sb.append(n98Var.b);
            ba8 ba8Var = n98Var2.b;
            sb.append(", which is not the top of the back stack (");
            sb.append(ba8Var);
            sb.append(')');
            throw new IllegalStateException(sb.toString().toString());
        }
        ov2.F(f40Var2);
        q98 q98Var = (q98) this.w.get(this.v.b(n98Var2.b.a));
        boolean z2 = true;
        if ((q98Var == null || (set = (Set) q98Var.f.a.getValue()) == null || !set.contains(n98Var2)) && !this.l.containsKey(n98Var2)) {
            z2 = false;
        }
        h27 h27Var = n98Var2.X.d;
        h27 h27Var2 = h27.c;
        if (h27Var.compareTo(h27Var2) >= 0) {
            if (z) {
                n98Var2.y1 = h27Var2;
                n98Var2.b();
                f40Var.addFirst(new NavBackStackEntryState(n98Var2));
            }
            if (z2) {
                n98Var2.y1 = h27Var2;
                n98Var2.b();
            } else {
                n98Var2.y1 = h27.a;
                n98Var2.b();
                p(n98Var2);
            }
        }
        if (z || z2 || (u98Var = this.p) == null) {
            return;
        }
        otc otcVar = (otc) u98Var.a.remove(n98Var2.f);
        if (otcVar != null) {
            otcVar.a();
        }
    }

    public final ArrayList n() {
        h27 h27Var;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.w.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            h27Var = h27.d;
            if (!zHasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((q98) it.next()).f.a.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                n98 n98Var = (n98) obj;
                if (!arrayList.contains(n98Var) && n98Var.y1.compareTo(h27Var) < 0) {
                    arrayList2.add(obj);
                }
            }
            ov2.A(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.g) {
            n98 n98Var2 = (n98) obj2;
            if (!arrayList.contains(n98Var2) && n98Var2.y1.compareTo(h27Var) >= 0) {
                arrayList3.add(obj2);
            }
        }
        ov2.A(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            if (!(((n98) obj3).b instanceof ea8)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean o(int i, Bundle bundle, pa8 pa8Var) {
        ba8 ba8VarF;
        n98 n98Var;
        ba8 ba8Var;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.m;
        int i2 = 0;
        if (!linkedHashMap.containsKey(numValueOf)) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i));
        ov2.D(linkedHashMap.values(), new t98(str, 0));
        f40<NavBackStackEntryState> f40Var = (f40) gfc.c(this.n).remove(str);
        ArrayList arrayList = new ArrayList();
        n98 n98Var2 = (n98) this.g.n();
        if (n98Var2 == null || (ba8VarF = n98Var2.b) == null) {
            ba8VarF = f();
        }
        if (f40Var != null) {
            for (NavBackStackEntryState navBackStackEntryState : f40Var) {
                ba8 ba8VarD = d(ba8VarF, navBackStackEntryState.b, true, null);
                Context context = this.a;
                if (ba8VarD == null) {
                    int i3 = ba8.Y;
                    lb8.n("Restore State failed: destination ", xkf.d(context, navBackStackEntryState.b), " cannot be found from the current destination ", ba8VarF);
                    return false;
                }
                arrayList.add(navBackStackEntryState.a(context, ba8VarD, g(), this.p));
                ba8VarF = ba8VarD;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (!(((n98) obj).b instanceof ea8)) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            n98 n98Var3 = (n98) obj2;
            List list = (List) jv2.X(arrayList2);
            if (rg6.d((list == null || (n98Var = (n98) jv2.W(list)) == null || (ba8Var = n98Var.b) == null) ? null : ba8Var.a, n98Var3.b.a)) {
                list.add(n98Var3);
            } else {
                arrayList2.add(kv2.p(n98Var3));
            }
        }
        jo9 jo9Var = new jo9();
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            List list2 = (List) obj3;
            qb8 qb8VarB = this.v.b(((n98) jv2.N(list2)).b.a);
            this.x = new uo(jo9Var, arrayList, new mo9(), this, bundle, 1);
            qb8VarB.d(list2, pa8Var);
            this.x = null;
        }
        return jo9Var.a;
    }

    public final void p(n98 n98Var) {
        n98Var.getClass();
        n98 n98Var2 = (n98) this.k.remove(n98Var);
        if (n98Var2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.l;
        AtomicInteger atomicInteger = (AtomicInteger) linkedHashMap.get(n98Var2);
        Integer numValueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            q98 q98Var = (q98) this.w.get(this.v.b(n98Var2.b.a));
            if (q98Var != null) {
                q98Var.b(n98Var2);
            }
            linkedHashMap.remove(n98Var2);
        }
    }

    public final void q() {
        AtomicInteger atomicInteger;
        Set set;
        ArrayList arrayListX0 = jv2.x0(this.g);
        if (arrayListX0.isEmpty()) {
            return;
        }
        ba8 ba8Var = ((n98) jv2.W(arrayListX0)).b;
        ArrayList arrayList = new ArrayList();
        if (ba8Var instanceof k44) {
            Iterator it = jv2.i0(arrayListX0).iterator();
            while (it.hasNext()) {
                ba8 ba8Var2 = ((n98) it.next()).b;
                arrayList.add(ba8Var2);
                if (!(ba8Var2 instanceof k44) && !(ba8Var2 instanceof ea8)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (n98 n98Var : jv2.i0(arrayListX0)) {
            h27 h27Var = n98Var.y1;
            ba8 ba8Var3 = n98Var.b;
            h27 h27Var2 = h27.e;
            h27 h27Var3 = h27.d;
            if (ba8Var != null && ba8Var3.f == ba8Var.f) {
                if (h27Var != h27Var2) {
                    q98 q98Var = (q98) this.w.get(this.v.b(ba8Var3.a));
                    if (rg6.d((q98Var == null || (set = (Set) q98Var.f.a.getValue()) == null) ? null : Boolean.valueOf(set.contains(n98Var)), Boolean.TRUE) || ((atomicInteger = (AtomicInteger) this.l.get(n98Var)) != null && atomicInteger.get() == 0)) {
                        map.put(n98Var, h27Var3);
                    } else {
                        map.put(n98Var, h27Var2);
                    }
                }
                ba8 ba8Var4 = (ba8) jv2.P(arrayList);
                if (ba8Var4 != null && ba8Var4.f == ba8Var3.f) {
                    ov2.E(arrayList);
                }
                ba8Var = ba8Var.b;
            } else if (arrayList.isEmpty() || ba8Var3.f != ((ba8) jv2.N(arrayList)).f) {
                n98Var.y1 = h27.c;
                n98Var.b();
            } else {
                ba8 ba8Var5 = (ba8) ov2.E(arrayList);
                if (h27Var == h27Var2) {
                    n98Var.y1 = h27Var3;
                    n98Var.b();
                } else if (h27Var != h27Var3) {
                    map.put(n98Var, h27Var3);
                }
                ea8 ea8Var = ba8Var5.b;
                if (ea8Var != null && !arrayList.contains(ea8Var)) {
                    arrayList.add(ea8Var);
                }
            }
        }
        int size = arrayListX0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListX0.get(i);
            i++;
            n98 n98Var2 = (n98) obj;
            h27 h27Var4 = (h27) map.get(n98Var2);
            if (h27Var4 != null) {
                n98Var2.getClass();
                n98Var2.y1 = h27Var4;
                n98Var2.b();
            } else {
                n98Var2.b();
            }
        }
    }

    public final void r() {
        int i;
        boolean z = false;
        if (this.u) {
            f40 f40Var = this.g;
            if (f40Var == null || !f40Var.isEmpty()) {
                Iterator it = f40Var.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (!(((n98) it.next()).b instanceof ea8) && (i = i + 1) < 0) {
                        kv2.r();
                        throw null;
                    }
                }
            } else {
                i = 0;
            }
            if (i > 1) {
                z = true;
            }
        }
        this.t.f(z);
    }
}
