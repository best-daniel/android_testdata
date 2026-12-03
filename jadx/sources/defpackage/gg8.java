package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gg8 {
    public final NotificationManager a;

    static {
        new HashSet();
    }

    public gg8(Context context) {
        this.a = (NotificationManager) context.getSystemService("notification");
    }
}
