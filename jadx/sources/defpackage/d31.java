package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d31 {
    public static final /* synthetic */ int a = 0;

    static {
        synchronized (tsf.Y) {
            String property = System.getProperty("androidx.sqlite.driver.bundled.path");
            String property2 = System.getProperty("androidx.sqlite.driver.bundled.name");
            if (property == null || property2 == null) {
                System.loadLibrary("sqliteJni");
                return;
            }
            File file = new File(property, property2);
            if (file.exists()) {
                System.load(file.getAbsolutePath());
                return;
            }
            throw new IllegalStateException(("Cannot find a suitable SQLite binary at the configured path(androidx.sqlite.driver.bundled.path = " + property + "). File " + file + " does not exist.").toString());
        }
    }
}
