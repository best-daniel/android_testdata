package defpackage;

import androidx.compose.runtime.Composer;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g5b implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ z80 b;
    public final /* synthetic */ int c;

    public /* synthetic */ g5b(z80 z80Var, int i, int i2) {
        this.a = i2;
        this.b = z80Var;
        this.c = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.c;
        z80 z80Var = this.b;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                oye.b(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 1:
                oye.b(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 2:
                jze.b(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 3:
                g1f.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 4:
                i2f.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 5:
                ljb.b(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 6:
                lqb.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 7:
                p6f.c(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 8:
                hnf.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 9:
                t6f.h(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 10:
                a7f.i(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 11:
                j7f.c(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 12:
                knf.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 13:
                m1c.d(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 14:
                p9f.e(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 15:
                vbf.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 16:
                kdf.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 17:
                vqc.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 18:
                vqc.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 19:
                fpd.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 20:
                fpd.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            default:
                nlf.a(z80Var, composer, bc3.h(i2 | 1));
                break;
        }
        return iicVar;
    }
}
