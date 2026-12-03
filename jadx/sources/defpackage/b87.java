package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum b87 implements mb6 {
    TF_STEREO(0),
    TF_NO_DTX(1),
    TF_AUTO_GAIN_CONTROL(2),
    TF_ECHO_CANCELLATION(3),
    TF_NOISE_SUPPRESSION(4),
    TF_ENHANCED_NOISE_CANCELLATION(5),
    TF_PRECONNECT_BUFFER(6),
    UNRECOGNIZED(-1);

    public final int a;

    b87(int i) {
        this.a = i;
    }

    public static b87 b(int i) {
        switch (i) {
            case 0:
                return TF_STEREO;
            case 1:
                return TF_NO_DTX;
            case 2:
                return TF_AUTO_GAIN_CONTROL;
            case 3:
                return TF_ECHO_CANCELLATION;
            case 4:
                return TF_NOISE_SUPPRESSION;
            case 5:
                return TF_ENHANCED_NOISE_CANCELLATION;
            case 6:
                return TF_PRECONNECT_BUFFER;
            default:
                return null;
        }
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
