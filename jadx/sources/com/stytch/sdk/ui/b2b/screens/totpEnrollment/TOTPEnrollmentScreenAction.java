package com.stytch.sdk.ui.b2b.screens.totpEnrollment;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TOTPEnrollmentScreenAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class GoToCodeEntry extends TOTPEnrollmentScreenAction {
        public static final int $stable = 0;
        public static final GoToCodeEntry INSTANCE = new GoToCodeEntry();

        private GoToCodeEntry() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GoToCodeEntry);
        }

        public int hashCode() {
            return -100934917;
        }

        public String toString() {
            return "GoToCodeEntry";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class GoToMFAEnrollment extends TOTPEnrollmentScreenAction {
        public static final int $stable = 0;
        public static final GoToMFAEnrollment INSTANCE = new GoToMFAEnrollment();

        private GoToMFAEnrollment() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GoToMFAEnrollment);
        }

        public int hashCode() {
            return 247609474;
        }

        public String toString() {
            return "GoToMFAEnrollment";
        }
    }

    public /* synthetic */ TOTPEnrollmentScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private TOTPEnrollmentScreenAction() {
    }
}
