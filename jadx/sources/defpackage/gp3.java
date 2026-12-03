package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gp3 {
    public static final h41 b = new h41(1);
    public final HashMap a;

    public gp3(int i) {
        switch (i) {
            case 1:
                this.a = new HashMap();
                new HashMap();
                break;
            case 2:
                this.a = new HashMap();
                break;
            default:
                this.a = new HashMap();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
    public b a(b bVar) {
        String strE;
        ty8 ty8Var;
        List listB;
        String str;
        String str2;
        Map mapSingletonMap;
        oy8 oy8Var;
        String strE2;
        String strE3;
        Boolean boolF;
        c cVar = bVar instanceof c ? (c) bVar : null;
        if (cVar != null) {
            jp6.Companion.getClass();
            jp6 jp6VarA = ep6.a(bVar);
            jp6 jp6VarH = jp6VarA.h("call_id");
            if (jp6VarH != null && (strE = jp6VarH.e()) != null && (ty8Var = (ty8) this.a.get(strE)) != null) {
                jp6 jp6VarH2 = jp6VarA.h("live");
                int i = 0;
                boolean zBooleanValue = (jp6VarH2 == null || (boolF = jp6VarH2.f()) == null) ? false : boolF.booleanValue();
                jp6 jp6VarH3 = jp6VarA.h("lines");
                if (jp6VarH3 == null || (listB = jp6VarH3.b()) == null) {
                    listB = bn4.a;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = listB.iterator();
                while (true) {
                    str = "text";
                    str2 = "me";
                    if (!it.hasNext()) {
                        break;
                    }
                    jp6 jp6Var = (jp6) it.next();
                    jp6 jp6VarH4 = jp6Var.h("overlay");
                    if (jp6VarH4 != null ? rg6.d(jp6VarH4.f(), Boolean.TRUE) : false) {
                        oy8Var = null;
                    } else {
                        jp6 jp6VarH5 = jp6Var.h("live");
                        if (jp6VarH5 != null ? rg6.d(jp6VarH5.f(), Boolean.TRUE) : false) {
                            oy8Var = null;
                        } else {
                            jp6 jp6VarH6 = jp6Var.h("speaker");
                            boolean zD = rg6.d(jp6VarH6 != null ? jp6VarH6.e() : null, "me");
                            jp6 jp6VarH7 = jp6Var.h("text");
                            String str3 = "";
                            if (jp6VarH7 == null || (strE2 = jp6VarH7.e()) == null) {
                                strE2 = "";
                            }
                            jp6 jp6VarH8 = jp6Var.h("keys");
                            if (jp6VarH8 != null && (strE3 = jp6VarH8.e()) != null) {
                                str3 = strE3;
                            }
                            oy8Var = new oy8(zD, strE2, str3);
                        }
                    }
                    if (oy8Var != null) {
                        arrayList.add(oy8Var);
                    }
                }
                ArrayList arrayListA = ty8Var.a(arrayList, zBooleanValue);
                ArrayList arrayList2 = new ArrayList(kv2.d(arrayListA, 10));
                int size = arrayListA.size();
                while (i < size) {
                    Object obj = arrayListA.get(i);
                    int i2 = i + 1;
                    qy8 qy8Var = (qy8) obj;
                    qc2 qc2Var = qy8Var.a;
                    String str4 = qc2Var.d;
                    ArrayList arrayList3 = arrayListA;
                    int i3 = size;
                    String str5 = str;
                    String str6 = str2;
                    LinkedHashMap linkedHashMapF = jq7.f(new lr8("id", tn6.c(qc2Var.a)), new lr8("speaker", tn6.c(qc2Var.b ? str2 : "them")), new lr8(str, tn6.c(qc2Var.c)), new lr8("joins_previous", tn6.a(Boolean.valueOf(qc2Var.e))), new lr8("joins_next", tn6.a(Boolean.valueOf(qc2Var.f))));
                    if (str4.length() > 0) {
                        linkedHashMapF.put("keys", tn6.c(str4));
                    }
                    Integer num = qy8Var.c;
                    if (num != null) {
                        linkedHashMapF.put("line_id", tn6.c(String.valueOf(num.intValue())));
                    }
                    int iOrdinal = qy8Var.b.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            linkedHashMapF.put("overlay", tn6.a(Boolean.TRUE));
                        } else {
                            if (iOrdinal != 2) {
                                x21.d();
                                return null;
                            }
                            linkedHashMapF.put("live", tn6.a(Boolean.TRUE));
                        }
                    }
                    arrayList2.add(new c(linkedHashMapF));
                    arrayListA = arrayList3;
                    size = i3;
                    i = i2;
                    str = str5;
                    str2 = str6;
                }
                a aVar = new a(arrayList2);
                if (cVar.isEmpty()) {
                    mapSingletonMap = Collections.singletonMap("lines", aVar);
                    mapSingletonMap.getClass();
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(cVar);
                    linkedHashMap.put("lines", aVar);
                    mapSingletonMap = linkedHashMap;
                }
                return new c(mapSingletonMap);
            }
        }
        return bVar;
    }

    public List b(String str, boolean z, List list) {
        str.getClass();
        ty8 ty8Var = (ty8) this.a.get(str);
        if (ty8Var == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(kv2.d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qc2 qc2Var = (qc2) it.next();
            arrayList.add(new oy8(qc2Var.b, qc2Var.c, qc2Var.d));
        }
        ArrayList arrayListA = ty8Var.a(arrayList, z);
        ArrayList arrayList2 = new ArrayList(kv2.d(arrayListA, 10));
        int size = arrayListA.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListA.get(i);
            i++;
            arrayList2.add(((qy8) obj).a);
        }
        return arrayList2;
    }
}
