package defpackage;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.common.network.models.LUDSRequirements;
import com.stytch.sdk.ui.shared.components.LUDSIndicatorKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bg5 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bg5(boolean z, z23 z23Var, int i) {
        this.a = 2;
        this.b = z;
        this.d = z23Var;
        this.c = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.c;
        Object obj3 = this.d;
        boolean z = this.b;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                uhd.c((n08) obj3, z, (Composer) obj, bc3.h(i2 | 1));
                return iicVar;
            case 1:
                return LUDSIndicatorKt.LUDSIndicator$lambda$4((LUDSRequirements) obj3, z, i2, (Composer) obj, ((Integer) obj2).intValue());
            case 2:
                ((Integer) obj2).getClass();
                hn7.a(z, (z23) obj3, (Composer) obj, bc3.h(i2 | 1));
                return iicVar;
            default:
                ((Integer) obj2).getClass();
                grf.a(z, (bb5) obj3, (Composer) obj, bc3.h(1), i2);
                return iicVar;
        }
    }

    public /* synthetic */ bg5(Object obj, boolean z, int i, int i2) {
        this.a = i2;
        this.d = obj;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ bg5(boolean z, bb5 bb5Var, int i, int i2) {
        this.a = 3;
        this.b = z;
        this.d = bb5Var;
        this.c = i2;
    }
}
