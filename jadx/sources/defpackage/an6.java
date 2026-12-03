package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class an6 extends cn6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cn6 b;

    public /* synthetic */ an6(cn6 cn6Var, int i) {
        this.a = i;
        this.b = cn6Var;
    }

    @Override // defpackage.cn6
    public final Object fromJson(ro6 ro6Var) {
        int i = this.a;
        cn6 cn6Var = this.b;
        switch (i) {
            case 0:
                return cn6Var.fromJson(ro6Var);
            case 1:
                boolean z = ro6Var.e;
                ro6Var.e = true;
                try {
                    return cn6Var.fromJson(ro6Var);
                } finally {
                    ro6Var.e = z;
                }
            default:
                boolean z2 = ro6Var.f;
                ro6Var.f = true;
                try {
                    return cn6Var.fromJson(ro6Var);
                } finally {
                    ro6Var.f = z2;
                }
        }
    }

    @Override // defpackage.cn6
    public final boolean isLenient() {
        int i = this.a;
        cn6 cn6Var = this.b;
        switch (i) {
            case 0:
                return cn6Var.isLenient();
            case 1:
                return true;
            default:
                return cn6Var.isLenient();
        }
    }

    @Override // defpackage.cn6
    public final void toJson(pp6 pp6Var, Object obj) {
        int i = this.a;
        cn6 cn6Var = this.b;
        switch (i) {
            case 0:
                boolean z = pp6Var.g;
                pp6Var.g = true;
                try {
                    cn6Var.toJson(pp6Var, obj);
                    return;
                } finally {
                    pp6Var.g = z;
                }
            case 1:
                boolean z2 = pp6Var.f;
                pp6Var.f = true;
                try {
                    cn6Var.toJson(pp6Var, obj);
                    return;
                } finally {
                    pp6Var.f = z2;
                }
            default:
                cn6Var.toJson(pp6Var, obj);
                return;
        }
    }

    public final String toString() {
        int i = this.a;
        cn6 cn6Var = this.b;
        switch (i) {
            case 0:
                return cn6Var + ".serializeNulls()";
            case 1:
                return cn6Var + ".lenient()";
            default:
                return cn6Var + ".failOnUnknown()";
        }
    }
}
