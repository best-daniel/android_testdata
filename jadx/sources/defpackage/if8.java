package defpackage;

import com.squareup.moshi.JsonDataException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class if8 extends cn6 {
    public final cn6 a;

    public if8(cn6 cn6Var) {
        this.a = cn6Var;
    }

    @Override // defpackage.cn6
    public final Object fromJson(ro6 ro6Var) {
        if (ro6Var.C() != qo6.Y) {
            return this.a.fromJson(ro6Var);
        }
        throw new JsonDataException("Unexpected null at ".concat(ro6Var.i()));
    }

    @Override // defpackage.cn6
    public final void toJson(pp6 pp6Var, Object obj) {
        if (obj == null) {
            throw new JsonDataException("Unexpected null at ".concat(pp6Var.l()));
        }
        this.a.toJson(pp6Var, obj);
    }

    public final String toString() {
        return this.a + ".nonNull()";
    }
}
