package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cy6 {
    public final /* synthetic */ int a;
    public final q58 b;
    public final q58 c;
    public boolean d;
    public Object e;
    public final nz6 f;

    public cy6(int i, int i2, int i3) {
        this.a = i3;
        switch (i3) {
            case 1:
                this.b = j.c(i);
                this.c = j.c(i2);
                this.f = new nz6(i, 30, 100);
                break;
            default:
                this.b = j.c(i);
                this.c = j.c(i2);
                this.f = new nz6(i, 90, 200);
                break;
        }
    }

    public final int a() {
        int i = this.a;
        q58 q58Var = this.b;
        switch (i) {
            case 0:
                break;
        }
        return ((obb) q58Var).k();
    }

    public final int b() {
        int i = this.a;
        q58 q58Var = this.c;
        switch (i) {
            case 0:
                break;
        }
        return ((obb) q58Var).k();
    }

    public final void c(int i, int i2) {
        int i3 = this.a;
        q58 q58Var = this.c;
        nz6 nz6Var = this.f;
        q58 q58Var2 = this.b;
        switch (i3) {
            case 0:
                if (i < 0.0f) {
                    r86.a("Index should be non-negative");
                }
                ((obb) q58Var2).m(i);
                nz6Var.c(i);
                ((obb) q58Var).m(i2);
                break;
            default:
                if (i < 0.0f) {
                    r86.a("Index should be non-negative (" + i + ')');
                }
                ((obb) q58Var2).m(i);
                nz6Var.c(i);
                ((obb) q58Var).m(i2);
                break;
        }
    }
}
