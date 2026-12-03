package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fv0 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ wg b;
    public final /* synthetic */ Modifier c;
    public final /* synthetic */ int d;

    public /* synthetic */ fv0(int i, int i2, wg wgVar, Modifier modifier) {
        this.a = i2;
        this.b = wgVar;
        this.c = modifier;
        this.d = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.d;
        Modifier modifier = this.c;
        wg wgVar = this.b;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                yv0.e(wgVar, modifier, composer, bc3.h(i2 | 1));
                break;
            default:
                yv0.m(wgVar, modifier, composer, bc3.h(i2 | 1));
                break;
        }
        return iicVar;
    }
}
