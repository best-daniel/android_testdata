package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dz7 extends t08 implements c63, dw6 {
    public LinkedHashMap C1;

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        float f = ((ja4) ijf.d(this, kb6.c)).a;
        if (f < 0.0f) {
            f = 0.0f;
        }
        p09 p09VarZ = fs7Var.z(j);
        boolean z = this.B1 && !Float.isNaN(f) && ja4.a(f, 0.0f) > 0;
        int iZ0 = !Float.isNaN(f) ? ls7Var.z0(f) : 0;
        int iMax = p09VarZ.a;
        if (z) {
            iMax = Math.max(iMax, iZ0);
        }
        int iMax2 = p09VarZ.b;
        if (z) {
            iMax2 = Math.max(iMax2, iZ0);
        }
        if (z) {
            LinkedHashMap linkedHashMap = this.C1;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.C1 = linkedHashMap;
            }
            gpc gpcVar = kb6.b;
            int iRound = Math.round((iZ0 - p09VarZ.a) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            linkedHashMap.put(gpcVar, Integer.valueOf(iRound));
            zo5 zo5Var = kb6.a;
            int iRound2 = Math.round((iZ0 - p09VarZ.b) / 2.0f);
            linkedHashMap.put(zo5Var, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map map = this.C1;
        if (map == null) {
            map = cn4.a;
        }
        return ls7Var.w(iMax, iMax2, map, new vs1(iMax, iMax2, p09VarZ));
    }
}
