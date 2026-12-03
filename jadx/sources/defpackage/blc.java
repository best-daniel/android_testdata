package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class blc {
    public final jlc a;
    public final z0c b;
    public final Object c;
    public i13 d;
    public final f90 e;
    public final f40 f;
    public boolean g;
    public final LinkedHashMap h;
    public final LinkedHashMap i;
    public final LinkedHashSet j;
    public final LinkedHashSet k;
    public qt9 l;
    public pd m;
    public zf n;
    public ql0 o;
    public final xkc p;
    public final f90 q;

    public blc(jlc jlcVar, z0c z0cVar) {
        jlcVar.getClass();
        this.a = jlcVar;
        this.b = z0cVar;
        this.c = new Object();
        this.e = xud.c(0);
        this.f = new f40();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
        this.p = new xkc(this);
        this.q = xud.c(0);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0133  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d A[Catch: all -> 0x0156, TRY_LEAVE, TryCatch #4 {, blocks: (B:69:0x0149, B:71:0x014d), top: B:90:0x0149 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:90:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x0133, please report this as an issue */
    public final Object a(kf3 kf3Var) {
        zkc zkcVar;
        oo9 oo9Var;
        us9 us9Var;
        i13 i13Var;
        int iIncrementAndGet;
        if (kf3Var instanceof zkc) {
            zkcVar = (zkc) kf3Var;
            int i = zkcVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zkcVar.d = i - Integer.MIN_VALUE;
            } else {
                zkcVar = new zkc(this, kf3Var);
            }
        } else {
            zkcVar = new zkc(this, kf3Var);
        }
        Object objC = zkcVar.b;
        zh3 zh3Var = zh3.a;
        int i2 = zkcVar.d;
        if (i2 == 0) {
            oo9 oo9VarL = ksb.l(objC);
            try {
                oe1 oe1VarA = this.a.a();
                zkcVar.a = oo9VarL;
                zkcVar.d = 1;
                objC = oe1VarA.c(zkcVar);
                if (objC == zh3Var) {
                    return zh3Var;
                }
                oo9Var = oo9VarL;
            } catch (CancellationException e) {
                e = e;
                oo9Var = oo9VarL;
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "Cannot acquire session at " + this, e);
                }
                synchronized (this.c) {
                    if (this.g) {
                        this.g = false;
                        oo9Var.a = this.d;
                        this.d = null;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oo9Var = zkcVar.a;
            try {
                mwc.g(objC);
            } catch (CancellationException e2) {
                e = e2;
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "Cannot acquire session at " + this, e);
                }
                synchronized (this.c) {
                    if (this.g) {
                        this.g = false;
                        oo9Var.a = this.d;
                        this.d = null;
                    }
                }
            }
        }
        AutoCloseable autoCloseable = (AutoCloseable) objC;
        try {
            re1 re1Var = (re1) autoCloseable;
            synchronized (this.c) {
                if (this.j.isEmpty()) {
                    us9Var = null;
                } else {
                    qt9 qt9Var = this.l;
                    List listV0 = jv2.v0(this.j);
                    LinkedHashMap linkedHashMapJ = jq7.j(this.b.h(this.l), jq7.p(this.h));
                    LinkedHashMap linkedHashMapQ = jq7.q(this.i);
                    yx7 yx7Var = nyb.b;
                    f90 f90Var = this.e;
                    f90Var.getClass();
                    linkedHashMapQ.put(yx7Var, new Integer(f90.b.incrementAndGet(f90Var)));
                    ArrayList arrayListX0 = jv2.x0(this.k);
                    arrayListX0.add(this.p);
                    us9Var = new us9(listV0, linkedHashMapJ, linkedHashMapQ, arrayListX0, qt9Var, 32);
                }
                i13Var = this.d;
                this.g = false;
                this.d = null;
            }
            if (us9Var == null) {
                re1Var.i();
                oo9Var.a = i13Var;
            } else {
                if (i13Var != null) {
                    synchronized (this.c) {
                        this.f.addLast(new ykc(this.e.a, i13Var));
                        f90 f90Var2 = this.q;
                        f90Var2.getClass();
                        iIncrementAndGet = f90.b.incrementAndGet(f90Var2);
                    }
                    bye.a(iIncrementAndGet);
                }
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "Update RepeatingRequest: " + us9Var);
                }
                re1Var.getClass();
                us9Var.getClass();
                if (re1Var.a.a()) {
                    x21.m("Cannot call startRepeating on ", re1Var, " after close.");
                } else {
                    re1Var.b.d(us9Var);
                }
                b(re1Var, us9Var.b);
            }
            u0e.i(autoCloseable, null);
            h13 h13Var = (h13) oo9Var.a;
            if (h13Var != null) {
                ((i13) h13Var).S(iic.a);
            }
            return iic.a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                u0e.i(autoCloseable, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(re1 re1Var, Map map) {
        pd pdVarI;
        zf zfVar;
        Object next;
        CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
        key.getClass();
        Object obj = null;
        Object obj2 = map != null ? map.get(key) : null;
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num != null) {
            int iIntValue = num.intValue();
            List list = pd.b;
            pdVarI = lq3.i(iIntValue);
        } else {
            pdVarI = null;
        }
        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AF_MODE;
        key2.getClass();
        Object obj3 = map != null ? map.get(key2) : null;
        Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Iterator it = zf.b.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((zf) next).a != iIntValue2);
            zfVar = (zf) next;
        } else {
            zfVar = null;
        }
        CaptureRequest.Key key3 = CaptureRequest.CONTROL_AWB_MODE;
        key3.getClass();
        Object obj4 = map != null ? map.get(key3) : null;
        Integer num3 = obj4 instanceof Integer ? (Integer) obj4 : null;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            for (Object obj5 : ql0.b) {
                if (((ql0) obj5).a == iIntValue3) {
                    obj = obj5;
                    break;
                }
            }
            obj = (ql0) obj;
        }
        ql0 ql0Var = obj;
        boolean z = false;
        boolean z2 = (pdVarI == null || pdVarI.equals(this.m)) ? false : true;
        boolean z3 = (zfVar == null || zfVar.equals(this.n)) ? false : true;
        if (ql0Var != 0 && !ql0Var.equals(this.o)) {
            z = true;
        }
        if (z2 || z3 || z) {
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "UseCaseCameraState: Updating 3A modes: AE(" + pdVarI + ", changed=" + z2 + "), AF(" + zfVar + ", changed=" + z3 + "), AWB(" + ql0Var + ", changed=" + z + ')');
            }
            od1.a(re1Var, pdVarI, zfVar, ql0Var, null, null, null, 56);
            if (pdVarI != null) {
                this.m = pdVarI;
            }
            if (zfVar != null) {
                this.n = zfVar;
            }
            if (ql0Var != 0) {
                this.o = ql0Var;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object c(LinkedHashMap linkedHashMap, Map map, Set set, qt9 qt9Var, Set set2, kf3 kf3Var) {
        alc alcVar;
        oo9 oo9Var;
        if (kf3Var instanceof alc) {
            alcVar = (alc) kf3Var;
            int i = alcVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                alcVar.d = i - Integer.MIN_VALUE;
            } else {
                alcVar = new alc(this, kf3Var);
            }
        } else {
            alcVar = new alc(this, kf3Var);
        }
        Object obj = alcVar.b;
        Object obj2 = zh3.a;
        int i2 = alcVar.d;
        if (i2 == 0) {
            oo9 oo9VarL = ksb.l(obj);
            synchronized (this.c) {
                try {
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "UseCaseCameraState#updateState: parameters = " + linkedHashMap + ", internalParameters = " + map + ", streams = " + set + ", template = " + qt9Var);
                    }
                    if (linkedHashMap != null) {
                        this.h.clear();
                        this.h.putAll(linkedHashMap);
                    }
                    if (map != null) {
                        this.i.clear();
                        this.i.putAll(map);
                    }
                    if (set != null) {
                        this.j.clear();
                        this.j.addAll(set);
                    }
                    if (qt9Var != null) {
                        this.l = qt9Var;
                    }
                    if (set2 != null) {
                        this.k.clear();
                        this.k.addAll(set2);
                    }
                    i13 i13VarB = this.d;
                    if (i13VarB == null) {
                        i13VarB = zif.b();
                        this.d = i13VarB;
                    }
                    if (this.g) {
                        return i13VarB;
                    }
                    this.g = true;
                    oo9VarL.a = i13VarB;
                    alcVar.a = oo9VarL;
                    alcVar.d = 1;
                    if (a(alcVar) == obj2) {
                        return obj2;
                    }
                    oo9Var = oo9VarL;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oo9Var = alcVar.a;
            mwc.g(obj);
        }
        return oo9Var.a;
    }
}
