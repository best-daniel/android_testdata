package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ik0 implements ma5 {
    public static final ik0 b = new ik0(0);
    public static final ik0 c = new ik0(1);
    public static final ik0 d = new ik0(2);
    public static final ik0 e = new ik0(3);
    public final /* synthetic */ int a;

    public /* synthetic */ ik0(int i) {
        this.a = i;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return new qv2(tcf.b(1308617531));
            case 1:
                return new qv2(qv2.b);
            case 2:
                return null;
            case 3:
                throw new IllegalStateException("Should not be called");
            default:
                return iic.a;
        }
    }
}
