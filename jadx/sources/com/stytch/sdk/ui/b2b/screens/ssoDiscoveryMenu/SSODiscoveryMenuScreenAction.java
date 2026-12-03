package com.stytch.sdk.ui.b2b.screens.ssoDiscoveryMenu;

import android.app.Activity;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SSODiscoveryMenuScreenAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class ResetEverything extends SSODiscoveryMenuScreenAction {
        public static final int $stable = 0;
        public static final ResetEverything INSTANCE = new ResetEverything();

        private ResetEverything() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetEverything);
        }

        public int hashCode() {
            return -307089317;
        }

        public String toString() {
            return "ResetEverything";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class SSOStart extends SSODiscoveryMenuScreenAction {
        public static final int $stable = 8;
        private final Activity activity;
        private final String connectionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SSOStart(Activity activity, String str) {
            super(null);
            activity.getClass();
            str.getClass();
            this.activity = activity;
            this.connectionId = str;
        }

        public static /* synthetic */ SSOStart copy$default(SSOStart sSOStart, Activity activity, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                activity = sSOStart.activity;
            }
            if ((i & 2) != 0) {
                str = sSOStart.connectionId;
            }
            return sSOStart.copy(activity, str);
        }

        public final Activity component1() {
            return this.activity;
        }

        public final String component2() {
            return this.connectionId;
        }

        public final SSOStart copy(Activity activity, String str) {
            activity.getClass();
            str.getClass();
            return new SSOStart(activity, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SSOStart)) {
                return false;
            }
            SSOStart sSOStart = (SSOStart) obj;
            return rg6.d(this.activity, sSOStart.activity) && rg6.d(this.connectionId, sSOStart.connectionId);
        }

        public final Activity getActivity() {
            return this.activity;
        }

        public final String getConnectionId() {
            return this.connectionId;
        }

        public int hashCode() {
            return this.connectionId.hashCode() + (this.activity.hashCode() * 31);
        }

        public String toString() {
            return "SSOStart(activity=" + this.activity + ", connectionId=" + this.connectionId + ")";
        }
    }

    public /* synthetic */ SSODiscoveryMenuScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SSODiscoveryMenuScreenAction() {
    }
}
