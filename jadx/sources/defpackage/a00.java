package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a00 extends ob5 implements ma5 {
    public static final a00 a = new a00(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);

    @Override // defpackage.ma5
    public final Object invoke() {
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}
