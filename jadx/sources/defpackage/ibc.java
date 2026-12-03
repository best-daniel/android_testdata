package defpackage;

import androidx.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface ibc {
    void a(long j, int i, int i2, int i3, hbc hbcVar);

    void b(os8 os8Var, int i, int i2);

    default int c(cp3 cp3Var, int i, boolean z) {
        return f(cp3Var, i, z);
    }

    default void e(int i, os8 os8Var) {
        b(os8Var, i, 0);
    }

    int f(cp3 cp3Var, int i, boolean z);

    void g(b bVar);

    default void d(long j) {
    }
}
