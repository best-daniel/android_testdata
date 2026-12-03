package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f91 implements x25 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ny7 b;
    public final /* synthetic */ h91 c;

    public /* synthetic */ f91(ny7 ny7Var, h91 h91Var, int i) {
        this.a = i;
        this.b = ny7Var;
        this.c = h91Var;
    }

    @Override // defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        int i = this.a;
        iic iicVar = iic.a;
        h91 h91Var = this.c;
        ny7 ny7Var = this.b;
        switch (i) {
            case 0:
                List list = (List) obj;
                list.getClass();
                ny7Var.b = list;
                ((hf0) h91Var.c).b.g(ny7Var, false);
                break;
            default:
                p71 p71Var = (p71) obj;
                ny7Var.c = p71Var;
                if (p71Var != null && p71Var.b != 4) {
                    ny7Var.d = p71Var;
                }
                ((hf0) h91Var.c).b.g(ny7Var, true);
                break;
        }
        return iicVar;
    }
}
