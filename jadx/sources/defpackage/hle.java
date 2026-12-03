package defpackage;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hle extends Fragment implements w27 {
    public static final WeakHashMap l2 = new WeakHashMap();
    public final jn k2 = new jn(23, (byte) 0);

    @Override // androidx.fragment.app.Fragment
    public final void C() {
        this.R1 = true;
        jn jnVar = this.k2;
        jnVar.b = 3;
        Iterator it = ((Map) jnVar.c).values().iterator();
        while (it.hasNext()) {
            ((l27) it.next()).onResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void D(Bundle bundle) {
        this.k2.Q(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void E() {
        this.R1 = true;
        jn jnVar = this.k2;
        jnVar.b = 2;
        Iterator it = ((Map) jnVar.c).values().iterator();
        while (it.hasNext()) {
            ((l27) it.next()).onStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void F() {
        this.R1 = true;
        jn jnVar = this.k2;
        jnVar.b = 4;
        Iterator it = ((Map) jnVar.c).values().iterator();
        while (it.hasNext()) {
            ((l27) it.next()).onStop();
        }
    }

    @Override // defpackage.w27
    public final void a(String str, l27 l27Var) {
        this.k2.N(str, l27Var);
    }

    @Override // defpackage.w27
    public final l27 b(Class cls, String str) {
        return (l27) cls.cast(((Map) this.k2.c).get(str));
    }

    @Override // androidx.fragment.app.Fragment
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.e(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.k2.c).values().iterator();
        while (it.hasNext()) {
            ((l27) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void t(int i, int i2, Intent intent) {
        super.t(i, i2, intent);
        Iterator it = ((Map) this.k2.c).values().iterator();
        while (it.hasNext()) {
            ((l27) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void v(Bundle bundle) {
        super.v(bundle);
        this.k2.O(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void x() {
        this.R1 = true;
        jn jnVar = this.k2;
        jnVar.b = 5;
        Iterator it = ((Map) jnVar.c).values().iterator();
        while (it.hasNext()) {
            ((l27) it.next()).onDestroy();
        }
    }
}
