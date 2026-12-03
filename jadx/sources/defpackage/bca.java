package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bca {
    public static final long o;
    public static final /* synthetic */ int p = 0;
    public final xh3 a;
    public final vwa b;
    public final d33 c;
    public final Function1 d;
    public int f;
    public long m;
    public final LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap g = new LinkedHashMap();
    public final LinkedHashMap h = new LinkedHashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final LinkedHashMap k = new LinkedHashMap();
    public final LinkedHashMap l = new LinkedHashMap();
    public final ArrayList n = new ArrayList();

    static {
        uue uueVar = ye4.b;
        o = uof.h(2, df4.SECONDS);
    }

    public bca(xh3 xh3Var, vwa vwaVar, d33 d33Var, aaa aaaVar) {
        this.a = xh3Var;
        this.b = vwaVar;
        this.c = d33Var;
        this.d = aaaVar;
    }

    public static void q(bca bcaVar, kda kdaVar, String str, String str2, gda gdaVar, dda ddaVar, dda ddaVar2, ma5 ma5Var, int i) {
        if ((i & 16) != 0) {
            ddaVar = null;
        }
        if ((i & 32) != 0) {
            ddaVar2 = null;
        }
        bcaVar.getClass();
        gdaVar.getClass();
        bcaVar.k.put(kdaVar, new tba(str, str2, gdaVar, ddaVar, ddaVar2, ma5Var));
    }

    public final void a(int i) {
        vba vbaVar = (vba) this.h.remove(Integer.valueOf(i));
        if (vbaVar == null) {
            return;
        }
        ov2.C(this.i, new li2(i, 5));
        this.b.l(vbaVar.b);
        e(kv2.m(vbaVar.a));
    }

    public final void b(int i, Function1 function1) {
        vba vbaVar = (vba) this.h.get(Integer.valueOf(i));
        if (vbaVar == null) {
            return;
        }
        String str = vbaVar.a;
        int iT = this.b.t();
        this.i.add(new ica(str, i, iT, function1));
        c(iT, function1, str);
    }

    public final void c(int i, Function1 function1, String str) {
        bb5 bb5Var;
        LinkedHashMap linkedHashMap = this.e;
        for (Map.Entry entry : jv2.v0(linkedHashMap.entrySet())) {
            String str2 = (String) entry.getKey();
            sba sbaVar = (sba) entry.getValue();
            if (sbaVar.b.equals(str)) {
                Object obj = sbaVar.a;
                b bVar = obj instanceof b ? (b) obj : null;
                if (bVar != null) {
                    b bVar2 = (b) function1.invoke(bVar);
                    if (!rg6.d(bVar2, bVar)) {
                        linkedHashMap.put(str2, new sba(sbaVar.c, i, sbaVar.e, bVar2, str));
                    }
                }
            }
        }
        for (tba tbaVar : this.k.values()) {
            if (tbaVar.a.equals(str) && !tbaVar.c.f && (bb5Var = tbaVar.d) != null) {
                bb5Var.invoke(Integer.valueOf(i), function1);
            }
        }
    }

    public final int d(String str) {
        List listM = kv2.m(str);
        Iterator it = listM.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            vwa vwaVar = this.b;
            if (!zHasNext) {
                int i = vwaVar.c(listM).b;
                this.h.put(Integer.valueOf(i), new vba(new zw9(i, listM), str));
                return i;
            }
            String str2 = (String) it.next();
            LinkedHashMap linkedHashMap = vwaVar.g;
            Integer num = (Integer) linkedHashMap.get(str2);
            linkedHashMap.put(str2, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
    }

    public final void e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ov2.D(this.e.values(), new ie6((String) it.next(), 13));
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            clb clbVar = h((String) it2.next()).a;
            clbVar.k(null, Integer.valueOf(((Number) clbVar.getValue()).intValue() + 1));
        }
        n(new t11(list, 4));
    }

    public final void f(int i) {
        vba vbaVar = (vba) this.h.remove(Integer.valueOf(i));
        if (vbaVar == null) {
            return;
        }
        zw9 zw9Var = vbaVar.b;
        this.b.l(zw9Var);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ica icaVar = (ica) obj;
            if (icaVar.b == i) {
                icaVar.e = (Integer) zw9Var.c;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (((ica) obj2).e != null) {
                arrayList2.add(obj2);
            }
        }
        List listM0 = jv2.m0(arrayList2, new qx7(10));
        arrayList.removeAll(jv2.n0(listM0, Math.max(0, listM0.size() - 64)));
    }

    public final lr8 g(String str) {
        Object objCast;
        sba sbaVar = (sba) this.e.get(str);
        if (sbaVar == null || (objCast = b.class.cast(sbaVar.a)) == null) {
            return null;
        }
        int i = this.f + 1;
        this.f = i;
        sbaVar.e = i;
        return new lr8(objCast, Integer.valueOf(sbaVar.d));
    }

    public final dca h(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = this.g;
        Object dcaVar = linkedHashMap.get(str);
        if (dcaVar == null) {
            dcaVar = new dca();
            linkedHashMap.put(str, dcaVar);
        }
        return (dca) dcaVar;
    }

    public final boolean i(int i) {
        Collection<sba> collectionValues = this.e.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        for (sba sbaVar : collectionValues) {
            if (sbaVar.b.equals("activity") && sbaVar.c > i) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, int i, Function1 function1, kf3 kf3Var) {
        xba xbaVar;
        lda ldaVar;
        if (kf3Var instanceof xba) {
            xbaVar = (xba) kf3Var;
            int i2 = xbaVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xbaVar.d = i2 - Integer.MIN_VALUE;
            } else {
                xbaVar = new xba(this, kf3Var);
            }
        } else {
            xbaVar = new xba(this, kf3Var);
        }
        Object obj = xbaVar.b;
        int i3 = xbaVar.d;
        jf3 jf3Var = null;
        if (i3 == 0) {
            mwc.g(obj);
            lda ldaVar2 = new lda(str, i);
            ei3 ei3Var = new ei3(function1, jf3Var, 2);
            xbaVar.a = ldaVar2;
            xbaVar.d = 1;
            Object objG = wye.g(ldaVar2, ei3Var, xbaVar);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
            obj = objG;
            ldaVar = ldaVar2;
        } else {
            if (i3 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ldaVar = xbaVar.a;
            mwc.g(obj);
        }
        Integer num = ldaVar.d;
        return new hca(obj, num != null ? num.intValue() : this.b.t());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(gca gcaVar, fs1 fs1Var, kf3 kf3Var) {
        yba ybaVar;
        lda ldaVar;
        if (kf3Var instanceof yba) {
            ybaVar = (yba) kf3Var;
            int i = ybaVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ybaVar.e = i - Integer.MIN_VALUE;
            } else {
                ybaVar = new yba(this, kf3Var);
            }
        } else {
            ybaVar = new yba(this, kf3Var);
        }
        Object obj = ybaVar.c;
        int i2 = ybaVar.e;
        if (i2 == 0) {
            mwc.g(obj);
            lda ldaVar2 = (lda) ybaVar.getContext().get(lda.e);
            vwa vwaVar = this.b;
            int i3 = ldaVar2 != null ? ldaVar2.c : vwaVar.p;
            ybaVar.a = gcaVar;
            ybaVar.b = ldaVar2;
            ybaVar.e = 1;
            Object objM = vwaVar.m(gcaVar, i3, fs1Var, ybaVar);
            zh3 zh3Var = zh3.a;
            if (objM == zh3Var) {
                return zh3Var;
            }
            obj = objM;
            ldaVar = ldaVar2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ldaVar = ybaVar.b;
            gcaVar = ybaVar.a;
            mwc.g(obj);
        }
        yva yvaVar = (yva) obj;
        if (ldaVar != null) {
            int i4 = yvaVar.b;
            String str = gcaVar.a;
            str.getClass();
            if (str.equals(ldaVar.b)) {
                Integer num = ldaVar.d;
                ldaVar.d = Integer.valueOf(Math.min(num != null ? num.intValue() : i4, i4));
            }
        }
        return yvaVar.a;
    }

    public final void l(Function1 function1) {
        bb5 bb5Var;
        int iT = this.b.t();
        c(iT, function1, "phone_call");
        for (tba tbaVar : this.k.values()) {
            if (tbaVar.a.equals("phone_call") && !tbaVar.c.f && (bb5Var = tbaVar.e) != null) {
                bb5Var.invoke(Integer.valueOf(iT), function1);
            }
        }
    }

    public final lr8 m(String str, String str2, Object obj, int i) {
        lr8 lr8Var;
        Integer num;
        obj.getClass();
        b bVar = obj instanceof b ? (b) obj : null;
        int i2 = 0;
        if (bVar == null) {
            lr8Var = new lr8(obj, Integer.valueOf(i));
        } else {
            ArrayList arrayList = this.i;
            int size = arrayList.size();
            int iMax = i;
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                ica icaVar = (ica) obj2;
                if (icaVar.a.equals(str2) && ((num = icaVar.e) == null || i <= num.intValue())) {
                    b bVar2 = (b) icaVar.d.invoke(bVar);
                    if (!rg6.d(bVar2, bVar)) {
                        iMax = Math.max(iMax, icaVar.c);
                        bVar = bVar2;
                    }
                }
            }
            ArrayList arrayList2 = this.j;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList2.get(i4);
                i4++;
                uba ubaVar = (uba) obj3;
                ubaVar.getClass();
                if ("phone_call".equals(str2)) {
                    bVar = (b) ubaVar.a.invoke(bVar);
                }
            }
            lr8Var = new lr8(bVar, Integer.valueOf(iMax));
        }
        LinkedHashMap linkedHashMap = this.e;
        sba sbaVar = (sba) linkedHashMap.get(str);
        if (i > this.b.d(str2) && (sbaVar == null || sbaVar.c <= i)) {
            this.f++;
            linkedHashMap.put(str, new sba(i, ((Number) lr8Var.b).intValue(), this.f, lr8Var.a, str2));
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.n;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList4.get(i5);
                i5++;
                wba wbaVar = (wba) obj4;
                wbaVar.getClass();
                if ("activity".equals(str2) && i > wbaVar.a) {
                    arrayList3.add(obj4);
                }
            }
            ov2.C(arrayList4, new ra2(str2, i, 5));
            int size4 = arrayList3.size();
            while (i2 < size4) {
                Object obj5 = arrayList3.get(i2);
                i2++;
                ((wba) obj5).b.S(Boolean.TRUE);
            }
            r();
        }
        return lr8Var;
    }

    public final void n(Function1 function1) {
        dm6 dm6Var;
        LinkedHashMap linkedHashMap = this.k;
        for (lr8 lr8Var : jq7.n(linkedHashMap)) {
            Object obj = lr8Var.a;
            tba tbaVar = (tba) lr8Var.b;
            if (tbaVar.c.f) {
                linkedHashMap.remove(obj);
            } else if (((Boolean) function1.invoke(tbaVar.a)).booleanValue() && (dm6Var = (dm6) tbaVar.f.invoke()) != null) {
                long j = this.m + 1;
                this.m = j;
                bca bcaVar = this;
                ekb ekbVarE = wye.e(bcaVar.a, null, bi3.b, new mf0(dm6Var, bcaVar, j, (jf3) null, 6), 1);
                bcaVar.l.put(Long.valueOf(j), ekbVarE);
                ekbVarE.start();
                this = bcaVar;
            }
        }
    }

    public final void o(int i, Function1 function1) {
        ov2.C(this.i, new li2(i, 4));
        vba vbaVar = (vba) this.h.remove(Integer.valueOf(i));
        vwa vwaVar = this.b;
        if (vbaVar != null) {
            vwaVar.l(vbaVar.b);
        }
        c(vwaVar.t(), function1, "explore-sections");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(List list, kf3 kf3Var) {
        zba zbaVar;
        if (kf3Var instanceof zba) {
            zbaVar = (zba) kf3Var;
            int i = zbaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zbaVar.c = i - Integer.MIN_VALUE;
            } else {
                zbaVar = new zba(this, kf3Var);
            }
        } else {
            zbaVar = new zba(this, kf3Var);
        }
        Object obj = zbaVar.a;
        int i2 = zbaVar.c;
        iic iicVar = iic.a;
        int i3 = 1;
        jf3 jf3Var = null;
        if (i2 != 0) {
            if (i2 == 1) {
                mwc.g(obj);
                return iicVar;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        ArrayList arrayListE0 = jv2.e0(jv2.v0(this.l.values()), list);
        if (!arrayListE0.isEmpty()) {
            wx9 wx9Var = new wx9(arrayListE0, jf3Var, i3);
            zbaVar.c = 1;
            Object objG = sbf.g(zmf.h(o), wx9Var, zbaVar);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        }
        return iicVar;
    }

    public final void r() {
        LinkedHashMap linkedHashMap = this.e;
        if (linkedHashMap.size() <= 64) {
            return;
        }
        Collection collectionValues = this.k.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((tba) obj).c.f) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((tba) obj2).b);
        }
        Set setA0 = jv2.A0(arrayList2);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!setA0.contains(entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = jv2.m0(linkedHashMap2.entrySet(), new qx7(11)).iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            if (linkedHashMap.size() <= 64) {
                return;
            } else {
                linkedHashMap.remove(str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(int i, Function1 function1, kf3 kf3Var) {
        aca acaVar;
        if (kf3Var instanceof aca) {
            acaVar = (aca) kf3Var;
            int i2 = acaVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                acaVar.d = i2 - Integer.MIN_VALUE;
            } else {
                acaVar = new aca(this, kf3Var);
            }
        } else {
            acaVar = new aca(this, kf3Var);
        }
        Object objInvoke = acaVar.b;
        int i3 = acaVar.d;
        try {
            if (i3 == 0) {
                mwc.g(objInvoke);
                acaVar.a = i;
                acaVar.d = 1;
                objInvoke = function1.invoke(acaVar);
                Object obj = zh3.a;
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = acaVar.a;
                mwc.g(objInvoke);
            }
            xze.o(acaVar.getContext());
            return objInvoke;
        } catch (Exception e) {
            a(i);
            throw e;
        }
    }
}
