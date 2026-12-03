package defpackage;

import androidx.compose.runtime.j;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bg1 {
    public static final z9a g = new z9a(new vg(3, 0), new tq0(15));
    public final y68 c;
    public final y68 a = j.f(Boolean.FALSE);
    public final y68 b = j.f(jf1.NO_MOVEMENT_YET);
    public final y68 d = j.f(null);
    public final y68 e = j.f(null);
    public final y68 f = j.f(null);

    public bg1(CameraPosition cameraPosition) {
        this.c = j.f(cameraPosition);
    }

    public final void a(pm7 pm7Var) {
        synchronized (iic.a) {
            try {
                eh5 eh5Var = (eh5) ((tbb) this.d).getValue();
                ((tbb) this.f).setValue(null);
                if (eh5Var == null) {
                    ag1 ag1Var = new ag1(pm7Var);
                    ((tbb) this.e).setValue(ag1Var);
                } else {
                    eh5Var.c(pm7Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(eh5 eh5Var) {
        synchronized (iic.a) {
            try {
                if (((eh5) ((tbb) this.d).getValue()) == null && eh5Var == null) {
                    return;
                }
                if (((eh5) ((tbb) this.d).getValue()) != null && eh5Var != null) {
                    throw new IllegalStateException("CameraPositionState may only be associated with one GoogleMap at a time");
                }
                ((tbb) this.d).setValue(eh5Var);
                if (eh5Var == null) {
                    ((tbb) this.a).setValue(Boolean.FALSE);
                } else {
                    eh5Var.c(p2f.e((CameraPosition) ((tbb) this.c).getValue()));
                }
                ag1 ag1Var = (ag1) ((tbb) this.e).getValue();
                if (ag1Var != null) {
                    ((tbb) this.e).setValue(null);
                    pm7 pm7Var = ag1Var.a;
                    if (eh5Var != null) {
                        eh5Var.c(pm7Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
