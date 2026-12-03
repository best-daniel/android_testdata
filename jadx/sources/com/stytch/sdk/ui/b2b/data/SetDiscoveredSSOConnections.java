package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.b2b.network.models.SSOActiveConnection;
import defpackage.ih1;
import defpackage.rg6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetDiscoveredSSOConnections implements B2BUIAction {
    public static final int $stable = 8;
    private final List<SSOActiveConnection> connections;

    public SetDiscoveredSSOConnections(List<SSOActiveConnection> list) {
        list.getClass();
        this.connections = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SetDiscoveredSSOConnections copy$default(SetDiscoveredSSOConnections setDiscoveredSSOConnections, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = setDiscoveredSSOConnections.connections;
        }
        return setDiscoveredSSOConnections.copy(list);
    }

    public final List<SSOActiveConnection> component1() {
        return this.connections;
    }

    public final SetDiscoveredSSOConnections copy(List<SSOActiveConnection> list) {
        list.getClass();
        return new SetDiscoveredSSOConnections(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetDiscoveredSSOConnections) && rg6.d(this.connections, ((SetDiscoveredSSOConnections) obj).connections);
    }

    public final List<SSOActiveConnection> getConnections() {
        return this.connections;
    }

    public int hashCode() {
        return this.connections.hashCode();
    }

    public String toString() {
        return ih1.i("SetDiscoveredSSOConnections(connections=", ")", this.connections);
    }
}
