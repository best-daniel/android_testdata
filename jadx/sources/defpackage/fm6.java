package defpackage;

import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import com.pickle.client.app.auth.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fm6 extends ob5 implements Function1 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fm6(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.a = i3;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:148:0x0313  */
    /* JADX WARN: Code duplicated, block: B:156:0x0322  */
    /* JADX WARN: Code duplicated, block: B:158:0x032c  */
    /* JADX WARN: Code duplicated, block: B:159:0x032e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0337  */
    /* JADX WARN: Code duplicated, block: B:163:0x0339  */
    /* JADX WARN: Code duplicated, block: B:166:0x0344  */
    /* JADX WARN: Code duplicated, block: B:167:0x0347  */
    /* JADX WARN: Code duplicated, block: B:173:0x0353  */
    /* JADX WARN: Code duplicated, block: B:176:0x035e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0361  */
    /* JADX WARN: Code duplicated, block: B:183:0x036d  */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:261:0x0522  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c8  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iNextIndex;
        Integer numValueOf;
        boolean zContains;
        Object value;
        kha khaVar;
        char c;
        Object next;
        hs6 hs6Var;
        is6 is6Var;
        String strE;
        String str;
        String strE2;
        String str2;
        Object obj2;
        c cVar;
        String str3;
        Object obj3;
        c cVar2;
        String str4;
        String strE3;
        String strE4;
        String str5;
        String strA;
        Object value2;
        js6 js6Var;
        String strA2;
        Object value3;
        bx2 bx2Var;
        tq6 tq6VarC;
        Integer numValueOf2;
        char c2 = 1;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                ((gm6) this.receiver).m((Throwable) obj);
                return iic.a;
            case 1:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                return ((j) this.receiver).f(bArr);
            case 2:
                ((t58) this.receiver).j((String) obj);
                return iic.a;
            case 3:
                ((t58) this.receiver).j((String) obj);
                return iic.a;
            case 4:
                List<og1> list = (List) obj;
                list.getClass();
                ((uf9) this.receiver).getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    if (((og1) obj4) instanceof zs9) {
                        arrayList.add(obj4);
                    }
                }
                list.removeAll(arrayList);
                Iterator it = jv2.i0(arrayList).iterator();
                while (it.hasNext()) {
                    list.add(0, (og1) it.next());
                }
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                    } else if (((og1) listIterator.previous()) instanceof at9) {
                        iNextIndex = listIterator.nextIndex();
                    }
                }
                if (iNextIndex > 0) {
                    Object obj5 = list.get(iNextIndex);
                    obj5.getClass();
                    at9 at9Var = (at9) obj5;
                    for (int i2 = 0; i2 < iNextIndex; i2++) {
                        og1 og1Var = (og1) list.remove(0);
                        i13 i13Var = og1Var instanceof bt9 ? ((bt9) og1Var).b : og1Var instanceof at9 ? ((at9) og1Var).a : null;
                        if (i13Var != null) {
                            at9Var.a.invokeOnCompletion(new s9(c2 == true ? 1 : 0, i13Var));
                        }
                        if (og1Var instanceof ot9) {
                            ((ot9) og1Var).a.a(null);
                        }
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i3 = 0;
                for (og1 og1Var2 : list) {
                    int i4 = i3 + 1;
                    if (og1Var2 instanceof ot9) {
                        ot9 ot9Var = (ot9) og1Var2;
                        String str6 = ot9Var.a.a;
                        Set setA0 = jv2.A0(jv2.f0(ot9Var.b, new te1(str6)));
                        int size = list.size();
                        int i5 = i4;
                        while (true) {
                            if (i5 < size) {
                                og1 og1Var3 = (og1) list.get(i5);
                                if (og1Var3 instanceof bt9) {
                                    zContains = setA0.contains(new te1(((bt9) og1Var3).a));
                                } else if (og1Var3 instanceof ot9) {
                                    ot9 ot9Var2 = (ot9) og1Var3;
                                    String str7 = ot9Var2.a.a;
                                    Set setA1 = jv2.A0(jv2.f0(ot9Var2.b, new te1(str7)));
                                    if (rg6.d(str6, str7) || !setA0.equals(setA1)) {
                                        zContains = true;
                                    } else {
                                        zContains = false;
                                    }
                                } else {
                                    zContains = false;
                                }
                                if (zContains) {
                                    numValueOf = Integer.valueOf(i5);
                                } else {
                                    i5++;
                                }
                            } else {
                                numValueOf = null;
                            }
                        }
                    } else if (og1Var2 instanceof bt9) {
                        int size2 = list.size();
                        int i6 = i4;
                        while (true) {
                            if (i6 < size2) {
                                og1 og1Var4 = (og1) list.get(i6);
                                if ((og1Var4 instanceof bt9) && rg6.d(((bt9) og1Var4).a, ((bt9) og1Var2).a)) {
                                    numValueOf = Integer.valueOf(i6);
                                } else {
                                    i6++;
                                }
                            } else {
                                numValueOf = null;
                            }
                        }
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        og1 og1Var5 = (og1) list.get(numValueOf.intValue());
                        Log.d("CXCP", og1Var2 + " is pruned by " + og1Var5);
                        linkedHashSet.add(Integer.valueOf(i3));
                        if ((og1Var2 instanceof bt9) && (og1Var5 instanceof bt9)) {
                            ((bt9) og1Var5).b.invokeOnCompletion(new c08((bt9) og1Var2, 18));
                        }
                    }
                    i3 = i4;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = jv2.l0(linkedHashSet).iterator();
                while (it2.hasNext()) {
                    arrayList2.add(list.remove(((Number) it2.next()).intValue() - arrayList2.size()));
                }
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj6 = arrayList2.get(i);
                    i++;
                    og1 og1Var6 = (og1) obj6;
                    if (og1Var6 instanceof ot9) {
                        ((ot9) og1Var6).a.a(null);
                    }
                }
                return iic.a;
            case 5:
                ph6 ph6Var = (ph6) obj;
                ph6Var.getClass();
                lha lhaVar = (lha) this.receiver;
                lhaVar.getClass();
                Map map = ((kha) lhaVar.d.a.getValue()).p;
                String str8 = ph6Var.a;
                if (rg6.d(map.get(str8), ph6Var)) {
                    clb clbVar = lhaVar.c;
                    do {
                        value = clbVar.getValue();
                        khaVar = (kha) value;
                    } while (!clbVar.a(value, kha.a(khaVar, null, null, null, null, false, null, null, false, 0.0d, 0.0d, null, false, null, null, false, jq7.h(str8, khaVar.p), 32767)));
                }
                return iic.a;
            case 6:
                Map mapSingletonMap = (Map) obj;
                mapSingletonMap.getClass();
                apa apaVar = (apa) this.receiver;
                apaVar.getClass();
                Object obj7 = mapSingletonMap.get("runtime");
                c cVar3 = obj7 instanceof c ? (c) obj7 : null;
                if (cVar3 != null && cVar3.containsKey("transfer_code")) {
                    b bVar = (b) cVar3.get("transfer_code");
                    d dVar = bVar instanceof d ? (d) bVar : null;
                    if (dVar == null) {
                        strA2 = null;
                    } else {
                        if (!dVar.c()) {
                            dVar = null;
                        }
                        if (dVar != null) {
                            strA2 = dVar.a();
                        } else {
                            strA2 = null;
                        }
                    }
                    clb clbVar2 = apaVar.p;
                    do {
                        value3 = clbVar2.getValue();
                    } while (!clbVar2.a(value3, js6.a((js6) value3, strA2, false, null, 13)));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : cVar3.a.entrySet()) {
                        if (!rg6.d((String) entry.getKey(), "transfer_code")) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    c cVar4 = new c(linkedHashMap);
                    if (mapSingletonMap.isEmpty()) {
                        mapSingletonMap = Collections.singletonMap("runtime", cVar4);
                        mapSingletonMap.getClass();
                    } else {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapSingletonMap);
                        linkedHashMap2.put("runtime", cVar4);
                        mapSingletonMap = linkedHashMap2;
                    }
                }
                qoa qoaVar = apaVar.o;
                qoaVar.getClass();
                synchronized (qoaVar.b) {
                    try {
                        Set set = qoa.l;
                        Map mapE = bte.e(qoaVar.d, (b) mapSingletonMap.get("state"));
                        Map mapE2 = bte.e(qoaVar.e, (b) mapSingletonMap.get("runtime"));
                        if (rg6.d(mapE, qoaVar.d)) {
                            c = false;
                        } else {
                            String strD = ym6.d.d(b.Companion.serializer(), new c(mapE));
                            byte[] bytes = strD.getBytes(zq1.a);
                            bytes.getClass();
                            if (bytes.length <= 262144) {
                                qoaVar.d = mapE;
                                String str9 = qoaVar.c;
                                if (str9 != null) {
                                    ((t8) ((uf5) qoaVar.a.invoke(str9)).a).f("secure.state", strD);
                                }
                                c = true;
                            }
                        }
                        if (!rg6.d(mapE2, qoaVar.e)) {
                            qoaVar.e = mapE2;
                        } else {
                            c2 = c;
                        }
                        if (c2 != 0) {
                            qoaVar.a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                b bVarE = apaVar.o.e("state");
                c cVar5 = bVarE instanceof c ? (c) bVarE : null;
                b bVar2 = cVar5 != null ? (b) cVar5.get("transfer") : null;
                c cVar6 = bVar2 instanceof c ? (c) bVar2 : null;
                if (cVar6 == null) {
                    is6Var = null;
                } else {
                    Iterator it3 = hs6.d.iterator();
                    do {
                        if (it3.hasNext()) {
                            next = it3.next();
                            str5 = ((hs6) next).a;
                            Object obj8 = cVar6.get("role");
                            d dVar2 = obj8 instanceof d ? (d) obj8 : null;
                            if (dVar2 == null) {
                                strA = null;
                            } else {
                                if (!dVar2.c()) {
                                    dVar2 = null;
                                }
                                if (dVar2 != null) {
                                    strA = dVar2.a();
                                } else {
                                    strA = null;
                                }
                            }
                        } else {
                            next = null;
                        }
                        hs6Var = (hs6) next;
                        if (hs6Var == null) {
                            is6Var = null;
                        } else {
                            strE = i2f.e(cVar6, "phase");
                            if (strE == null) {
                                str = "";
                            } else {
                                str = strE;
                            }
                            strE2 = i2f.e(cVar6, "request_id");
                            if (strE2 == null) {
                                str2 = "";
                            } else {
                                str2 = strE2;
                            }
                            obj2 = cVar6.get("device");
                            if (obj2 instanceof c) {
                                cVar = (c) obj2;
                            } else {
                                cVar = null;
                            }
                            if (cVar != null || (strE4 = i2f.e(cVar, "model")) == null) {
                                str3 = "";
                            } else {
                                str3 = strE4;
                            }
                            obj3 = cVar6.get("approver");
                            if (obj3 instanceof c) {
                                cVar2 = (c) obj3;
                            } else {
                                cVar2 = null;
                            }
                            if (cVar2 != null || (strE3 = i2f.e(cVar2, "model")) == null) {
                                str4 = "";
                            } else {
                                str4 = strE3;
                            }
                            is6Var = new is6(hs6Var, str, str2, str3, str4, i2f.e(cVar6, "failure"));
                        }
                    } while (!str5.equals(strA));
                    hs6Var = (hs6) next;
                    if (hs6Var == null) {
                        is6Var = null;
                    } else {
                        strE = i2f.e(cVar6, "phase");
                        if (strE == null) {
                            str = "";
                        } else {
                            str = strE;
                        }
                        strE2 = i2f.e(cVar6, "request_id");
                        if (strE2 == null) {
                            str2 = "";
                        } else {
                            str2 = strE2;
                        }
                        obj2 = cVar6.get("device");
                        if (obj2 instanceof c) {
                            cVar = (c) obj2;
                        } else {
                            cVar = null;
                        }
                        if (cVar != null) {
                            str3 = "";
                        } else {
                            str3 = "";
                        }
                        obj3 = cVar6.get("approver");
                        if (obj3 instanceof c) {
                            cVar2 = (c) obj3;
                        } else {
                            cVar2 = null;
                        }
                        if (cVar2 != null) {
                            str4 = "";
                        } else {
                            str4 = "";
                        }
                        is6Var = new is6(hs6Var, str, str2, str3, str4, i2f.e(cVar6, "failure"));
                    }
                }
                clb clbVar3 = apaVar.p;
                do {
                    value2 = clbVar3.getValue();
                    js6Var = (js6) value2;
                } while (!clbVar3.a(value2, new js6(is6Var, is6Var == null ? null : js6Var.b, is6Var == null ? false : js6Var.c, !rg6.d(is6Var, js6Var.a) ? null : js6Var.d)));
                return iic.a;
            case 7:
                wz5 wz5Var = (wz5) obj;
                wz5Var.getClass();
                v1b v1bVar = (v1b) this.receiver;
                v1bVar.getClass();
                if (wz5Var instanceof tz5) {
                    String str10 = ((tz5) wz5Var).a;
                    v22 v22Var = new v22(2, v1bVar, v1b.class, "htmlArtifactPage", "htmlArtifactPage(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 11);
                    Boolean bool = (Boolean) v1bVar.d.F.get(str10);
                    return new s7b(str10, v22Var, bool != null ? bool.booleanValue() : false);
                }
                if ((wz5Var instanceof uz5) || (wz5Var instanceof vz5)) {
                    return v1bVar.c(wz5Var, false);
                }
                x21.d();
                return null;
            case 8:
                long j = ((nh8) obj).a;
                v1c v1cVar = (v1c) this.receiver;
                v1cVar.getClass();
                z1c z1cVar = (z1c) ijf.d(v1cVar, a2c.a);
                if (z1cVar != null) {
                    wye.e(v1cVar.O0(), null, null, new s1(v1cVar, j, z1cVar, new u1c(v1cVar, j), (jf3) null), 3);
                }
                return iic.a;
            case 9:
                ((o1c) this.receiver).b.a((Function1) obj);
                return iic.a;
            default:
                KeyEvent keyEvent = ((xq6) obj).a;
                w2c w2cVar = (w2c) this.receiver;
                o5c o5cVar = w2cVar.f;
                boolean z2 = w2cVar.d;
                if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar())) {
                    bx2Var = null;
                } else {
                    jq3 jq3Var = w2cVar.i;
                    jq3Var.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        jq3Var.a = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        numValueOf2 = null;
                    } else {
                        Integer num = jq3Var.a;
                        if (num != null) {
                            jq3Var.a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            Integer numValueOf3 = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                numValueOf3 = null;
                            }
                            if (numValueOf3 != null) {
                                unicodeChar = numValueOf3.intValue();
                            }
                            numValueOf2 = Integer.valueOf(unicodeChar);
                        } else {
                            numValueOf2 = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (numValueOf2 != null) {
                        bx2Var = new bx2(new StringBuilder().appendCodePoint(numValueOf2.intValue()).toString(), 1);
                    } else {
                        bx2Var = null;
                    }
                }
                if (bx2Var != null) {
                    if (z2) {
                        w2cVar.a(kv2.m(bx2Var));
                        o5cVar.a = null;
                    } else {
                        z = false;
                    }
                } else if (g1f.c(keyEvent) != 2 || (tq6VarC = w6f.a.c(keyEvent)) == null || (tq6VarC.a && !z2)) {
                    z = false;
                } else {
                    jo9 jo9Var = new jo9();
                    jo9Var.a = true;
                    fc4 fc4Var = new fc4(28, tq6VarC, w2cVar, jo9Var);
                    t3c t3cVar = w2cVar.c;
                    z2c z2cVar = new z2c(t3cVar, w2cVar.g, w2cVar.a.d(), o5cVar);
                    fc4Var.invoke(z2cVar);
                    if (!p5c.b(z2cVar.f, t3cVar.b) || !rg6.d(z2cVar.g, t3cVar.a)) {
                        w2cVar.j.invoke(t3c.a(t3cVar, z2cVar.g, z2cVar.f, 4));
                    }
                    w2cVar.h.e = true;
                    z = jo9Var.a;
                }
                return Boolean.valueOf(z);
        }
    }
}
