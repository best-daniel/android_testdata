package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ch8 {
    public static ch8 b;
    public Object a;

    public ch8() {
        this.a = new Object();
        new Handler(Looper.getMainLooper(), new ne5(this, 1));
    }

    public ch8(Object obj) {
        this.a = obj;
    }
}
