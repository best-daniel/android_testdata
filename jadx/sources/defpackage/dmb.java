package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dmb implements bb5 {
    public final /* synthetic */ int a;

    public /* synthetic */ dmb(int i) {
        this.a = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        List list;
        List list2;
        List list3;
        int i = this.a;
        List<xl6> list4 = bn4.a;
        Boolean boolValueOf = null;
        switch (i) {
            case 0:
                emb embVar = (emb) obj;
                z1b z1bVar = (z1b) obj2;
                embVar.getClass();
                z1bVar.getClass();
                yl6 yl6Var = embVar.d.a;
                ul6 ul6Var = (z1bVar.b || yl6Var == null || (list = yl6Var.h) == null) ? null : (ul6) jv2.P(list);
                return e2b.d(ul6Var != null ? Integer.valueOf(ul6Var.b) : null);
            case 1:
                emb embVar2 = (emb) obj;
                embVar2.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var2 = embVar2.d.a;
                if (yl6Var2 != null && (list2 = yl6Var2.j) != null) {
                    list4 = list2;
                }
                ArrayList arrayList = new ArrayList(kv2.d(list4, 10));
                for (rl6 rl6Var : list4) {
                    arrayList.add(new c(jq7.g(new lr8("level", e2b.d(Integer.valueOf(rl6Var.a))), new lr8("amount", e2b.d(Integer.valueOf(rl6Var.b))), new lr8("full_size", e2b.a(Boolean.valueOf(rl6Var.c))))));
                }
                return new a(arrayList);
            case 2:
                emb embVar3 = (emb) obj;
                embVar3.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var3 = embVar3.d.a;
                return e2b.d(Integer.valueOf(yl6Var3 != null ? yl6Var3.k : 0));
            case 3:
                emb embVar4 = (emb) obj;
                embVar4.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var4 = embVar4.d.a;
                return e2b.d(Integer.valueOf(yl6Var4 != null ? yl6Var4.l : 0));
            case 4:
                emb embVar5 = (emb) obj;
                embVar5.getClass();
                ((z1b) obj2).getClass();
                sq1 sq1Var = embVar5.a.a;
                return e2b.d(Integer.valueOf(sq1Var != null ? sq1Var.c : 0));
            case 5:
                emb embVar6 = (emb) obj;
                embVar6.getClass();
                ((z1b) obj2).getClass();
                sq1 sq1Var2 = embVar6.a.a;
                return e2b.d(Integer.valueOf(sq1Var2 != null ? sq1Var2.d : 0));
            case 6:
                emb embVar7 = (emb) obj;
                embVar7.getClass();
                ((z1b) obj2).getClass();
                sq1 sq1Var3 = embVar7.a.a;
                return e2b.d(Double.valueOf(sq1Var3 != null ? sq1Var3.e : 1.0d));
            case 7:
                emb embVar8 = (emb) obj;
                embVar8.getClass();
                ((z1b) obj2).getClass();
                return e2b.d(embVar8.b.a);
            case 8:
                f3c f3cVar = (f3c) obj2;
                return kv2.n(Float.valueOf(f3cVar.a.k()), Boolean.valueOf(((an8) ((tbb) f3cVar.f).getValue()) == an8.a));
            case 9:
                jh3 jh3Var = (jh3) obj2;
                if (!(jh3Var instanceof mac)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? jh3Var : Integer.valueOf(iIntValue + 1);
            case 10:
                jh3 jh3Var2 = (jh3) obj2;
                if (jh3Var2 instanceof mac) {
                    return (mac) jh3Var2;
                }
                return null;
            case 11:
                c7c c7cVar = (c7c) obj;
                jh3 jh3Var3 = (jh3) obj2;
                if (jh3Var3 instanceof mac) {
                    lh3 lh3Var = c7cVar.a;
                    Trace.beginSection(null);
                    Object[] objArr = c7cVar.b;
                    int i2 = c7cVar.d;
                    objArr[i2] = iic.a;
                    mac[] macVarArr = c7cVar.c;
                    c7cVar.d = i2 + 1;
                    macVarArr[i2] = (mac) jh3Var3;
                }
                return c7cVar;
            case 12:
                zjc zjcVar = (zjc) obj;
                zjcVar.getClass();
                ((z1b) obj2).getClass();
                return e2b.g(zjcVar.a.a);
            case 13:
                zjc zjcVar2 = (zjc) obj;
                zjcVar2.getClass();
                ((z1b) obj2).getClass();
                return e2b.d(Integer.valueOf(zjcVar2.a.b));
            case 14:
                zjc zjcVar3 = (zjc) obj;
                zjcVar3.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var5 = zjcVar3.b.a;
                return e2b.d(Integer.valueOf(yl6Var5 != null ? yl6Var5.d : 0));
            case 15:
                zjc zjcVar4 = (zjc) obj;
                zjcVar4.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var6 = zjcVar4.b.a;
                return e2b.d(Integer.valueOf((yl6Var6 != null ? yl6Var6.d : 0) / 60));
            case 16:
                zjc zjcVar5 = (zjc) obj;
                zjcVar5.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var7 = zjcVar5.b.a;
                return e2b.d(Integer.valueOf(yl6Var7 != null ? yl6Var7.f : 0));
            case 17:
                zjc zjcVar6 = (zjc) obj;
                zjcVar6.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var8 = zjcVar6.b.a;
                if (yl6Var8 != null && (list3 = yl6Var8.e) != null) {
                    list4 = list3;
                }
                ArrayList arrayList2 = new ArrayList(kv2.d(list4, 10));
                for (xl6 xl6Var : list4) {
                    arrayList2.add(new c(jq7.g(new lr8("minutes", e2b.d(Integer.valueOf(xl6Var.a))), new lr8("amount", e2b.d(Integer.valueOf(xl6Var.b))), new lr8("claimed", e2b.a(Boolean.valueOf(xl6Var.c))))));
                }
                return new a(arrayList2);
            case 18:
                zjc zjcVar7 = (zjc) obj;
                zjcVar7.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var9 = zjcVar7.b.a;
                return e2b.a(yl6Var9 != null ? Boolean.valueOf(rg6.d(yl6Var9.g, yl6Var9.a)) : null);
            case 19:
                zjc zjcVar8 = (zjc) obj;
                zjcVar8.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var10 = zjcVar8.b.a;
                if (yl6Var10 != null) {
                    String str = yl6Var10.g;
                    boolValueOf = Boolean.valueOf(str.length() > 0 && str.compareTo(yl6Var10.a) < 0);
                }
                return e2b.a(boolValueOf);
            default:
                zjc zjcVar9 = (zjc) obj;
                zjcVar9.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var11 = zjcVar9.b.a;
                return e2b.a(yl6Var11 != null ? Boolean.valueOf(yl6Var11.i) : null);
        }
    }
}
