package defpackage;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h2e implements i2e {
    public static final h2e a = new h2e();

    private h2e() {
    }

    @Override // defpackage.i2e
    public final String zza() {
        return "identity";
    }

    @Override // defpackage.i2e
    public final OutputStream a(ide ideVar) {
        return ideVar;
    }

    @Override // defpackage.i2e
    public final InputStream b(gee geeVar) {
        return geeVar;
    }
}
