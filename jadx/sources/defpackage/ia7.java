package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum ia7 implements mb6 {
    SE_UNKNOWN(0),
    SE_CODEC_UNSUPPORTED(1),
    SE_TRACK_NOTFOUND(2),
    UNRECOGNIZED(-1);

    public final int a;

    ia7(int i) {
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
