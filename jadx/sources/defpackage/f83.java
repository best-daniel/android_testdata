package defpackage;

import com.stytch.sdk.ui.shared.utils.StringResourceStyler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f83 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ p73 b;

    public /* synthetic */ f83(p73 p73Var, int i) {
        this.a = i;
        this.b = p73Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    @Override // defpackage.ma5
    public final Object invoke() {
        tfb tfbVar;
        int i;
        peb pebVar;
        int i2 = this.a;
        iic iicVar = iic.a;
        p73 p73Var = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(p73Var.C.a.i());
            case 1:
                return Boolean.valueOf(((h73) p73Var.e.a.getValue()).j);
            case 2:
                cy2 cy2Var = (cy2) p73Var.a.o0.j.getValue();
                cy2Var.getClass();
                return Boolean.valueOf(hrd.q(cy2Var, "htmlArtifact"));
            case 3:
                return ((h73) p73Var.e.a.getValue()).l.m;
            case 4:
                eb3.s(p73Var);
                return iicVar;
            case 5:
                return Boolean.valueOf(hrd.m((cy2) p73Var.a.o0.j.getValue()));
            case 6:
                return Boolean.valueOf(t73.h(p73Var));
            case 7:
                tfb tfbVar2 = p73Var.a.G0;
                tfbVar2.getClass();
                List listJ = tfbVar2.j(zo2.BLOCKED);
                ArrayList arrayList = new ArrayList(kv2.d(listJ, 10));
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ap2) it.next()).a.a);
                }
                Set setA0 = jv2.A0(arrayList);
                Map map = tfbVar2.n;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (rg6.d((String) entry.getValue(), "blocked")) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return q2b.g(setA0, linkedHashMap.keySet());
            case 8:
                String strD = p73Var.a.d.d.d("character_avatar_size");
                return strD == null ? StringResourceStyler.VALUE_NORMAL : strD;
            case 9:
                return Double.valueOf(p73Var.a.B1.b);
            case 10:
                return Boolean.valueOf(p73Var.a.v0.r);
            case 11:
                p73Var.C.s.k(null, Boolean.TRUE);
                return iicVar;
            case 12:
                Map map2 = r93.a;
                p73 p73Var2 = this.b;
                p73Var2.getClass();
                r93.x(p73Var2, "", "", false, null, lh9.Declared, new z63(p73Var2, 28));
                return iicVar;
            case 13:
                eb3.s(p73Var);
                return iicVar;
            case 14:
                p73Var.getClass();
                rea reaVar = ega.a;
                w10 w10Var = p73Var.a;
                cy2 cy2Var2 = (cy2) w10Var.o0.j.getValue();
                reaVar.getClass();
                ega egaVarB = rea.b("account", cn4.a, cy2Var2);
                if (egaVarB != null) {
                    lha.P(w10Var.r0, egaVarB, null, null, 14);
                }
                return iicVar;
            case 15:
                lha lhaVar = p73Var.a.r0;
                Set set = lha.E;
                fha fhaVarS = lhaVar.s();
                if (fhaVarS != null) {
                    lhaVar.N(fhaVarS.a, null);
                }
                return iicVar;
            case 16:
                return (String) p73Var.a.S0.e;
            case 17:
                p73Var.getClass();
                p73Var.D.b = p73Var.A.b.b.p;
                tfb tfbVar3 = p73Var.a.G0;
                tfbVar3.J = true;
                tfbVar3.I++;
                tfbVar3.H.L(0, tfb.b0[15]);
                return iicVar;
            case 18:
                p73Var.getClass();
                w10 w10Var2 = p73Var.a;
                bca bcaVar = p73Var.A.b;
                bcaVar.getClass();
                ArrayList arrayList2 = bcaVar.n;
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    ((wba) obj).getClass();
                    arrayList3.add(obj);
                }
                ov2.C(arrayList2, new aaa(18));
                int size2 = arrayList3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    ((wba) obj2).b.S(Boolean.FALSE);
                }
                lr8 lr8VarG = bcaVar.g("activity");
                jf3 jf3Var = null;
                b bVar = (b) (lr8VarG != null ? lr8VarG.a : null);
                if (!bcaVar.i(p73Var.D.b) || bVar == null) {
                    tfbVar = w10Var2.G0;
                    if (tfbVar.J) {
                        tfbVar.J = false;
                        if (tfbVar.K <= 0) {
                            i = tfbVar.I + 1;
                            tfbVar.I = i;
                            pebVar = tfbVar.f;
                            if (pebVar != null) {
                                wye.e(tfbVar.b, null, null, new a8(tfbVar, i, pebVar, jf3Var, 16), 3);
                            }
                        }
                    }
                } else {
                    tm6 tm6Var = tfb.a0;
                    jp6.Companion.getClass();
                    jp6 jp6VarA = ep6.a(bVar);
                    tm6Var.getClass();
                    if (tm6.k(jp6VarA).isEmpty()) {
                        tfbVar = w10Var2.G0;
                        if (tfbVar.J) {
                            tfbVar.J = false;
                            if (tfbVar.K <= 0) {
                                i = tfbVar.I + 1;
                                tfbVar.I = i;
                                pebVar = tfbVar.f;
                                if (pebVar != null) {
                                    wye.e(tfbVar.b, null, null, new a8(tfbVar, i, pebVar, jf3Var, 16), 3);
                                }
                            }
                        }
                    } else {
                        wye.e(w10Var2.c, null, null, new c73(p73Var, jf3Var, 21), 3);
                    }
                }
                return iicVar;
            case 19:
                p73Var.C.s.k(null, Boolean.FALSE);
                return iicVar;
            case 20:
                p73Var.C.t.k(null, Boolean.FALSE);
                return iicVar;
            case 21:
                p73Var.C.s.k(null, Boolean.FALSE);
                return iicVar;
            default:
                p73Var.C.t.k(null, Boolean.FALSE);
                return iicVar;
        }
    }
}
