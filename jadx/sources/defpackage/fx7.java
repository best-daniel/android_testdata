package defpackage;

import androidx.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fx7 implements mu4 {
    public final mu4 a;
    public final fbc b;

    public fx7(mu4 mu4Var, fbc fbcVar) {
        this.a = mu4Var;
        this.b = fbcVar;
    }

    @Override // defpackage.mu4
    public final fbc a() {
        return this.b;
    }

    @Override // defpackage.mu4
    public final void b(boolean z) {
        this.a.b(z);
    }

    @Override // defpackage.mu4
    public final b c(int i) {
        return this.b.d[this.a.e(i)];
    }

    @Override // defpackage.mu4
    public final void d() {
        this.a.d();
    }

    @Override // defpackage.mu4
    public final int e(int i) {
        return this.a.e(i);
    }

    public final boolean equals(Object obj) {
        if (m(obj) && (obj instanceof fx7)) {
            return this.b.equals(((fx7) obj).b);
        }
        return false;
    }

    @Override // defpackage.mu4
    public final void f() {
        this.a.f();
    }

    @Override // defpackage.mu4
    public final int g() {
        return this.a.g();
    }

    @Override // defpackage.mu4
    public final b h() {
        return this.b.d[this.a.g()];
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.mu4
    public final void i(float f) {
        this.a.i(f);
    }

    @Override // defpackage.mu4
    public final void j() {
        this.a.j();
    }

    @Override // defpackage.mu4
    public final void k() {
        this.a.k();
    }

    @Override // defpackage.mu4
    public final int l(int i) {
        return this.a.l(i);
    }

    @Override // defpackage.mu4
    public final int length() {
        return this.a.length();
    }

    public final boolean m(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fx7) {
            return this.a.equals(((fx7) obj).a);
        }
        return false;
    }
}
