package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum gr4 {
    LAUNCH("launch"),
    FOREGROUND("foreground"),
    AGENT_LOST("agent_lost"),
    ROOM_DISCONNECTED("room_disconnected"),
    /* JADX INFO: Fake field, exist only in values array */
    TRANSPORT_DEAD("transport_dead"),
    USER_RETRY("user_retry"),
    /* JADX INFO: Fake field, exist only in values array */
    WORLD_READY("world_ready"),
    ROOM_DEMAND("room_demand");

    public final String a;

    gr4(String str) {
        this.a = str;
    }
}
