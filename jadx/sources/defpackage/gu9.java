package defpackage;

import com.bumptech.glide.load.engine.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gu9 implements xo3, uo3 {
    public volatile j08 X;
    public File Y;
    public hu9 Z;
    public final a a;
    public final vq3 b;
    public int c;
    public int d = -1;
    public rq6 e;
    public List f;
    public int g;

    public gu9(vq3 vq3Var, a aVar) {
        this.b = vq3Var;
        this.a = aVar;
    }

    @Override // defpackage.xo3
    public final boolean c() {
        List list;
        boolean z;
        List list2;
        boolean z2;
        ArrayList arrayListE;
        ArrayList arrayListA = this.b.a();
        if (arrayListA.isEmpty()) {
            return false;
        }
        vq3 vq3Var = this.b;
        rp9 rp9VarA = vq3Var.c.a();
        Class<?> cls = vq3Var.d.getClass();
        Class cls2 = vq3Var.g;
        Class cls3 = vq3Var.k;
        n08 n08Var = rp9VarA.h;
        d48 d48Var = (d48) ((AtomicReference) n08Var.b).getAndSet(null);
        if (d48Var == null) {
            d48Var = new d48(cls, cls2, cls3);
        } else {
            d48Var.a = cls;
            d48Var.b = cls2;
            d48Var.c = cls3;
        }
        synchronized (((q40) n08Var.c)) {
            list = (List) ((q40) n08Var.c).get(d48Var);
        }
        ((AtomicReference) n08Var.b).set(d48Var);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            n08 n08Var2 = rp9VarA.a;
            synchronized (n08Var2) {
                arrayListE = ((b20) n08Var2.b).E(cls);
            }
            int size = arrayListE.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListE.get(i);
                i++;
                ArrayList arrayListD = rp9VarA.c.d((Class) obj, cls2);
                int size2 = arrayListD.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayListD.get(i2);
                    i2++;
                    Class cls4 = (Class) obj2;
                    if (!rp9VarA.f.d(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            z = false;
            n08 n08Var3 = rp9VarA.h;
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            synchronized (((q40) n08Var3.c)) {
                ((q40) n08Var3.c).put(new d48(cls, cls2, cls3), listUnmodifiableList);
            }
            list2 = arrayList;
        } else {
            z = false;
            list2 = list;
        }
        if (list2.isEmpty()) {
            if (File.class.equals(this.b.k)) {
                return z;
            }
            StringBuilder sb = new StringBuilder("Failed to find any load path from ");
            sb.append(this.b.d.getClass());
            Class cls5 = this.b.k;
            sb.append(" to ");
            sb.append(cls5);
            throw new IllegalStateException(sb.toString());
        }
        while (true) {
            List list3 = this.f;
            if (list3 != null && this.g < list3.size()) {
                this.X = null;
                boolean z3 = z;
                while (!z3 && this.g < this.f.size()) {
                    List list4 = this.f;
                    int i3 = this.g;
                    this.g = i3 + 1;
                    k08 k08Var = (k08) list4.get(i3);
                    File file = this.Y;
                    vq3 vq3Var2 = this.b;
                    this.X = k08Var.a(file, vq3Var2.e, vq3Var2.f, vq3Var2.i);
                    if (this.X != null && this.b.c(this.X.c.a()) != null) {
                        this.X.c.c(this.b.o, this);
                        z3 = true;
                    }
                }
                return z3;
            }
            int i4 = this.d + 1;
            this.d = i4;
            if (i4 >= list2.size()) {
                int i5 = this.c + 1;
                this.c = i5;
                if (i5 >= arrayListA.size()) {
                    return z;
                }
                this.d = z ? 1 : 0;
            }
            rq6 rq6Var = (rq6) arrayListA.get(this.c);
            Class cls6 = (Class) list2.get(this.d);
            lcc lccVarE = this.b.e(cls6);
            vq3 vq3Var3 = this.b;
            this.Z = new hu9(vq3Var3.c.a, rq6Var, vq3Var3.n, vq3Var3.e, vq3Var3.f, lccVarE, cls6, vq3Var3.i);
            File fileE = vq3Var3.h.a().e(this.Z);
            this.Y = fileE;
            if (fileE != null) {
                this.e = rq6Var;
                this.f = this.b.c.a().f(fileE);
                z2 = false;
                this.g = 0;
            } else {
                z2 = false;
            }
            z = z2;
        }
    }

    @Override // defpackage.xo3
    public final void cancel() {
        j08 j08Var = this.X;
        if (j08Var != null) {
            j08Var.c.cancel();
        }
    }

    @Override // defpackage.uo3
    public final void d(Exception exc) {
        this.a.b(this.Z, exc, this.X.c, 4);
    }

    @Override // defpackage.uo3
    public final void s(Object obj) {
        this.a.a(this.e, obj, this.X.c, 4, this.Z);
    }
}
