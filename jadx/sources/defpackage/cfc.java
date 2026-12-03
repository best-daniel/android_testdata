package defpackage;

import com.google.gson.JsonSyntaxException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cfc extends zec {
    public final /* synthetic */ int a;

    public /* synthetic */ cfc(int i) {
        this.a = i;
    }

    @Override // defpackage.zec
    public final Object a(so6 so6Var) {
        switch (this.a) {
            case 0:
                try {
                    return new AtomicInteger(so6Var.D());
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            default:
                return new AtomicBoolean(so6Var.B());
        }
    }
}
