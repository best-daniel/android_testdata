package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.ui.b2b.navigation.Route;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetPostAuthScreen implements B2BUIAction {
    public static final int $stable = 8;
    private final Route route;

    public SetPostAuthScreen(Route route) {
        route.getClass();
        this.route = route;
    }

    public static /* synthetic */ SetPostAuthScreen copy$default(SetPostAuthScreen setPostAuthScreen, Route route, int i, Object obj) {
        if ((i & 1) != 0) {
            route = setPostAuthScreen.route;
        }
        return setPostAuthScreen.copy(route);
    }

    public final Route component1() {
        return this.route;
    }

    public final SetPostAuthScreen copy(Route route) {
        route.getClass();
        return new SetPostAuthScreen(route);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetPostAuthScreen) && rg6.d(this.route, ((SetPostAuthScreen) obj).route);
    }

    public final Route getRoute() {
        return this.route;
    }

    public int hashCode() {
        return this.route.hashCode();
    }

    public String toString() {
        return "SetPostAuthScreen(route=" + this.route + ")";
    }
}
