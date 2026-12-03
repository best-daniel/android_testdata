package defpackage;

import android.media.AudioAttributes;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ge0 implements ye9 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ge0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ze9
    public final Object get() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return (AudioAttributes) ((pm7) ((ge0) obj).get()).a;
            case 1:
                return (pm7) ((bp8) obj).get();
            case 2:
                return obj;
            case 3:
                return ((ze9) obj).get();
            default:
                return new z86((ConnectivityManager) ((rf0) obj).get());
        }
    }
}
