package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class et implements js7 {
    public final zt a;
    public boolean b;

    public et(zt ztVar) {
        this.a = ztVar;
    }

    @Override // defpackage.js7
    public final int a(ig6 ig6Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iU = ((fs7) list.get(0)).u(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iU2 = ((fs7) list.get(i2)).u(i);
                if (iU2 > iU) {
                    iU = iU2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iU;
    }

    @Override // defpackage.js7
    public final ks7 d(ls7 ls7Var, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size; i++) {
            p09 p09VarZ = ((fs7) list.get(i)).z(j);
            iMax = Math.max(iMax, p09VarZ.a);
            iMax2 = Math.max(iMax2, p09VarZ.b);
            arrayList.add(p09VarZ);
        }
        boolean zF0 = ls7Var.f0();
        zt ztVar = this.a;
        if (zF0) {
            this.b = true;
            ((tbb) ztVar.a).setValue(new xa6((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        } else if (!this.b) {
            ((tbb) ztVar.a).setValue(new xa6((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        }
        return ls7Var.w(iMax, iMax2, cn4.a, new hm(2, arrayList));
    }

    @Override // defpackage.js7
    public final int f(ig6 ig6Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iN = ((fs7) list.get(0)).n(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iN2 = ((fs7) list.get(i2)).n(i);
                if (iN2 > iN) {
                    iN = iN2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iN;
    }

    @Override // defpackage.js7
    public final int g(ig6 ig6Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iB = ((fs7) list.get(0)).b(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iB2 = ((fs7) list.get(i2)).b(i);
                if (iB2 > iB) {
                    iB = iB2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iB;
    }

    @Override // defpackage.js7
    public final int i(ig6 ig6Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iR = ((fs7) list.get(0)).R(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iR2 = ((fs7) list.get(i2)).R(i);
                if (iR2 > iR) {
                    iR = iR2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iR;
    }
}
