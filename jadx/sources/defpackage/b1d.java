package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b1d implements a1d {
    public final q24 b;

    public b1d() {
        this.b = Build.VERSION.SDK_INT >= 34 ? r24.a : mnf.d;
        kv2.a(1, 2, 4, 8, 16, 32, 64, 128);
    }
}
