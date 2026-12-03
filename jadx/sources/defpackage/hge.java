package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public enum hge implements y9e {
    SUBCHANNEL_SHUTDOWN("subchannel shutdown"),
    /* JADX INFO: Fake field, exist only in values array */
    CONNECTION_RESET("connection reset"),
    /* JADX INFO: Fake field, exist only in values array */
    CONNECTION_TIMED_OUT("connection timed out"),
    /* JADX INFO: Fake field, exist only in values array */
    CONNECTION_ABORTED("connection aborted"),
    /* JADX INFO: Fake field, exist only in values array */
    SOCKET_ERROR("socket error"),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN("unknown");

    public final String a;

    hge(String str) {
        this.a = str;
    }

    @Override // defpackage.y9e
    public final String zza() {
        return this.a;
    }
}
