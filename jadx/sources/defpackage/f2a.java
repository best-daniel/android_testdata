package defpackage;

import io.livekit.android.room.a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f2a implements ye9 {
    public final /* synthetic */ int a;
    public final ye9 b;
    public final t14 c;

    public /* synthetic */ f2a(ye9 ye9Var, t14 t14Var, int i) {
        this.a = i;
        this.b = ye9Var;
        this.c = t14Var;
    }

    @Override // defpackage.ze9
    public final Object get() {
        int i = this.a;
        t14 t14Var = this.c;
        ye9 ye9Var = this.b;
        switch (i) {
            case 0:
                return new e2a((a) ye9Var.get(), (in8) t14Var.get());
            default:
                return new r2a((a) ye9Var.get(), (in8) t14Var.get());
        }
    }
}
