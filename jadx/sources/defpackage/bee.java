package defpackage;

import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bee extends g5e {
    public static final boolean b;

    static {
        Logger logger = abe.a;
        b = b3e.a("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST", false);
    }

    @Override // defpackage.t4e
    public final e5e a(v4e v4eVar) {
        return b ? new xde(v4eVar) : new aee(v4eVar);
    }

    @Override // defpackage.g5e
    public final String b() {
        return "pick_first";
    }

    @Override // defpackage.g5e
    public final f6e c(Map map) {
        try {
            Boolean boolA0 = zof.a0("shuffleAddressList", map);
            return new f6e(b ? new qde(boolA0) : new yde(boolA0));
        } catch (RuntimeException e) {
            return new f6e(f7e.m.d(e).e("Failed parsing configuration for pick_first"));
        }
    }
}
