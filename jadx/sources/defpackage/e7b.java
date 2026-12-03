package defpackage;

import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e7b implements a2a {
    @Override // defpackage.a2a
    public final Modifier a(Modifier modifier, float f, boolean z) {
        if (f <= 0.0d) {
            m86.a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return modifier.e(new bx6(f, true));
    }
}
