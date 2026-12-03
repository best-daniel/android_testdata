package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.ui.b2b.navigation.Route;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetNextRoute implements B2BUIAction {
    public static final int $stable = 8;
    private final Route route;

    public SetNextRoute(Route route) {
        this.route = route;
    }

    public static /* synthetic */ SetNextRoute copy$default(SetNextRoute setNextRoute, Route route, int i, Object obj) {
        if ((i & 1) != 0) {
            route = setNextRoute.route;
        }
        return setNextRoute.copy(route);
    }

    public final Route component1() {
        return this.route;
    }

    public final SetNextRoute copy(Route route) {
        return new SetNextRoute(route);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetNextRoute) && rg6.d(this.route, ((SetNextRoute) obj).route);
    }

    public final Route getRoute() {
        return this.route;
    }

    public int hashCode() {
        Route route = this.route;
        if (route == null) {
            return 0;
        }
        return route.hashCode();
    }

    public String toString() {
        return "SetNextRoute(route=" + this.route + ")";
    }
}
