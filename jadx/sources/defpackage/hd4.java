package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hd4 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ lha b;

    public /* synthetic */ hd4(lha lhaVar, int i) {
        this.a = i;
        this.b = lhaVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        kha khaVar;
        Map map;
        int i = this.a;
        iic iicVar = iic.a;
        lha lhaVar = this.b;
        switch (i) {
            case 0:
                eua euaVar = (eua) obj;
                euaVar.getClass();
                j83 j83Var = new j83(lhaVar, 4);
                fq6[] fq6VarArr = cua.a;
                euaVar.a(pta.v, new v4(null, j83Var));
                return iicVar;
            case 1:
                lhaVar.e();
                return iicVar;
            case 2:
                String str = (String) obj;
                str.getClass();
                lhaVar.getClass();
                if (str.equals(lhaVar.i()) && lhaVar.u() == null && lhaVar.G().isEmpty()) {
                    clb clbVar = lhaVar.c;
                    do {
                        value = clbVar.getValue();
                        khaVar = (kha) value;
                        Map map2 = khaVar.n;
                        Integer num = (Integer) ((kha) lhaVar.d.a.getValue()).n.get(str);
                        Integer numValueOf = Integer.valueOf((num != null ? num.intValue() : 0) + 1);
                        map2.getClass();
                        if (map2.isEmpty()) {
                            Map mapSingletonMap = Collections.singletonMap(str, numValueOf);
                            mapSingletonMap.getClass();
                            map = mapSingletonMap;
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                            linkedHashMap.put(str, numValueOf);
                            map = linkedHashMap;
                        }
                    } while (!clbVar.a(value, kha.a(khaVar, null, null, null, null, false, null, null, false, 0.0d, 0.0d, null, false, null, map, false, null, 57343)));
                }
                lhaVar.Q();
                if (lhaVar.F().a.contains(str)) {
                    lhaVar.d0(str);
                }
                return iicVar;
            case 3:
                String str2 = (String) obj;
                str2.getClass();
                Set set = lha.E;
                lhaVar.N(str2, null);
                return iicVar;
            case 4:
                String str3 = (String) obj;
                str3.getClass();
                Set set2 = lha.E;
                lhaVar.N(str3, null);
                return iicVar;
            case 5:
                b bVar = (b) obj;
                fha fhaVarS = lhaVar.s();
                if (fhaVarS != null) {
                    lhaVar.N(fhaVarS.a, bVar);
                }
                return iicVar;
            default:
                eyb eybVar = (eyb) obj;
                eybVar.getClass();
                lhaVar.getClass();
                if (eybVar instanceof dyb) {
                    lhaVar.U(((dyb) eybVar).a);
                } else {
                    if (!(eybVar instanceof cyb)) {
                        x21.d();
                        return null;
                    }
                    String str4 = ((cyb) eybVar).a;
                    lhaVar.Q();
                    if (lhaVar.F().a.contains(str4)) {
                        lhaVar.d0(str4);
                    }
                }
                return iicVar;
        }
    }
}
