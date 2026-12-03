package com.stytch.sdk.ui.b2b.screens.emailConfirmation;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ch0;
import defpackage.px3;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EmailConfirmationScreenState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Loading extends EmailConfirmationScreenState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Loading);
        }

        public int hashCode() {
            return -225656824;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Ready extends EmailConfirmationScreenState {
        public static final int $stable = 0;
        private final int bottomText;
        private final String emailAddress;
        private final int message;
        private final int title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ready(int i, int i2, int i3, String str) {
            super(null);
            str.getClass();
            this.title = i;
            this.message = i2;
            this.bottomText = i3;
            this.emailAddress = str;
        }

        public static /* synthetic */ Ready copy$default(Ready ready, int i, int i2, int i3, String str, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = ready.title;
            }
            if ((i4 & 2) != 0) {
                i2 = ready.message;
            }
            if ((i4 & 4) != 0) {
                i3 = ready.bottomText;
            }
            if ((i4 & 8) != 0) {
                str = ready.emailAddress;
            }
            return ready.copy(i, i2, i3, str);
        }

        public final int component1() {
            return this.title;
        }

        public final int component2() {
            return this.message;
        }

        public final int component3() {
            return this.bottomText;
        }

        public final String component4() {
            return this.emailAddress;
        }

        public final Ready copy(int i, int i2, int i3, String str) {
            str.getClass();
            return new Ready(i, i2, i3, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Ready)) {
                return false;
            }
            Ready ready = (Ready) obj;
            return this.title == ready.title && this.message == ready.message && this.bottomText == ready.bottomText && rg6.d(this.emailAddress, ready.emailAddress);
        }

        public final int getBottomText() {
            return this.bottomText;
        }

        public final String getEmailAddress() {
            return this.emailAddress;
        }

        public final int getMessage() {
            return this.message;
        }

        public final int getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.emailAddress.hashCode() + px3.c(this.bottomText, px3.c(this.message, Integer.hashCode(this.title) * 31, 31), 31);
        }

        public String toString() {
            int i = this.title;
            int i2 = this.message;
            int i3 = this.bottomText;
            String str = this.emailAddress;
            StringBuilder sbN = ch0.n("Ready(title=", i, ", message=", i2, ", bottomText=");
            sbN.append(i3);
            sbN.append(", emailAddress=");
            sbN.append(str);
            sbN.append(")");
            return sbN.toString();
        }
    }

    public /* synthetic */ EmailConfirmationScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EmailConfirmationScreenState() {
    }
}
