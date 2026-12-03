package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d83 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c34 b;

    public /* synthetic */ d83(c34 c34Var, int i) {
        this.a = i;
        this.b = c34Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        c34 c34Var = this.b;
        switch (i) {
            case 0:
                return (Set) c34Var.getValue();
            case 1:
                return (String) c34Var.getValue();
            default:
                Boolean bool = (Boolean) c34Var.getValue();
                bool.getClass();
                return bool;
        }
    }
}
