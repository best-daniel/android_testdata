package defpackage;

import androidx.compose.runtime.Composer;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i6f {
    public static final mnf a = new mnf(22);

    public static final void a(Object obj, int i, rz6 rz6Var, z23 z23Var, Composer composer, int i2) {
        int i3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(872548579);
        if ((i2 & 6) == 0) {
            i3 = (qc5Var.i(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= qc5Var.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= qc5Var.i(rz6Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= qc5Var.i(z23Var) ? 2048 : 1024;
        }
        if (qc5Var.V(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zG = qc5Var.g(obj) | qc5Var.g(rz6Var);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zG || objS == j48Var) {
                objS = new pz6(obj, rz6Var);
                qc5Var.o0(objS);
            }
            pz6 pz6Var = (pz6) objS;
            pz6Var.c = i;
            y68 y68Var = pz6Var.g;
            nf4 nf4Var = xz8.a;
            pz6 pz6Var2 = (pz6) qc5Var.k(nf4Var);
            abb abbVarP = xze.p();
            Function1 function1E = abbVarP != null ? abbVarP.e() : null;
            abb abbVarT = xze.t(abbVarP);
            try {
                if (pz6Var2 != ((pz6) ((tbb) y68Var).getValue())) {
                    ((tbb) y68Var).setValue(pz6Var2);
                    if (pz6Var.d > 0) {
                        pz6 pz6Var3 = pz6Var.e;
                        if (pz6Var3 != null) {
                            pz6Var3.b();
                        }
                        if (pz6Var2 != null) {
                            pz6Var2.a();
                        } else {
                            pz6Var2 = null;
                        }
                        pz6Var.e = pz6Var2;
                    }
                }
                xze.v(abbVarP, abbVarT, function1E);
                boolean zG2 = qc5Var.g(pz6Var);
                Object objS2 = qc5Var.S();
                if (zG2 || objS2 == j48Var) {
                    objS2 = new yz5(pz6Var, 18);
                    qc5Var.o0(objS2);
                }
                xze.c(pz6Var, (Function1) objS2, qc5Var);
                jjf.a(nf4Var.a(pz6Var), z23Var, qc5Var, ((i3 >> 6) & 112) | 8);
            } catch (Throwable th) {
                xze.v(abbVarP, abbVarT, function1E);
                throw th;
            }
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yy0(obj, i, rz6Var, z23Var, i2);
        }
    }

    public static final int b(SerialDescriptor serialDescriptor, ym6 ym6Var, String str) {
        serialDescriptor.getClass();
        str.getClass();
        g(ym6Var, serialDescriptor);
        int iE = serialDescriptor.e(str);
        if (iE != -3 || !ym6Var.a.i) {
            return iE;
        }
        h9d h9dVar = ym6Var.c;
        ge6 ge6Var = new ge6(4, serialDescriptor, ym6Var);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) h9dVar.b;
        Map map = (Map) concurrentHashMap.get(serialDescriptor);
        mnf mnfVar = a;
        Object obj = map != null ? map.get(mnfVar) : null;
        Object objInvoke = obj != null ? obj : null;
        if (objInvoke == null) {
            objInvoke = ge6Var.invoke();
            Object concurrentHashMap2 = concurrentHashMap.get(serialDescriptor);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(serialDescriptor, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(mnfVar, objInvoke);
        }
        Integer num = (Integer) ((Map) objInvoke).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int c(SerialDescriptor serialDescriptor, ym6 ym6Var, String str, String str2) {
        serialDescriptor.getClass();
        str.getClass();
        int iB = b(serialDescriptor, ym6Var, str);
        if (iB != -3) {
            return iB;
        }
        throw new SerializationException(serialDescriptor.b() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static final boolean d(ym6 ym6Var, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (ym6Var.a.b) {
            return true;
        }
        List annotations = serialDescriptor.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof zn6) {
                return true;
            }
        }
        return false;
    }

    public static yx1 e(List list, List list2) {
        String str;
        list.getClass();
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof b52) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        Iterator it2 = list2.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(kv2.d(arrayList, 10), kv2.d(list2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            int iIntValue = ((Number) it2.next()).intValue();
            arrayList2.add(m6f.i(iIntValue, ((b52) next).a, kv2.m(Integer.valueOf(iIntValue))));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        Iterator it3 = list.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it3.hasNext()) {
                i2 = -1;
                break;
            }
            n52 n52Var = (n52) it3.next();
            if ((n52Var instanceof e52) && ((e52) n52Var).a <= 2) {
                break;
            }
            i2++;
        }
        Object objQ = jv2.Q(i2, list);
        e52 e52Var = objQ instanceof e52 ? (e52) objQ : null;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list) {
            int i3 = i + 1;
            if (i < 0) {
                kv2.s();
                throw null;
            }
            n52 n52Var2 = (n52) obj2;
            if (!(n52Var2 instanceof b52)) {
                if ((n52Var2 instanceof a52) || (n52Var2 instanceof z42)) {
                    arrayList4.add(n52Var2);
                } else if (i != i2) {
                    arrayList3.add(n52Var2);
                }
            }
            i = i3;
        }
        if (e52Var == null || (str = e52Var.b) == null) {
            str = "";
        }
        return new yx1(str, e52Var, arrayList3, arrayList2, arrayList4);
    }

    public static yrb f(yrb yrbVar) {
        if ((yrbVar instanceof asb) || (yrbVar instanceof zrb)) {
            return yrbVar;
        }
        return yrbVar instanceof Serializable ? new zrb(yrbVar) : new asb(yrbVar);
    }

    public static final void g(ym6 ym6Var, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        ym6Var.getClass();
        rg6.d(serialDescriptor.a(), cpb.d);
    }
}
