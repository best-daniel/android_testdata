package com.stytch.sdk.ui.b2c.data;

import com.stytch.sdk.common.StytchResult;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EventState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Authenticated extends EventState {
        public static final int $stable = 0;
        private final StytchResult<Object> result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Authenticated(StytchResult<? extends Object> stytchResult) {
            super(null);
            stytchResult.getClass();
            this.result = stytchResult;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Authenticated copy$default(Authenticated authenticated, StytchResult stytchResult, int i, Object obj) {
            if ((i & 1) != 0) {
                stytchResult = authenticated.result;
            }
            return authenticated.copy(stytchResult);
        }

        public final StytchResult<Object> component1() {
            return this.result;
        }

        public final Authenticated copy(StytchResult<? extends Object> stytchResult) {
            stytchResult.getClass();
            return new Authenticated(stytchResult);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Authenticated) && rg6.d(this.result, ((Authenticated) obj).result);
        }

        public final StytchResult<Object> getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Authenticated(result=" + this.result + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Exit extends EventState {
        public static final int $stable = 0;
        public static final Exit INSTANCE = new Exit();

        private Exit() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Exit);
        }

        public int hashCode() {
            return -945682126;
        }

        public String toString() {
            return "Exit";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class NavigationRequested extends EventState {
        public static final int $stable = 0;
        private final NavigationRoute navigationRoute;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigationRequested(NavigationRoute navigationRoute) {
            super(null);
            navigationRoute.getClass();
            this.navigationRoute = navigationRoute;
        }

        public static /* synthetic */ NavigationRequested copy$default(NavigationRequested navigationRequested, NavigationRoute navigationRoute, int i, Object obj) {
            if ((i & 1) != 0) {
                navigationRoute = navigationRequested.navigationRoute;
            }
            return navigationRequested.copy(navigationRoute);
        }

        public final NavigationRoute component1() {
            return this.navigationRoute;
        }

        public final NavigationRequested copy(NavigationRoute navigationRoute) {
            navigationRoute.getClass();
            return new NavigationRequested(navigationRoute);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NavigationRequested) && rg6.d(this.navigationRoute, ((NavigationRequested) obj).navigationRoute);
        }

        public final NavigationRoute getNavigationRoute() {
            return this.navigationRoute;
        }

        public int hashCode() {
            return this.navigationRoute.hashCode();
        }

        public String toString() {
            return "NavigationRequested(navigationRoute=" + this.navigationRoute + ")";
        }
    }

    public /* synthetic */ EventState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EventState() {
    }
}
