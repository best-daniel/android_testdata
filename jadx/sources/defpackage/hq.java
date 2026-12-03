package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hq implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Modifier b;
    public final /* synthetic */ z23 c;
    public final /* synthetic */ int d;

    public /* synthetic */ hq(Modifier modifier, z23 z23Var, int i, int i2) {
        this.a = 5;
        this.b = modifier;
        this.c = z23Var;
        this.d = i2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.d;
        z23 z23Var = this.c;
        Modifier modifier = this.b;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                lad.a(modifier, z23Var, composer, bc3.h(i2 | 1));
                break;
            case 1:
                lad.b(modifier, z23Var, composer, bc3.h(i2 | 1));
                break;
            case 2:
                cw3.d(modifier, z23Var, composer, bc3.h(i2 | 1));
                break;
            case 3:
                upf.b(modifier, z23Var, composer, bc3.h(i2 | 1));
                break;
            case 4:
                upf.a(modifier, z23Var, composer, bc3.h(i2 | 1));
                break;
            default:
                jve.b(modifier, z23Var, composer, bc3.h(49), i2);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ hq(Modifier modifier, z23 z23Var, int i, int i2, byte b) {
        this.a = i2;
        this.b = modifier;
        this.c = z23Var;
        this.d = i;
    }
}
