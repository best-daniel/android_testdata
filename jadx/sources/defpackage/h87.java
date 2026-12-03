package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum h87 implements mb6 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(0),
    /* JADX INFO: Fake field, exist only in values array */
    JS(1),
    /* JADX INFO: Fake field, exist only in values array */
    SWIFT(2),
    ANDROID(3),
    /* JADX INFO: Fake field, exist only in values array */
    FLUTTER(4),
    /* JADX INFO: Fake field, exist only in values array */
    GO(5),
    /* JADX INFO: Fake field, exist only in values array */
    UNITY(6),
    /* JADX INFO: Fake field, exist only in values array */
    REACT_NATIVE(7),
    /* JADX INFO: Fake field, exist only in values array */
    RUST(8),
    /* JADX INFO: Fake field, exist only in values array */
    PYTHON(9),
    /* JADX INFO: Fake field, exist only in values array */
    CPP(10),
    /* JADX INFO: Fake field, exist only in values array */
    UNITY_WEB(11),
    /* JADX INFO: Fake field, exist only in values array */
    NODE(12),
    /* JADX INFO: Fake field, exist only in values array */
    UNREAL(13),
    /* JADX INFO: Fake field, exist only in values array */
    ESP32(14),
    UNRECOGNIZED(-1);

    public final int a;

    h87(int i) {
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
