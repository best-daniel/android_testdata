package defpackage;

import android.media.AudioAttributes;
import android.os.Build;
import io.livekit.android.room.a;
import io.livekit.android.room.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fe0 implements ye9 {
    public final /* synthetic */ int a;
    public final ze9 b;
    public final ye9 c;
    public final ye9 d;

    public fe0(tx3 tx3Var, ge0 ge0Var, ye9 ye9Var, ye9 ye9Var2) {
        this.a = 1;
        this.b = ge0Var;
        this.c = ye9Var;
        this.d = ye9Var2;
    }

    @Override // defpackage.ze9
    public final Object get() {
        int i = this.a;
        ze9 ze9Var = this.b;
        ye9 ye9Var = this.d;
        ye9 ye9Var2 = this.c;
        switch (i) {
            case 0:
                de0 de0Var = (de0) ((bp8) ye9Var).get();
                AudioAttributes audioAttributes = (AudioAttributes) ((pm7) ((ge0) ze9Var).get()).a;
                if (de0Var != null) {
                    return de0Var;
                }
                Object obj = ye9Var2.get();
                qf0 qf0Var = (qf0) obj;
                qf0Var.g = 3;
                qf0Var.j = audioAttributes.getContentType();
                qf0Var.i = audioAttributes.getUsage();
                obj.getClass();
                return (de0) obj;
            case 1:
                boolean zBooleanValue = Boolean.TRUE.booleanValue();
                ((ge0) ze9Var).get();
                tt2 tt2Var = (tt2) ye9Var2.get();
                tt2Var.getClass();
                if (zBooleanValue || Build.VERSION.SDK_INT < 30) {
                    return new mf8();
                }
                Object obj2 = ye9Var.get();
                tt2Var.a(new ee0((kx2) obj2, 0));
                obj2.getClass();
                return (jx2) obj2;
            default:
                d dVar = (d) ye9Var2.get();
                yv8 yv8Var = (yv8) ((ge0) ye9Var).b;
                fv3 fv3Var = q84.a;
                ut3 ut3Var = ut3.c;
                erf.b(ut3Var);
                return new a(dVar, yv8Var, ut3Var, (al9) ze9Var.get(), j48.d);
        }
    }

    public /* synthetic */ fe0(ye9 ye9Var, ye9 ye9Var2, ze9 ze9Var, int i) {
        this.a = i;
        this.c = ye9Var;
        this.d = ye9Var2;
        this.b = ze9Var;
    }
}
