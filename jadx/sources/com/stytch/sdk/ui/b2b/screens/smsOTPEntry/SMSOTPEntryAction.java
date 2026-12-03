package com.stytch.sdk.ui.b2b.screens.smsOTPEntry;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ih1;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SMSOTPEntryAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Authenticate extends SMSOTPEntryAction {
        public static final int $stable = 0;
        private final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Authenticate(String str) {
            super(null);
            str.getClass();
            this.code = str;
        }

        public static /* synthetic */ Authenticate copy$default(Authenticate authenticate, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = authenticate.code;
            }
            return authenticate.copy(str);
        }

        public final String component1() {
            return this.code;
        }

        public final Authenticate copy(String str) {
            str.getClass();
            return new Authenticate(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Authenticate) && rg6.d(this.code, ((Authenticate) obj).code);
        }

        public final String getCode() {
            return this.code;
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return oe9.m("Authenticate(code=", this.code, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class GoToSMSEnrollment extends SMSOTPEntryAction {
        public static final int $stable = 0;
        public static final GoToSMSEnrollment INSTANCE = new GoToSMSEnrollment();

        private GoToSMSEnrollment() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GoToSMSEnrollment);
        }

        public int hashCode() {
            return -1060674357;
        }

        public String toString() {
            return "GoToSMSEnrollment";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Send extends SMSOTPEntryAction {
        public static final int $stable = 0;
        private final boolean isEnrolling;

        public Send(boolean z) {
            super(null);
            this.isEnrolling = z;
        }

        public static /* synthetic */ Send copy$default(Send send, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = send.isEnrolling;
            }
            return send.copy(z);
        }

        public final boolean component1() {
            return this.isEnrolling;
        }

        public final Send copy(boolean z) {
            return new Send(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Send) && this.isEnrolling == ((Send) obj).isEnrolling;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isEnrolling);
        }

        public final boolean isEnrolling() {
            return this.isEnrolling;
        }

        public String toString() {
            return ih1.j("Send(isEnrolling=", ")", this.isEnrolling);
        }
    }

    public /* synthetic */ SMSOTPEntryAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SMSOTPEntryAction() {
    }
}
