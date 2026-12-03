package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e15 {
    public boolean c;
    public int e;
    public long h;
    public final c15 i;
    public d15 a = new d15();
    public d15 b = new d15();
    public long d = -9223372036854775807L;
    public float f = -1.0f;
    public float g = -1.0f;

    public e15(c15 c15Var) {
        this.i = c15Var;
    }

    public final long a() {
        if (!this.a.a()) {
            return -9223372036854775807L;
        }
        d15 d15Var = this.a;
        long j = d15Var.e;
        if (j == 0) {
            return 0L;
        }
        return d15Var.f / j;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    public final void b(long j) {
        if (j == this.d) {
            return;
        }
        this.h++;
        this.a.b(j);
        if (this.a.a()) {
            this.c = false;
        } else if (this.d != -9223372036854775807L) {
            if (this.c) {
                d15 d15Var = this.b;
                long j2 = d15Var.d;
                if (j2 == 0 ? false : d15Var.g[(int) ((j2 - 1) % 15)]) {
                    this.b.c();
                    this.b.b(this.d);
                }
            } else {
                this.b.c();
                this.b.b(this.d);
            }
            this.c = true;
            this.b.b(j);
        }
        if (this.c && this.b.a()) {
            d15 d15Var2 = this.a;
            this.a = this.b;
            this.b = d15Var2;
            this.c = false;
        }
        this.d = j;
        this.e = this.a.a() ? 0 : this.e + 1;
        c();
    }

    public final void c() {
        float f;
        boolean zA = this.a.a();
        if (zA) {
            d15 d15Var = this.a;
            long j = d15Var.e;
            f = (float) (1.0E9d / (j != 0 ? d15Var.f / j : 0L));
        } else {
            f = this.f;
        }
        float f2 = this.g;
        if (f == f2) {
            return;
        }
        if (f != -1.0f && f2 != -1.0f) {
            if (Math.abs(f - f2) < ((!zA || this.a.f < 5000000000L) ? 1.0f : 0.1f)) {
                return;
            }
        } else if (f == -1.0f && this.e < 30) {
            return;
        }
        this.g = f;
        this.i.d(f);
    }
}
