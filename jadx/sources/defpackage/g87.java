package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public enum g87 implements mb6 {
    CAP_UNUSED(0),
    CAP_PACKET_TRAILER(1),
    UNRECOGNIZED(-1);

    public final int a;

    g87(int i) {
        this.a = i;
    }

    @Override // defpackage.mb6
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.a;
        }
        oq3.n("Can't get the number of an unknown enum value.");
        return 0;
    }
}
