package defpackage;

import java.util.List;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gq0 implements x25 {
    public final /* synthetic */ int a;
    public final /* synthetic */ oo9 b;

    public /* synthetic */ gq0(oo9 oo9Var, int i) {
        this.a = i;
        this.b = oo9Var;
    }

    @Override // defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        int i = this.a;
        oo9 oo9Var = this.b;
        switch (i) {
            case 0:
                List list = (List) oo9Var.a;
                list.add(obj);
                oo9Var.a = list;
                return iic.a;
            case 1:
                oo9Var.a = obj;
                throw new AbortFlowException(this);
            default:
                oo9Var.a = obj;
                throw new AbortFlowException(this);
        }
    }
}
