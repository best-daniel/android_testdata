package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bcb {
    public final Function1 a;
    public boolean c;
    public x95 h;
    public acb i;
    public final AtomicReference b = new AtomicReference(null);
    public final cs5 d = new cs5(this, 21);
    public final b9a e = new b9a(this, 18);
    public final d78 f = new d78(new acb[16]);
    public final Object g = new Object();
    public long j = -1;

    public bcb(Function1 function1) {
        this.a = function1;
    }

    public final void a() {
        synchronized (this.g) {
            d78 d78Var = this.f;
            Object[] objArr = d78Var.a;
            int i = d78Var.c;
            for (int i2 = 0; i2 < i; i2++) {
                acb acbVar = (acb) objArr[i2];
                acbVar.e.a();
                acbVar.f.a();
                acbVar.l.a();
                acbVar.m.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[Catch: all -> 0x008e, LOOP:1: B:14:0x002d->B:26:0x0074, LOOP_END, TryCatch #0 {all -> 0x008e, blocks: (B:4:0x0007, B:8:0x0011, B:27:0x0078, B:29:0x0080, B:34:0x0090, B:31:0x0085, B:11:0x0021, B:14:0x002d, B:16:0x0041, B:18:0x004f, B:20:0x0059, B:22:0x0069, B:26:0x0074, B:35:0x0094), top: B:40:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0078 A[EDGE_INSN: B:47:0x0078->B:27:0x0078 BREAK  A[LOOP:1: B:14:0x002d->B:26:0x0074], SYNTHETIC] */
    public final void b(Object obj) {
        int i;
        synchronized (this.g) {
            try {
                d78 d78Var = this.f;
                int i2 = d78Var.c;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    Object[] objArr = d78Var.a;
                    if (i3 < i2) {
                        acb acbVar = (acb) objArr[i3];
                        c68 c68Var = (c68) acbVar.f.k(obj);
                        if (c68Var == null) {
                            i = i3;
                        } else {
                            Object[] objArr2 = c68Var.b;
                            int[] iArr = c68Var.c;
                            long[] jArr = c68Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i5 = 0;
                                while (true) {
                                    long j = jArr[i5];
                                    i = i3;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                                        for (int i7 = 0; i7 < i6; i7++) {
                                            if ((j & 255) < 128) {
                                                int i8 = (i5 << 3) + i7;
                                                Object obj2 = objArr2[i8];
                                                int i9 = iArr[i8];
                                                acbVar.c(obj, obj2);
                                            }
                                            j >>= 8;
                                        }
                                        if (i6 != 8) {
                                            break;
                                        }
                                        if (i5 != length) {
                                            break;
                                        }
                                        i5++;
                                        i3 = i;
                                    } else if (i5 != length) {
                                        break;
                                        break;
                                    } else {
                                        i5++;
                                        i3 = i;
                                    }
                                }
                            } else {
                                i = i3;
                            }
                        }
                        if (!acbVar.f.j()) {
                            i4++;
                        } else if (i4 > 0) {
                            Object[] objArr3 = d78Var.a;
                            objArr3[i - i4] = objArr3[i];
                        }
                        i3 = i + 1;
                    } else {
                        int i10 = i2 - i4;
                        Arrays.fill(objArr, i10, i2, (Object) null);
                        d78Var.c = i10;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.g) {
            z = this.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        a53.b("Unexpected notification");
                        rr3.d();
                        return false;
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.g) {
                d78 d78Var = this.f;
                Object[] objArr = d78Var.a;
                int i = d78Var.c;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((acb) objArr[i2]).a(set) || z2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d8  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(Object obj, Function1 function1, ma5 ma5Var) {
        d78 d78Var;
        Object obj2;
        acb acbVar;
        boolean z;
        acb acbVar2;
        long j;
        long j2;
        acb acbVar3;
        abb pdcVar;
        long j3;
        c68 c68Var;
        int i;
        long j4;
        c68 c68Var2;
        long jC = kq7.c();
        synchronized (this.g) {
            d78Var = this.f;
            Object[] objArr = d78Var.a;
            int i2 = d78Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i3];
                if (((acb) obj2).a == function1) {
                    break;
                } else {
                    i3++;
                }
            }
            acbVar = (acb) obj2;
            z = true;
            if (acbVar == null) {
                function1.getClass();
                gfc.d(1, function1);
                acbVar = new acb(function1);
                d78Var.b(acbVar);
            }
            acbVar2 = this.i;
            j = this.j;
        }
        Object obj3 = d78Var;
        if (j != -1 && j != jC) {
            obj3 = d78Var;
            StringBuilder sbP = oe9.p(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
            sbP.append(jC);
            sbP.append(", name=");
            sbP.append(Thread.currentThread().getName());
            sbP.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            h69.a(sbP.toString());
            obj3 = "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.";
        }
        try {
            obj3 = d78Var;
            synchronized (this.g) {
                try {
                    this.i = acbVar;
                    this.j = jC;
                } catch (Throwable th) {
                    th = th;
                    j2 = obj3;
                }
            }
            b9a b9aVar = this.e;
            Object obj4 = acbVar.b;
            c68 c68Var3 = acbVar.c;
            int i4 = acbVar.d;
            acbVar.b = obj;
            acbVar.c = (c68) acbVar.f.g(obj);
            if (acbVar.d == -1) {
                acbVar.d = Long.hashCode(hbb.h().g());
            }
            pc5 pc5Var = acbVar.i;
            d78 d78VarA = vbb.a();
            try {
                d78VarA.b(pc5Var);
                if (b9aVar == null) {
                    ma5Var.invoke();
                    acbVar3 = acbVar;
                } else {
                    abb abbVar = (abb) hbb.b.get();
                    if (abbVar instanceof pdc) {
                        acbVar3 = acbVar;
                        if (((pdc) abbVar).t == kq7.c()) {
                            Function1 function2 = ((pdc) abbVar).r;
                            Function1 function3 = ((pdc) abbVar).s;
                            try {
                                ((pdc) abbVar).r = hbb.i(b9aVar, function2, true);
                                ((pdc) abbVar).s = function3;
                                ma5Var.invoke();
                                ((pdc) abbVar).r = function2;
                                ((pdc) abbVar).s = function3;
                            } catch (Throwable th2) {
                                ((pdc) abbVar).r = function2;
                                ((pdc) abbVar).s = function3;
                                throw th2;
                            }
                        }
                    } else {
                        acbVar3 = acbVar;
                    }
                    if (abbVar == null || (abbVar instanceof w68)) {
                        pdcVar = new pdc(abbVar instanceof w68 ? (w68) abbVar : null, b9aVar, null, true, false);
                    } else {
                        pdcVar = abbVar.u(b9aVar);
                    }
                    try {
                        abb abbVarJ = pdcVar.j();
                        try {
                            ma5Var.invoke();
                            abb.q(abbVarJ);
                            pdcVar.c();
                        } catch (Throwable th3) {
                            try {
                                abb.q(abbVarJ);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    pdcVar.c();
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                    d78VarA.l(d78VarA.c - 1);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                d78VarA.l(d78VarA.c - 1);
                acb acbVar4 = acbVar3;
                Object obj5 = acbVar4.b;
                obj5.getClass();
                int i5 = acbVar4.d;
                c68 c68Var4 = acbVar4.c;
                if (c68Var4 != null) {
                    try {
                        long[] jArr = c68Var4.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j5 = jArr[i6];
                                boolean z2 = z;
                                c68 c68Var5 = c68Var4;
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                                    int i8 = 0;
                                    while (i8 < i7) {
                                        if ((j5 & 255) < 128) {
                                            i = i8;
                                            int i9 = (i6 << 3) + i;
                                            j4 = j5;
                                            c68Var2 = c68Var5;
                                            Object obj6 = c68Var2.b[i9];
                                            j3 = j;
                                            try {
                                                boolean z3 = c68Var2.c[i9] != i5 ? z2 : false;
                                                if (z3) {
                                                    acbVar4.c(obj5, obj6);
                                                }
                                                if (z3) {
                                                    c68Var2.g(i9);
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j2 = j3;
                                                synchronized (this.g) {
                                                    this.i = acbVar2;
                                                    this.j = j2;
                                                }
                                                throw th;
                                            }
                                        } else {
                                            i = i8;
                                            j4 = j5;
                                            c68Var2 = c68Var5;
                                            j3 = j;
                                        }
                                        i8 = i + 1;
                                        long j6 = j3;
                                        c68Var5 = c68Var2;
                                        j5 = j4 >> 8;
                                        j = j6;
                                    }
                                    c68Var = c68Var5;
                                    j3 = j;
                                    if (i7 != 8) {
                                        break;
                                    }
                                } else {
                                    c68Var = c68Var5;
                                    j3 = j;
                                }
                                if (i6 == length) {
                                    break;
                                }
                                i6++;
                                c68Var4 = c68Var;
                                z = z2;
                                j = j3;
                            }
                        } else {
                            j3 = j;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        j3 = j;
                        j2 = j3;
                        synchronized (this.g) {
                            this.i = acbVar2;
                            this.j = j2;
                            throw th;
                        }
                    }
                } else {
                    j3 = j;
                }
                acbVar4.b = obj4;
                acbVar4.c = c68Var3;
                acbVar4.d = i4;
                synchronized (this.g) {
                    this.i = acbVar2;
                    this.j = j3;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            j2 = j;
        }
    }

    public final void e() {
        cs5 cs5Var = this.d;
        hbb.b(hbb.a);
        synchronized (hbb.c) {
            hbb.h = jv2.f0(hbb.h, cs5Var);
        }
        this.h = new x95(cs5Var, 25);
    }
}
