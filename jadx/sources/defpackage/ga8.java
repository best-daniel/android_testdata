package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@mb8("navigation")
public class ga8 extends qb8 {
    public final vb8 c;

    public ga8(vb8 vb8Var) {
        vb8Var.getClass();
        this.c = vb8Var;
    }

    @Override // defpackage.qb8
    public final void d(List list, pa8 pa8Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n98 n98Var = (n98) it.next();
            ba8 ba8Var = n98Var.b;
            ba8Var.getClass();
            ea8 ea8Var = (ea8) ba8Var;
            oo9 oo9Var = new oo9();
            oo9Var.a = n98Var.a();
            int i = ea8Var.y1;
            String str = ea8Var.A1;
            if (i == 0 && str == null) {
                StringBuilder sb = new StringBuilder("no start destination defined via app:startDestination for ");
                int i2 = ea8Var.f;
                sb.append(i2 != 0 ? String.valueOf(i2) : "the root navigation");
                throw new IllegalStateException(sb.toString().toString());
            }
            ba8 ba8VarH = str != null ? ea8Var.h(str, false) : (ba8) ymf.e(ea8Var.Z, i);
            if (ba8VarH == null) {
                String strValueOf = ea8Var.z1;
                if (strValueOf == null) {
                    strValueOf = ea8Var.A1;
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(ea8Var.y1);
                    }
                    ea8Var.z1 = strValueOf;
                }
                strValueOf.getClass();
                oq3.n(oe9.m("navigation destination ", strValueOf, " is not a direct child of this NavGraph"));
                return;
            }
            LinkedHashMap linkedHashMap = ba8VarH.e;
            if (str != null) {
                if (!str.equals(ba8VarH.g)) {
                    z98 z98VarF = ba8VarH.f(str);
                    Bundle bundle = z98VarF != null ? z98VarF.b : null;
                    if (bundle != null && !bundle.isEmpty()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putAll(bundle);
                        Bundle bundle3 = (Bundle) oo9Var.a;
                        if (bundle3 != null) {
                            bundle2.putAll(bundle3);
                        }
                        oo9Var.a = bundle2;
                    }
                }
                if (jq7.p(linkedHashMap).isEmpty()) {
                    continue;
                } else {
                    ArrayList arrayListE = vkf.e(jq7.p(linkedHashMap), new tk(oo9Var, 2));
                    if (!arrayListE.isEmpty()) {
                        s16.i(93, ba8VarH, ". Missing required arguments [", arrayListE, "Cannot navigate to startDestination ");
                        return;
                    }
                }
            }
            qb8 qb8VarB = this.c.b(ba8VarH.a);
            q98 q98VarB = b();
            Bundle bundleA = ba8VarH.a((Bundle) oo9Var.a);
            ha8 ha8Var = q98VarB.h;
            qb8VarB.d(kv2.m(dy6.b(ha8Var.a, ba8VarH, bundleA, ha8Var.g(), ha8Var.p)), pa8Var);
        }
    }

    @Override // defpackage.qb8
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ea8 a() {
        return new ea8(this);
    }
}
