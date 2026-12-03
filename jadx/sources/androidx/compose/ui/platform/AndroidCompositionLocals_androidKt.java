package androidx.compose.ui.platform;

import androidx.compose.runtime.g;
import defpackage.ff7;
import defpackage.h1;
import defpackage.j63;
import defpackage.jb;
import defpackage.nf4;
import defpackage.zf7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt {
    public static final nf4 a = new nf4(0, h1.f);
    public static final nf4 b = new nf4(1, h1.g);
    public static final j63 c = new j63(jb.A1);
    public static final nf4 d = new nf4(1, h1.X);
    public static final nf4 e = new nf4(1, h1.Y);
    public static final nf4 f = new nf4(1, h1.Z);

    public static final void a(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final g getLocalLifecycleOwner() {
        return ff7.a;
    }

    public static final g getLocalSavedStateRegistryOwner() {
        return zf7.a;
    }
}
