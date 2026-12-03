package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e41 implements vo3 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ e41(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.vo3
    public final Class a() {
        switch (this.a) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.b.getClass();
        }
    }

    @Override // defpackage.vo3
    public final void b() {
        int i = this.a;
    }

    @Override // defpackage.vo3
    public final void c(ca9 ca9Var, uo3 uo3Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                try {
                    uo3Var.s(k41.a((File) obj));
                } catch (IOException e) {
                    if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                        Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                    }
                    uo3Var.d(e);
                    return;
                }
                break;
            default:
                uo3Var.s(obj);
                break;
        }
    }

    @Override // defpackage.vo3
    public final void cancel() {
        int i = this.a;
    }

    @Override // defpackage.vo3
    public final int e() {
        switch (this.a) {
        }
        return 1;
    }

    private final void d() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }
}
