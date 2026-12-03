package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import com.google.crypto.tink.shaded.protobuf.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 implements q30, bf5 {
    public final Object a;
    public Object b;
    public Object c;

    public g1(Class cls, be... beVarArr) {
        this.a = cls;
        HashMap map = new HashMap();
        for (be beVar : beVarArr) {
            boolean zContainsKey = map.containsKey(beVar.a);
            Class cls2 = beVar.a;
            if (zContainsKey) {
                oq3.n(hh3.i(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                throw null;
            }
            map.put(cls2, beVar);
        }
        if (beVarArr.length > 0) {
            this.c = beVarArr[0].a;
        } else {
            this.c = Void.class;
        }
        this.b = Collections.unmodifiableMap(map);
    }

    public void A(n95 n95Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void B();

    public void E(d58 d58Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void F(lv3 lv3Var);

    public abstract void G();

    public abstract void H(a aVar);

    public void a() {
        ((ArrayList) this.c).clear();
        this.b = this.a;
        w();
    }

    @Override // defpackage.q30
    public void d(Object obj) {
        ((ArrayList) this.c).add(this.b);
        this.b = obj;
    }

    public int h() {
        return 1;
    }

    public void i() {
        synchronized (this.a) {
            try {
                cqc cqcVar = (cqc) this.c;
                if (cqcVar != null) {
                    ((dqc) this.b).g(cqcVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.q30
    public void j() {
        ArrayList arrayList = (ArrayList) this.c;
        this.b = arrayList.remove(arrayList.size() - 1);
    }

    @Override // defpackage.bf5
    public void o() {
        ((dqc) this.b).f(new ex3(this, 3), true);
    }

    @Override // defpackage.q30
    public Object p() {
        return this.b;
    }

    public Surface q() {
        throw new UnsupportedOperationException();
    }

    public abstract String r();

    public abstract int s();

    public y0 u() {
        throw new UnsupportedOperationException("Creating keys is not supported.");
    }

    public abstract vq6 v();

    public abstract void w();

    public abstract a x(c51 c51Var);

    public void y(Bitmap bitmap, n95 n95Var, kc3 kc3Var) {
        throw new UnsupportedOperationException();
    }

    public void z(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void C() {
    }

    public void b() {
    }

    public void D(n95 n95Var, boolean z) {
    }

    public g1(dqc dqcVar) {
        this.b = dqcVar;
        this.a = new Object();
    }

    public g1(Object obj) {
        this.a = obj;
        this.c = new ArrayList();
        this.b = obj;
    }
}
