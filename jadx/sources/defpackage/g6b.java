package defpackage;

import java.util.Collections;
import java.util.List;
import livekit.org.webrtc.PeerConnection;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g6b {
    public static PeerConnection.IceServer a(String str) {
        List listSingletonList = Collections.singletonList(str);
        if (listSingletonList != null && !listSingletonList.isEmpty()) {
            return new PeerConnection.IceServer((String) listSingletonList.get(0), listSingletonList, "", "", null, null);
        }
        oq3.n("urls == null || urls.isEmpty(): ".concat(String.valueOf(listSingletonList)));
        return null;
    }
}
