package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i83 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ lha b;

    public /* synthetic */ i83(lha lhaVar, int i) {
        this.a = i;
        this.b = lhaVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0047  */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        int i = this.a;
        iic iicVar = iic.a;
        lha lhaVar = this.b;
        switch (i) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                lha.P(lhaVar, new yfa(str, str2), null, null, 14);
                return iicVar;
            case 1:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                str3.getClass();
                str4.getClass();
                lha.P(lhaVar, new ffa(str3, str4), lh9.Card, null, 12);
                return iicVar;
            default:
                nh8 nh8Var = (nh8) obj;
                ((Long) obj2).longValue();
                if (lhaVar.o()) {
                    long j = nh8Var.a;
                    if (Float.intBitsToFloat((int) (j >> 32)) >= 0.0f || Math.abs(Float.intBitsToFloat((int) (j >> 32))) < Math.abs(Float.intBitsToFloat((int) (j & 4294967295L)))) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
