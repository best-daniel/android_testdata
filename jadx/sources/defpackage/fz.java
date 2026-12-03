package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fz implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Set b;

    public /* synthetic */ fz(int i, Set set) {
        this.a = i;
        this.b = set;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02e9  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        bn4 bn4Var;
        bn4 bn4Var2;
        List<au1> list;
        jp6 jp6Var;
        List<jp6> listB;
        Map map;
        jp6 jp6Var2;
        List<jp6> listB2;
        Map map2;
        jp6 jp6Var3;
        String strE;
        Map mapSingletonMap;
        int i = this.a;
        bn4 bn4Var3 = bn4.a;
        boolean z = true;
        int i2 = 0;
        Set set = this.b;
        switch (i) {
            case 0:
                ega egaVar = (ega) obj;
                egaVar.getClass();
                if (egaVar instanceof pea) {
                    String str = ((pea) egaVar).b;
                    if (str.length() <= 0 || set.contains(str)) {
                        z = false;
                    }
                } else if (egaVar instanceof pfa) {
                    String str2 = ((pfa) egaVar).b;
                    if (str2.length() <= 0 || set.contains(str2)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                bl3 bl3Var = (bl3) obj;
                bl3Var.getClass();
                ArrayList arrayList = new ArrayList();
                while (bl3Var.a.p0()) {
                    arrayList.add(vb2.e(bl3Var).e);
                }
                set.getClass();
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                bn4 bn4Var4 = bn4Var3;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    yo2 yo2Var = (yo2) obj2;
                    yo2Var.getClass();
                    w02 w02VarH = g7f.h(yo2Var, set);
                    if (w02VarH == null) {
                        bn4 bn4Var5 = bn4Var4;
                        bn4Var2 = bn4Var5;
                        list = bn4Var5;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayListF0 = jv2.f0(u02.b(w02VarH), new qu1(w02VarH.a, w02VarH.k, w02VarH.l, w02VarH.m, 16));
                        int size2 = arrayListF0.size();
                        int i4 = i2;
                        while (i4 < size2) {
                            bn4Var = bn4Var4;
                            Object obj3 = arrayListF0.get(i4);
                            i4++;
                            qu1 qu1Var = (qu1) obj3;
                            Iterator it = qu1Var.b.iterator();
                            bn4 bn4Var6 = bn4Var;
                            while (it.hasNext()) {
                                arrayList3.add(new au1(zt1.a, (uc2) it.next(), null, w02VarH.d, w02VarH.a, w02VarH.i, 4));
                                arrayList2 = arrayList2;
                                bn4Var6 = bn4Var6;
                            }
                            bn4 bn4Var7 = bn4Var6;
                            ArrayList arrayList4 = arrayList2;
                            Iterator it2 = qu1Var.c.iterator();
                            while (it2.hasNext()) {
                                uc2 uc2Var = (uc2) it2.next();
                                ArrayList arrayList5 = arrayList;
                                Iterator it3 = it2;
                                arrayList3.add(new au1(uc2Var.i != null ? zt1.b : zt1.c, uc2Var, null, w02VarH.d, w02VarH.a, w02VarH.i, 4));
                                arrayList = arrayList5;
                                it2 = it3;
                            }
                            ArrayList arrayList6 = arrayList;
                            Iterator it4 = qu1Var.d.iterator();
                            while (it4.hasNext()) {
                                arrayList3.add(new au1(zt1.d, null, (gc2) it4.next(), w02VarH.d, w02VarH.a, w02VarH.i, 2));
                            }
                            arrayList2 = arrayList4;
                            arrayList = arrayList6;
                            bn4Var = bn4Var7;
                        }
                        bn4Var = bn4Var4;
                        bn4Var2 = bn4Var;
                        list = arrayList3;
                    }
                    ArrayList arrayList7 = arrayList;
                    ArrayList arrayList8 = arrayList2;
                    for (au1 au1Var : list) {
                        if (hashSet.add(au1Var.a())) {
                            arrayList8.add(au1Var);
                        }
                    }
                    i2 = 0;
                    arrayList2 = arrayList8;
                    arrayList = arrayList7;
                    bn4Var4 = bn4Var2;
                }
                return arrayList2;
            case 2:
                i92 i92Var = (i92) obj;
                i92Var.getClass();
                return g7f.f(i92Var, bn4Var3, null, null, set);
            case 3:
                b bVar = (b) obj;
                bVar.getClass();
                tm6 tm6Var = tfb.a0;
                jp6.Companion.getClass();
                jp6 jp6VarA = ep6.a(bVar);
                tm6Var.getClass();
                Map mapD = jp6VarA.d();
                if (mapD != null && (jp6Var = (jp6) mapD.get("sections")) != null && (listB = jp6Var.b()) != null) {
                    ArrayList arrayList9 = new ArrayList(kv2.d(listB, 10));
                    for (jp6 hp6Var : listB) {
                        Map mapD2 = hp6Var.d();
                        if (mapD2 != null && (jp6Var2 = (jp6) mapD2.get("items")) != null && (listB2 = jp6Var2.b()) != null) {
                            ArrayList arrayList10 = new ArrayList(kv2.d(listB2, 10));
                            for (jp6 hp6Var2 : listB2) {
                                Map mapD3 = hp6Var2.d();
                                if (mapD3 != null && (jp6Var3 = (jp6) mapD3.get("id")) != null && (strE = jp6Var3.e()) != null && set.contains(strE)) {
                                    dp6 dp6Var = new dp6(false);
                                    if (mapD3.isEmpty()) {
                                        mapSingletonMap = Collections.singletonMap("unread", dp6Var);
                                        mapSingletonMap.getClass();
                                    } else {
                                        LinkedHashMap linkedHashMap = new LinkedHashMap(mapD3);
                                        linkedHashMap.put("unread", dp6Var);
                                        mapSingletonMap = linkedHashMap;
                                    }
                                    hp6Var2 = new hp6(mapSingletonMap);
                                }
                                arrayList10.add(hp6Var2);
                            }
                            cp6 cp6Var = new cp6(arrayList10);
                            if (mapD2.isEmpty()) {
                                Map mapSingletonMap2 = Collections.singletonMap("items", cp6Var);
                                mapSingletonMap2.getClass();
                                map2 = mapSingletonMap2;
                            } else {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapD2);
                                linkedHashMap2.put("items", cp6Var);
                                map2 = linkedHashMap2;
                            }
                            hp6Var = new hp6(map2);
                        }
                        arrayList9.add(hp6Var);
                    }
                    cp6 cp6Var2 = new cp6(arrayList9);
                    if (mapD.isEmpty()) {
                        Map mapSingletonMap3 = Collections.singletonMap("sections", cp6Var2);
                        mapSingletonMap3.getClass();
                        map = mapSingletonMap3;
                    } else {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap(mapD);
                        linkedHashMap3.put("sections", cp6Var2);
                        map = linkedHashMap3;
                    }
                    jp6VarA = new hp6(map);
                }
                return jp6VarA.g();
            case 4:
                return Boolean.valueOf(set.contains(((lh7) obj).a));
            case 5:
                return Boolean.valueOf(set.contains(((fha) obj).a));
            case 6:
                fha fhaVar = (fha) obj;
                fhaVar.getClass();
                return Boolean.valueOf((set.contains(fhaVar.a) || fhaVar.b == qea.b) ? false : true);
            default:
                a2b a2bVar = (a2b) obj;
                a2bVar.getClass();
                return Boolean.valueOf(set.contains(a2bVar));
        }
    }
}
