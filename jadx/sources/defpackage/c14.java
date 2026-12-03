package defpackage;

import java.io.File;
import java.util.Arrays;
import java.util.Base64;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c14 {
    public final File a;

    public /* synthetic */ c14(File file) {
        this.a = file;
    }

    public static byte[] a(wu5 wu5Var) {
        return zob.j(new c(jq7.g(new lr8("user_id", tn6.c(wu5Var.a)), new lr8("seed_id", tn6.c(wu5Var.b)), new lr8("key", tn6.c(Base64.getEncoder().encodeToString(wu5Var.c))))).toString());
    }

    public synchronized void b(dpa dpaVar) {
        try {
            byte[] bytes = ym6.d.d(b.Companion.serializer(), dpaVar.a()).getBytes(zq1.a);
            bytes.getClass();
            if (this.a.isFile() && Arrays.equals(sz4.k(this.a), bytes)) {
                return;
            }
            File parentFile = this.a.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file = new File(this.a.getParentFile(), this.a.getName() + ".tmp");
            sz4.n(file, bytes);
            if (!file.renameTo(this.a)) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }
}
