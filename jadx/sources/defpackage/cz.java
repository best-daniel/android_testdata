package defpackage;

import java.io.File;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cz implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ sb0 b;

    public /* synthetic */ cz(sb0 sb0Var, int i) {
        this.a = i;
        this.b = sb0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        sb0 sb0Var = this.b;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                if (zob.t(str, "outbox:", false)) {
                    vb0 vb0Var = (vb0) sb0Var.s.get(sob.S(str, "outbox:"));
                    if (vb0Var != null) {
                        File fileI = sb0Var.i(vb0Var);
                        if (!rg6.d(vb0Var.h, Boolean.TRUE) || !fileI.exists()) {
                            fileI = sb0Var.e(vb0Var);
                        }
                        if (fileI.exists()) {
                            return fileI;
                        }
                    }
                }
                return null;
            default:
                o90 o90Var = (o90) obj;
                o90Var.getClass();
                o90Var.q = sb0Var;
                return iic.a;
        }
    }
}
