package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public enum f0e implements pyd {
    /* JADX INFO: Fake field, exist only in values array */
    WIDGET_TYPE_UNSPECIFIED(0),
    PLACE_DETAILS(1),
    PLACE_LIST(2),
    PLACE_AUTOCOMPLETE(3),
    /* JADX INFO: Fake field, exist only in values array */
    ELEVATION(4),
    ADVANCED_PLACE_DETAILS(6),
    ADVANCED_PLACE_SEARCH(7),
    /* JADX INFO: Fake field, exist only in values array */
    ADVANCED_PLACE_LIST(8),
    /* JADX INFO: Fake field, exist only in values array */
    INTERNAL_PLACE_DETAILS(5),
    /* JADX INFO: Fake field, exist only in values array */
    INTERNAL_PLACE_DETAILS_EMBED(9),
    /* JADX INFO: Fake field, exist only in values array */
    INTERNAL_PLACE_DETAILS_MAP2D(10),
    UNRECOGNIZED(-1);

    public final int a;

    f0e(int i) {
        this.a = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.a);
    }

    @Override // defpackage.pyd
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.a;
        }
        uyd.a();
        throw null;
    }
}
