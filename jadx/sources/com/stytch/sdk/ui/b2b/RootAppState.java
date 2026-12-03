package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.common.DeeplinkTokenPair;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.ui.b2b.data.ErrorDetails;
import com.stytch.sdk.ui.b2b.navigation.Route;
import defpackage.ksb;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class RootAppState {
    public static final int $stable = 8;
    private final Route currentRoute;
    private final DeeplinkTokenPair deeplinkTokenPair;
    private final ErrorDetails errorDetails;
    private final boolean isLoading;

    public /* synthetic */ RootAppState(Route route, DeeplinkTokenPair deeplinkTokenPair, boolean z, ErrorDetails errorDetails, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : route, (i & 2) != 0 ? null : deeplinkTokenPair, (i & 4) != 0 ? false : z, (i & 8) != 0 ? new ErrorDetails(null, null, null, 7, null) : errorDetails);
    }

    public static /* synthetic */ RootAppState copy$default(RootAppState rootAppState, Route route, DeeplinkTokenPair deeplinkTokenPair, boolean z, ErrorDetails errorDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            route = rootAppState.currentRoute;
        }
        if ((i & 2) != 0) {
            deeplinkTokenPair = rootAppState.deeplinkTokenPair;
        }
        if ((i & 4) != 0) {
            z = rootAppState.isLoading;
        }
        if ((i & 8) != 0) {
            errorDetails = rootAppState.errorDetails;
        }
        return rootAppState.copy(route, deeplinkTokenPair, z, errorDetails);
    }

    public final Route component1() {
        return this.currentRoute;
    }

    public final DeeplinkTokenPair component2() {
        return this.deeplinkTokenPair;
    }

    public final boolean component3() {
        return this.isLoading;
    }

    public final ErrorDetails component4() {
        return this.errorDetails;
    }

    public final RootAppState copy(Route route, DeeplinkTokenPair deeplinkTokenPair, boolean z, ErrorDetails errorDetails) {
        return new RootAppState(route, deeplinkTokenPair, z, errorDetails);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RootAppState)) {
            return false;
        }
        RootAppState rootAppState = (RootAppState) obj;
        return rg6.d(this.currentRoute, rootAppState.currentRoute) && rg6.d(this.deeplinkTokenPair, rootAppState.deeplinkTokenPair) && this.isLoading == rootAppState.isLoading && rg6.d(this.errorDetails, rootAppState.errorDetails);
    }

    public final Route getCurrentRoute() {
        return this.currentRoute;
    }

    public final DeeplinkTokenPair getDeeplinkTokenPair() {
        return this.deeplinkTokenPair;
    }

    public final ErrorDetails getErrorDetails() {
        return this.errorDetails;
    }

    public int hashCode() {
        Route route = this.currentRoute;
        int iHashCode = (route == null ? 0 : route.hashCode()) * 31;
        DeeplinkTokenPair deeplinkTokenPair = this.deeplinkTokenPair;
        int i = ksb.i((iHashCode + (deeplinkTokenPair == null ? 0 : deeplinkTokenPair.hashCode())) * 31, 31, this.isLoading);
        ErrorDetails errorDetails = this.errorDetails;
        return i + (errorDetails != null ? errorDetails.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "RootAppState(currentRoute=" + this.currentRoute + ", deeplinkTokenPair=" + this.deeplinkTokenPair + ", isLoading=" + this.isLoading + ", errorDetails=" + this.errorDetails + ")";
    }

    public RootAppState(Route route, DeeplinkTokenPair deeplinkTokenPair, boolean z, ErrorDetails errorDetails) {
        this.currentRoute = route;
        this.deeplinkTokenPair = deeplinkTokenPair;
        this.isLoading = z;
        this.errorDetails = errorDetails;
    }

    public RootAppState() {
        this(null, null, false, null, 15, null);
    }
}
