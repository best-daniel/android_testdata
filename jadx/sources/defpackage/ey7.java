package defpackage;

import android.media.ImageReader;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ey7 implements m46, o75 {
    public final ArrayList A1;
    public Executor X;
    public final LongSparseArray Y;
    public final LongSparseArray Z;
    public final Object a;
    public final kc1 b;
    public int c;
    public final x95 d;
    public boolean e;
    public final s7b f;
    public l46 g;
    public int y1;
    public final ArrayList z1;

    public ey7(int i, int i2, int i3, int i4) {
        s7b s7bVar = new s7b(ImageReader.newInstance(i, i2, i3, i4));
        this.a = new Object();
        this.b = new kc1(this, 2);
        this.c = 0;
        this.d = new x95(this, 17);
        this.e = false;
        this.Y = new LongSparseArray();
        this.Z = new LongSparseArray();
        this.A1 = new ArrayList();
        this.f = s7bVar;
        this.y1 = 0;
        this.z1 = new ArrayList(v());
    }

    @Override // defpackage.o75
    public final void a(p75 p75Var) {
        synchronized (this.a) {
            c(p75Var);
        }
    }

    @Override // defpackage.m46
    public final h46 b() {
        synchronized (this.a) {
            try {
                if (this.z1.isEmpty()) {
                    return null;
                }
                if (this.y1 >= this.z1.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (int i2 = 0; i2 < this.z1.size() - 1; i2++) {
                    if (!this.A1.contains(this.z1.get(i2))) {
                        arrayList.add((h46) this.z1.get(i2));
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((h46) obj).close();
                }
                int size2 = this.z1.size();
                ArrayList arrayList2 = this.z1;
                this.y1 = size2;
                h46 h46Var = (h46) arrayList2.get(size2 - 1);
                this.A1.add(h46Var);
                return h46Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(p75 p75Var) {
        synchronized (this.a) {
            try {
                int iIndexOf = this.z1.indexOf(p75Var);
                if (iIndexOf >= 0) {
                    this.z1.remove(iIndexOf);
                    int i = this.y1;
                    if (iIndexOf <= i) {
                        this.y1 = i - 1;
                    }
                }
                this.A1.remove(p75Var);
                if (this.c > 0) {
                    e(this.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.m46
    public final void close() {
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.z1);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((h46) obj).close();
                }
                this.z1.clear();
                this.f.close();
                this.e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(r2b r2bVar) {
        l46 l46Var;
        Executor executor;
        synchronized (this.a) {
            try {
                if (this.z1.size() < v()) {
                    r2bVar.a(this);
                    this.z1.add(r2bVar);
                    l46Var = this.g;
                    executor = this.X;
                } else {
                    s9f.g("TAG", "Maximum image number reached.");
                    r2bVar.close();
                    l46Var = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (l46Var != null) {
            if (executor != null) {
                executor.execute(new dn7(7, this, l46Var));
            } else {
                l46Var.g(this);
            }
        }
    }

    public final void e(m46 m46Var) {
        h46 h46VarW;
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                int size = this.Z.size() + this.z1.size();
                if (size >= m46Var.v()) {
                    s9f.g("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        h46VarW = m46Var.w();
                        if (h46VarW != null) {
                            this.c--;
                            size++;
                            this.Z.put(h46VarW.T().g(), h46VarW);
                            g();
                        }
                    } catch (IllegalStateException e) {
                        if (s9f.n(3, "MetadataImageReader")) {
                            Log.d("MetadataImageReader", "Failed to acquire next image.", e);
                        }
                        h46VarW = null;
                    }
                    if (h46VarW == null || this.c <= 0) {
                        break;
                    }
                } while (size < m46Var.v());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.m46
    public final int f() {
        int iF;
        synchronized (this.a) {
            iF = this.f.f();
        }
        return iF;
    }

    public final void g() {
        synchronized (this.a) {
            try {
                for (int size = this.Y.size() - 1; size >= 0; size--) {
                    v36 v36Var = (v36) this.Y.valueAt(size);
                    long jG = v36Var.g();
                    h46 h46Var = (h46) this.Z.get(jG);
                    if (h46Var != null) {
                        this.Z.remove(jG);
                        this.Y.removeAt(size);
                        d(new r2b(h46Var, null, v36Var));
                    }
                }
                h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.m46
    public final int getHeight() {
        int height;
        synchronized (this.a) {
            height = this.f.getHeight();
        }
        return height;
    }

    @Override // defpackage.m46
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.a) {
            surface = this.f.getSurface();
        }
        return surface;
    }

    @Override // defpackage.m46
    public final int getWidth() {
        int width;
        synchronized (this.a) {
            width = this.f.getWidth();
        }
        return width;
    }

    public final void h() {
        synchronized (this.a) {
            try {
                if (this.Z.size() != 0 && this.Y.size() != 0) {
                    long jKeyAt = this.Z.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.Y.keyAt(0);
                    frf.b(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.Z.size() - 1; size >= 0; size--) {
                            if (this.Z.keyAt(size) < jKeyAt2) {
                                ((h46) this.Z.valueAt(size)).close();
                                this.Z.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.Y.size() - 1; size2 >= 0; size2--) {
                            if (this.Y.keyAt(size2) < jKeyAt) {
                                this.Y.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.m46
    public final void i() {
        synchronized (this.a) {
            this.f.i();
            this.g = null;
            this.X = null;
            this.c = 0;
        }
    }

    @Override // defpackage.m46
    public final void r(l46 l46Var, Executor executor) {
        synchronized (this.a) {
            l46Var.getClass();
            this.g = l46Var;
            executor.getClass();
            this.X = executor;
            this.f.r(this.d, executor);
        }
    }

    @Override // defpackage.m46
    public final int v() {
        int iV;
        synchronized (this.a) {
            iV = this.f.v();
        }
        return iV;
    }

    @Override // defpackage.m46
    public final h46 w() {
        synchronized (this.a) {
            try {
                if (this.z1.isEmpty()) {
                    return null;
                }
                if (this.y1 >= this.z1.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.z1;
                int i = this.y1;
                this.y1 = i + 1;
                h46 h46Var = (h46) arrayList.get(i);
                this.A1.add(h46Var);
                return h46Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
