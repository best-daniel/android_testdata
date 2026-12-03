package defpackage;

import android.content.Context;
import android.os.Looper;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d76 implements dcb {
    public static final d76 c;
    public static final d76 d;
    public final /* synthetic */ int a;
    public boolean b;

    static {
        int i = 0;
        c = new d76(true, i);
        d = new d76(false, i);
    }

    public d76(Context context, Looper looper, dxb dxbVar) {
        this.a = 6;
        new sm6(context.getApplicationContext());
        dxbVar.a(looper, null);
        dxbVar.a(Looper.getMainLooper(), null);
    }

    public void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return hh3.m(new StringBuilder("IncorrectFragmentation{expected="), !this.b, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ d76(boolean z, int i) {
        this.a = i;
        this.b = z;
    }

    public d76() {
        this.a = 4;
        this.b = t34.a.b(SurfaceOrderQuirk.class) != null;
    }

    public /* synthetic */ d76(int i) {
        this.a = i;
    }
}
