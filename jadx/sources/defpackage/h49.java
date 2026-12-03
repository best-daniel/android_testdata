package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h49 {
    public static final h49 c;
    public final String a;
    public final r26 b;

    static {
        new h49("");
        c = new h49("preload");
    }

    public h49(String str) {
        r26 r26Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            r26Var = new r26(12, false);
            r26Var.b = LogSessionId.LOG_SESSION_ID_NONE;
        } else {
            r26Var = null;
        }
        this.b = r26Var;
    }

    public final synchronized LogSessionId a() {
        r26 r26Var;
        r26Var = this.b;
        r26Var.getClass();
        return (LogSessionId) r26Var.b;
    }
}
