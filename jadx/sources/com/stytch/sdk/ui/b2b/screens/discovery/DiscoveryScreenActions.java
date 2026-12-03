package com.stytch.sdk.ui.b2b.screens.discovery;

import android.app.Activity;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DiscoveryScreenActions {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class CreateOrganization extends DiscoveryScreenActions {
        public static final int $stable = 0;
        public static final CreateOrganization INSTANCE = new CreateOrganization();

        private CreateOrganization() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof CreateOrganization);
        }

        public int hashCode() {
            return 2088682005;
        }

        public String toString() {
            return "CreateOrganization";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class ExchangeSessionForOrganization extends DiscoveryScreenActions {
        public static final int $stable = 0;
        private final String organizationId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExchangeSessionForOrganization(String str) {
            super(null);
            str.getClass();
            this.organizationId = str;
        }

        public static /* synthetic */ ExchangeSessionForOrganization copy$default(ExchangeSessionForOrganization exchangeSessionForOrganization, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = exchangeSessionForOrganization.organizationId;
            }
            return exchangeSessionForOrganization.copy(str);
        }

        public final String component1() {
            return this.organizationId;
        }

        public final ExchangeSessionForOrganization copy(String str) {
            str.getClass();
            return new ExchangeSessionForOrganization(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ExchangeSessionForOrganization) && rg6.d(this.organizationId, ((ExchangeSessionForOrganization) obj).organizationId);
        }

        public final String getOrganizationId() {
            return this.organizationId;
        }

        public int hashCode() {
            return this.organizationId.hashCode();
        }

        public String toString() {
            return oe9.m("ExchangeSessionForOrganization(organizationId=", this.organizationId, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class ResetEverything extends DiscoveryScreenActions {
        public static final int $stable = 0;
        public static final ResetEverything INSTANCE = new ResetEverything();

        private ResetEverything() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetEverything);
        }

        public int hashCode() {
            return -474613412;
        }

        public String toString() {
            return "ResetEverything";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class StartSSO extends DiscoveryScreenActions {
        public static final int $stable = 8;
        private final String connectionId;
        private final Activity context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartSSO(Activity activity, String str) {
            super(null);
            activity.getClass();
            str.getClass();
            this.context = activity;
            this.connectionId = str;
        }

        public static /* synthetic */ StartSSO copy$default(StartSSO startSSO, Activity activity, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                activity = startSSO.context;
            }
            if ((i & 2) != 0) {
                str = startSSO.connectionId;
            }
            return startSSO.copy(activity, str);
        }

        public final Activity component1() {
            return this.context;
        }

        public final String component2() {
            return this.connectionId;
        }

        public final StartSSO copy(Activity activity, String str) {
            activity.getClass();
            str.getClass();
            return new StartSSO(activity, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartSSO)) {
                return false;
            }
            StartSSO startSSO = (StartSSO) obj;
            return rg6.d(this.context, startSSO.context) && rg6.d(this.connectionId, startSSO.connectionId);
        }

        public final String getConnectionId() {
            return this.connectionId;
        }

        public final Activity getContext() {
            return this.context;
        }

        public int hashCode() {
            return this.connectionId.hashCode() + (this.context.hashCode() * 31);
        }

        public String toString() {
            return "StartSSO(context=" + this.context + ", connectionId=" + this.connectionId + ")";
        }
    }

    public /* synthetic */ DiscoveryScreenActions(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DiscoveryScreenActions() {
    }
}
