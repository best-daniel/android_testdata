package defpackage;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f99 extends ThreadLocal {
    public final /* synthetic */ tqf a;

    public f99(tqf tqfVar) {
        this.a = tqfVar;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        tqf tqfVar = this.a;
        try {
            gp4 gp4Var = gp4.c;
            Mac mac = (Mac) gp4Var.a.z((String) tqfVar.d);
            mac.init((SecretKeySpec) tqfVar.e);
            return mac;
        } catch (GeneralSecurityException e) {
            x21.q(e);
            return null;
        }
    }
}
