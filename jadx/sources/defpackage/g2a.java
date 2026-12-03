package defpackage;

import io.livekit.android.rpc.RpcError;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum g2a {
    APPLICATION_ERROR(1500, "Application error in method handler"),
    /* JADX INFO: Fake field, exist only in values array */
    CONNECTION_TIMEOUT(1501, "Connection timeout"),
    /* JADX INFO: Fake field, exist only in values array */
    RESPONSE_TIMEOUT(1502, "Response timeout"),
    /* JADX INFO: Fake field, exist only in values array */
    RECIPIENT_DISCONNECTED(1503, "Recipient disconnected"),
    RESPONSE_PAYLOAD_TOO_LARGE(1504, "Response payload too large"),
    SEND_FAILED(1505, "Failed to send"),
    UNSUPPORTED_METHOD(1400, "Method not supported at destination"),
    /* JADX INFO: Fake field, exist only in values array */
    RECIPIENT_NOT_FOUND(1401, "Recipient not found"),
    /* JADX INFO: Fake field, exist only in values array */
    REQUEST_PAYLOAD_TOO_LARGE(1402, "Request payload too large"),
    /* JADX INFO: Fake field, exist only in values array */
    UNSUPPORTED_SERVER(1403, "RPC not supported by server"),
    UNSUPPORTED_VERSION(1404, "Unsupported RPC version");

    public final int a;
    public final String b;

    g2a(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public static RpcError a(g2a g2aVar, Throwable th, int i) {
        String str = (i & 1) != 0 ? "" : "RPC request stream malformed";
        if ((i & 2) != 0) {
            th = null;
        }
        return new RpcError(g2aVar.a, g2aVar.b, str, th);
    }
}
