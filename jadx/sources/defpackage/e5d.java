package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e5d implements bb5 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ oo9 b;
    public final /* synthetic */ cm9 c;
    public final /* synthetic */ oo9 d;
    public final /* synthetic */ oo9 e;

    public /* synthetic */ e5d(cm9 cm9Var, oo9 oo9Var, oo9 oo9Var2, oo9 oo9Var3) {
        this.c = cm9Var;
        this.b = oo9Var;
        this.d = oo9Var2;
        this.e = oo9Var3;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int i = this.a;
        iic iicVar = iic.a;
        oo9 oo9Var = this.e;
        oo9 oo9Var2 = this.d;
        cm9 cm9Var = this.c;
        oo9 oo9Var3 = this.b;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue != 21589) {
                    return iicVar;
                }
                if (jLongValue >= 1) {
                    byte b = cm9Var.readByte();
                    boolean z = (b & 1) == 1;
                    boolean z2 = (b & 2) == 2;
                    boolean z3 = (b & 4) == 4;
                    long j = z ? 5L : 1L;
                    if (z2) {
                        j += 4;
                    }
                    if (z3) {
                        j += 4;
                    }
                    if (jLongValue >= j) {
                        if (z) {
                            oo9Var3.a = Integer.valueOf(cm9Var.c());
                        }
                        if (z2) {
                            oo9Var2.a = Integer.valueOf(cm9Var.c());
                        }
                        if (!z3) {
                            return iicVar;
                        }
                        oo9Var.a = Integer.valueOf(cm9Var.c());
                        return iicVar;
                    }
                    ms4.o("bad zip: extended timestamp extra too short");
                } else {
                    ms4.o("bad zip: extended timestamp extra too short");
                }
                return null;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 != 1) {
                    return iicVar;
                }
                if (oo9Var3.a != null) {
                    ms4.o("bad zip: NTFS extra attribute tag 0x0001 repeated");
                } else {
                    if (jLongValue2 == 24) {
                        oo9Var3.a = Long.valueOf(cm9Var.f());
                        oo9Var2.a = Long.valueOf(cm9Var.f());
                        oo9Var.a = Long.valueOf(cm9Var.f());
                        return iicVar;
                    }
                    ms4.o("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                }
                return null;
        }
    }

    public /* synthetic */ e5d(oo9 oo9Var, cm9 cm9Var, oo9 oo9Var2, oo9 oo9Var3) {
        this.b = oo9Var;
        this.c = cm9Var;
        this.d = oo9Var2;
        this.e = oo9Var3;
    }
}
