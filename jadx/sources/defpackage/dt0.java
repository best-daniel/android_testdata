package defpackage;

import io.jsonwebtoken.JwtParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dt0 implements av4 {
    public final Map a;
    public final ose b;
    public final n08 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final cg7 g;
    public final Map h;
    public final LinkedHashMap i;
    public kda j;
    public b k;
    public Function1 l;
    public ma5 m;
    public Map n;
    public final v7 o;
    public final cg7 p;
    public boolean q;
    public final LinkedHashMap r;
    public LinkedHashMap s;
    public final LinkedHashSet t;
    public th2 u;
    public re0 v;
    public LinkedHashMap w;

    public dt0(Map map, Map map2, Map map3, n08 n08Var, boolean z, boolean z2, boolean z3, boolean z4, xh3 xh3Var) {
        map2.getClass();
        map3.getClass();
        xh3Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kq7.d(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), new cg7((b) entry.getValue()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kq7.d(map2.size()));
        for (Map.Entry entry2 : map2.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), new cg7((b) entry2.getValue()));
        }
        c96 c96Var = new c96(linkedHashMap, linkedHashMap2);
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        for (Map.Entry entry3 : map3.entrySet()) {
            String str = (String) entry3.getKey();
            ag6 ag6Var = (ag6) entry3.getValue();
            List listX = sob.X(str, new char[]{JwtParser.SEPARATOR_CHAR}, 6);
            ct0 ct0Var = new ct0(str, ag6Var);
            if (listX.size() == 2) {
                Object obj = listX.get(0);
                Object map6 = map4.get(obj);
                if (map6 == null) {
                    map6 = new HashMap();
                    map4.put(obj, map6);
                }
                ((Map) map6).put(listX.get(1), ct0Var);
            } else if (listX.size() == 3 && rg6.d(listX.get(0), "widget")) {
                Object obj2 = listX.get(1);
                Object map7 = map5.get(obj2);
                if (map7 == null) {
                    map7 = new HashMap();
                    map5.put(obj2, map7);
                }
                ((Map) map7).put(listX.get(2), ct0Var);
            }
        }
        this(c96Var, map3, new ose(map4, map5, 1), n08Var, z, z2, z3, new cg7(tn6.a(Boolean.valueOf(z4))), xh3Var);
    }

    @Override // defpackage.av4
    public final b a(ArrayList arrayList) {
        return g(arrayList, true);
    }

    public final void b(Set set) {
        set.getClass();
        if (this.s != null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.r.entrySet()) {
            if (!set.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.s = linkedHashMap;
    }

    public final boolean c() {
        kda kdaVar = this.j;
        if (kdaVar == null || this.k == null) {
            return false;
        }
        return ((jda) kdaVar.c.getValue()).b();
    }

    public final boolean d() {
        Boolean boolH = frf.h(this.p.a());
        if (boolH != null) {
            return boolH.booleanValue();
        }
        return true;
    }

    public final cg7 e(String str) {
        cg7 cg7Var = (cg7) this.h.get(str);
        if (cg7Var == null) {
            return null;
        }
        z86 z86Var = cg7Var.c;
        if (z86Var != null) {
            ((obb) ((q58) z86Var.a)).k();
        }
        return cg7Var;
    }

    public final b f(String str) {
        List listY = sob.Y(str, new String[]{"."}, 6);
        ArrayList arrayList = new ArrayList(kv2.d(listY, 10));
        Iterator it = listY.iterator();
        while (it.hasNext()) {
            arrayList.add(new hv8((String) it.next()));
        }
        return g(arrayList, true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final b g(ArrayList arrayList, boolean z) {
        String str;
        ct0 ct0Var;
        cg7 cg7Var;
        ct0 ct0Var2;
        b bVar;
        cg7 cg7Var2;
        b bVarA;
        re0 re0Var;
        Object objP = jv2.P(arrayList);
        b bVar2 = null;
        bVar2 = null;
        hv8 hv8Var = objP instanceof hv8 ? (hv8) objP : null;
        if (hv8Var == null || (str = hv8Var.a) == null) {
            return JsonNull.INSTANCE;
        }
        Object objQ = jv2.Q(1, arrayList);
        hv8 hv8Var2 = objQ instanceof hv8 ? (hv8) objQ : null;
        String str2 = hv8Var2 != null ? hv8Var2.a : null;
        int iHashCode = str.hashCode();
        LinkedHashSet linkedHashSet = this.t;
        ose oseVar = this.b;
        switch (iHashCode) {
            case -1097094790:
                if (str.equals("lookup")) {
                    th2 th2Var = this.u;
                    if (th2Var != null) {
                        th2Var.invoke(str);
                    }
                    if (str2 != null) {
                        pda pdaVar = (pda) this.n.get(str2);
                        if (pdaVar != null) {
                            az2 az2Var = pdaVar.a.b;
                            if (az2Var != null ? bv4.e(bv4.b(az2Var, new nr4(pdaVar.b, (Map) null, 6))) : true) {
                                bVar2 = pdaVar.d;
                            }
                        }
                        if (bVar2 != null) {
                            return bv4.c(arrayList, bVar2, 2);
                        }
                    }
                    return JsonNull.INSTANCE;
                }
                break;
            case -1091287984:
                if (str.equals("overlay")) {
                    Object objQ2 = jv2.Q(2, arrayList);
                    hv8 hv8Var3 = objQ2 instanceof hv8 ? (hv8) objQ2 : null;
                    String str3 = hv8Var3 != null ? hv8Var3.a : null;
                    if (arrayList.size() != 3 || str2 == null || !rg6.d(str3, "presented")) {
                        return JsonNull.INSTANCE;
                    }
                    n08 n08Var = this.c;
                    return tn6.a(Boolean.valueOf(n08Var != null ? n08Var.E(str2) : false));
                }
                break;
            case -995427962:
                if (str.equals("params")) {
                    if (str2 == null || (cg7Var = (cg7) this.i.get(str2)) == null) {
                        return JsonNull.INSTANCE;
                    }
                    b bVarA2 = cg7Var.a();
                    return arrayList.size() == 2 ? bVarA2 : bv4.c(arrayList, bVarA2, 2);
                }
                break;
            case -907689876:
                if (str.equals("screen")) {
                    if (arrayList.size() != 2 || str2 == null) {
                        return JsonNull.INSTANCE;
                    }
                    switch (str2.hashCode()) {
                        case -1719366030:
                            if (str2.equals("data_failed")) {
                                th2 th2Var2 = this.u;
                                if (th2Var2 != null) {
                                    th2Var2.invoke(str);
                                }
                                kda kdaVar = this.j;
                                return tn6.a(Boolean.valueOf(kdaVar != null ? ((jda) kdaVar.c.getValue()).b : false));
                            }
                            break;
                        case -1320047790:
                            if (str2.equals("chat_card_elevated")) {
                                Boolean boolH = frf.h(this.g.a());
                                return tn6.a(Boolean.valueOf(boolH != null ? boolH.booleanValue() : false));
                            }
                            break;
                        case -624421727:
                            if (str2.equals("next_page_failed")) {
                                th2 th2Var3 = this.u;
                                if (th2Var3 != null) {
                                    th2Var3.invoke(str);
                                }
                                kda kdaVar2 = this.j;
                                return tn6.a(Boolean.valueOf(kdaVar2 != null ? ((jda) kdaVar2.c.getValue()).e : false));
                            }
                            break;
                        case 3046160:
                            if (str2.equals("card")) {
                                return tn6.a(Boolean.valueOf(this.d));
                            }
                            break;
                        case 275918704:
                            if (str2.equals("drawer_root")) {
                                return tn6.a(Boolean.valueOf(this.e));
                            }
                            break;
                        case 466743410:
                            if (str2.equals("visible")) {
                                return tn6.a(Boolean.valueOf(d()));
                            }
                            break;
                        case 785848970:
                            if (str2.equals("embedded")) {
                                return tn6.a(Boolean.valueOf(this.f));
                            }
                            break;
                    }
                    linkedHashSet.add("screen.".concat(str2));
                    return JsonNull.INSTANCE;
                }
                break;
            case -788047292:
                if (str.equals("widget")) {
                    Object objQ3 = jv2.Q(2, arrayList);
                    hv8 hv8Var4 = objQ3 instanceof hv8 ? (hv8) objQ3 : null;
                    String str4 = hv8Var4 != null ? hv8Var4.a : null;
                    if (str2 == null || str4 == null) {
                        return JsonNull.INSTANCE;
                    }
                    Map map = (Map) oseVar.c.get(str2);
                    if (map != null && (ct0Var2 = (ct0) map.get(str4)) != null) {
                        b bVarJ = j(str, ct0Var2);
                        return arrayList.size() == 3 ? bVarJ : bv4.c(arrayList, bVarJ, 3);
                    }
                    linkedHashSet.add("widget." + str2 + "." + str4);
                    return JsonNull.INSTANCE;
                }
                break;
            case 3076010:
                if (str.equals("data")) {
                    th2 th2Var4 = this.u;
                    if (th2Var4 != null) {
                        th2Var4.invoke(str);
                    }
                    b bVar3 = this.k;
                    if (z && bVar3 != null && ((Boolean) ((clb) this.o.d).getValue()).booleanValue() && bVar3 != null) {
                        return bv4.c(arrayList, bVar3, 1);
                    }
                    kda kdaVar3 = this.j;
                    return (kdaVar3 == null || (bVar = (b) kdaVar3.g()) == null) ? JsonNull.INSTANCE : bv4.c(arrayList, bVar, 1);
                }
                break;
            case 103145323:
                if (str.equals("local")) {
                    if (str2 == null || (cg7Var2 = (cg7) this.h.get(str2)) == null) {
                        return JsonNull.INSTANCE;
                    }
                    LinkedHashMap linkedHashMap = this.w;
                    if (linkedHashMap == null || (bVarA = (b) linkedHashMap.get("local.".concat(str2))) == null) {
                        bVarA = cg7Var2.a();
                    }
                    snc sncVar = cg7Var2.b;
                    if (sncVar != null && (re0Var = this.v) != null) {
                        re0Var.i("local.".concat(str2), sncVar);
                    }
                    return arrayList.size() == 2 ? bVarA : bv4.c(arrayList, bVarA, 2);
                }
                break;
        }
        if (str2 == null) {
            return JsonNull.INSTANCE;
        }
        Map map2 = (Map) oseVar.b.get(str);
        if (map2 != null && (ct0Var = (ct0) map2.get(str2)) != null) {
            b bVarJ2 = j(str, ct0Var);
            return arrayList.size() == 2 ? bVarJ2 : bv4.c(arrayList, bVarJ2, 2);
        }
        linkedHashSet.add(str + "." + str2);
        return JsonNull.INSTANCE;
    }

    public final void h(String str, b bVar, snc sncVar) {
        str.getClass();
        bVar.getClass();
        cg7 cg7Var = (cg7) this.h.get(str);
        if (cg7Var == null) {
            return;
        }
        cg7Var.c(sncVar, bVar);
    }

    public final b j(String str, ct0 ct0Var) {
        snc sncVar;
        b bVar;
        b bVar2;
        String str2 = ct0Var.a;
        ag6 ag6Var = ct0Var.b;
        LinkedHashMap linkedHashMap = this.s;
        if (linkedHashMap != null && (bVar2 = (b) linkedHashMap.get(str2)) != null) {
            return bVar2;
        }
        th2 th2Var = this.u;
        if (th2Var != null) {
            th2Var.invoke(str);
        }
        LinkedHashMap linkedHashMap2 = this.w;
        if (linkedHashMap2 != null && (bVar = (b) linkedHashMap2.get(str2)) != null) {
            return bVar;
        }
        re0 re0Var = this.v;
        if (re0Var != null) {
            ma5 ma5Var = ag6Var.c;
            if (ma5Var == null || (sncVar = (snc) ma5Var.invoke()) == null) {
                sncVar = (snc) ((Map) re0Var.b).get(str2);
            }
            if (sncVar != null) {
                re0Var.i(str2, sncVar);
            }
        }
        b bVar3 = (b) ag6Var.a.invoke();
        if (this.q) {
            this.r.put(str2, bVar3);
        }
        return bVar3;
    }

    public final void k(Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            b bVar = (b) entry.getValue();
            cg7 cg7Var = (cg7) this.i.get(str);
            if (cg7Var != null) {
                cg7Var.b(bVar);
            }
        }
    }

    public final void l(r28 r28Var) {
        Double d;
        Double d2;
        boolean zC = c();
        double dDoubleValue = (r28Var == null || (d2 = (Double) r28Var.c.get("show_delay")) == null) ? 0.0d : d2.doubleValue();
        double dDoubleValue2 = (r28Var == null || (d = (Double) r28Var.c.get("min_show")) == null) ? 0.0d : d.doubleValue();
        v7 v7Var = this.o;
        ekb ekbVar = (ekb) v7Var.f;
        xh3 xh3Var = (xh3) v7Var.b;
        ma5 ma5Var = (ma5) v7Var.c;
        clb clbVar = (clb) v7Var.d;
        jf3 jf3Var = null;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        v7Var.f = null;
        if (zC) {
            if (((Boolean) clbVar.getValue()).booleanValue()) {
                return;
            }
            if (dDoubleValue > 0.0d) {
                v7Var.f = wye.e(xh3Var, null, null, new b9b(dDoubleValue, v7Var, jf3Var, 0), 3);
                return;
            } else {
                clbVar.k(null, Boolean.TRUE);
                v7Var.e = (Long) ma5Var.invoke();
                return;
            }
        }
        if (((Boolean) clbVar.getValue()).booleanValue()) {
            Long l = (Long) v7Var.e;
            double dLongValue = dDoubleValue2 - (l != null ? (((Number) ma5Var.invoke()).longValue() - l.longValue()) / 1.0E9d : dDoubleValue2);
            if (dLongValue <= 0.0d) {
                clbVar.k(null, Boolean.FALSE);
            } else {
                v7Var.f = wye.e(xh3Var, null, null, new b9b(dLongValue, v7Var, jf3Var, 1), 3);
            }
        }
    }

    public /* synthetic */ dt0(Map map, Map map2, Map map3, n08 n08Var, xh3 xh3Var, int i) {
        this(map, map2, map3, (i & 8) != 0 ? null : n08Var, false, false, false, false, xh3Var);
    }

    public dt0(c96 c96Var, Map map, ose oseVar, n08 n08Var, boolean z, boolean z2, boolean z3, cg7 cg7Var, xh3 xh3Var) {
        this.a = map;
        this.b = oseVar;
        this.c = n08Var;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = cg7Var;
        this.h = (Map) c96Var.b;
        this.i = (LinkedHashMap) c96Var.c;
        this.n = cn4.a;
        this.o = new v7(26, xh3Var);
        this.p = new cg7(tn6.a(Boolean.TRUE));
        this.r = new LinkedHashMap();
        this.t = new LinkedHashSet();
    }
}
