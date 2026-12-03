package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bz9 extends iw6 {
    public static final bz9 c = new bz9("Undefined intrinsics block and it is required", 0);
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bz9(String str, int i) {
        super(str);
        this.b = i;
    }

    @Override // defpackage.js7
    public final ks7 d(ls7 ls7Var, List list, long j) {
        switch (this.b) {
            case 0:
                int size = list.size();
                cn4 cn4Var = cn4.a;
                if (size == 0) {
                    return ls7Var.w(bd3.j(j), bd3.i(j), cn4Var, op8.Z);
                }
                if (size == 1) {
                    p09 p09VarZ = ((fs7) list.get(0)).z(j);
                    return ls7Var.w(dd3.g(p09VarZ.a, j), dd3.f(p09VarZ.b, j), cn4Var, new lk(p09VarZ, 6));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size2; i++) {
                    p09 p09VarZ2 = ((fs7) list.get(i)).z(j);
                    iMax = Math.max(p09VarZ2.a, iMax);
                    iMax2 = Math.max(p09VarZ2.b, iMax2);
                    arrayList.add(p09VarZ2);
                }
                return ls7Var.w(dd3.g(iMax, j), dd3.f(iMax2, j), cn4Var, new hm(3, arrayList));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
