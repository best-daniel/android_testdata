package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum e97 implements mb6 {
    UNKNOWN_REASON(0),
    CLIENT_INITIATED(1),
    DUPLICATE_IDENTITY(2),
    SERVER_SHUTDOWN(3),
    PARTICIPANT_REMOVED(4),
    ROOM_DELETED(5),
    STATE_MISMATCH(6),
    JOIN_FAILURE(7),
    MIGRATION(8),
    SIGNAL_CLOSE(9),
    ROOM_CLOSED(10),
    USER_UNAVAILABLE(11),
    USER_REJECTED(12),
    SIP_TRUNK_FAILURE(13),
    CONNECTION_TIMEOUT(14),
    MEDIA_FAILURE(15),
    AGENT_ERROR(16),
    UNRECOGNIZED(-1);

    public final int a;

    e97(int i) {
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
