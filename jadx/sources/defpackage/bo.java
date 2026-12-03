package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bo implements ok1 {
    public final f7c a;
    public final ge1 b;
    public final knb c;

    public bo(f7c f7cVar, ge1 ge1Var, knb knbVar) {
        f7cVar.getClass();
        this.a = f7cVar;
        this.b = ge1Var;
        this.c = knbVar;
    }

    @Override // defpackage.ok1
    public final nk1 a(rd1 rd1Var, Map map, tk1 tk1Var) throws Exception {
        int i;
        nk1 nk1Var;
        ArrayList arrayList;
        qff qffVar = qff.c;
        tk1Var.getClass();
        ge1 ge1Var = this.b;
        int i2 = ge1Var.h;
        if (i2 == 0) {
            i = 0;
        } else if (i2 == 1) {
            i = 1;
        } else {
            if (i2 == 2) {
                rr3.h(g1f.d(i2), "Unsupported session mode: ");
                return null;
            }
            i = i2;
        }
        bo8 bo8VarC = w2f.c(ge1Var, this.c, map);
        ArrayList arrayList2 = bo8VarC.a;
        if (arrayList2.isEmpty()) {
            Log.w("CXCP", "Failed to create OutputConfigurations for " + ge1Var);
            tk1Var.a();
            return qffVar;
        }
        ArrayList arrayList3 = ge1Var.d;
        if (arrayList3 != null) {
            arrayList = new ArrayList(kv2.d(arrayList3, 10));
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                oo8 oo8Var = (oo8) jv2.j0(((j96) obj).a.a);
                arrayList.add(new x86(oo8Var.a.getWidth(), oo8Var.a.getHeight(), oo8Var.b));
            }
            nk1Var = null;
        } else {
            nk1Var = null;
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                if (((x86) obj2).c != ((x86) arrayList.get(0)).c) {
                    oq3.j("All InputStream.Config objects must have the same format for multi resolution");
                    return nk1Var;
                }
            }
        }
        if (rd1Var.J(new wxa(i, arrayList, arrayList2, (Executor) this.a.h.getValue(), tk1Var, ge1Var.f, ge1Var.g))) {
            return new mk1(bo8VarC.b, bo8VarC.d);
        }
        Log.w("CXCP", "Failed to create capture session from " + rd1Var + " for " + tk1Var + '!');
        tk1Var.a();
        return qffVar;
    }
}
