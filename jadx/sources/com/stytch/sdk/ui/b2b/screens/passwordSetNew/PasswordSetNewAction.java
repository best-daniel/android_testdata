package com.stytch.sdk.ui.b2b.screens.passwordSetNew;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PasswordSetNewAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class ResetByEmailStart extends PasswordSetNewAction {
        public static final int $stable = 0;
        public static final ResetByEmailStart INSTANCE = new ResetByEmailStart();

        private ResetByEmailStart() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetByEmailStart);
        }

        public int hashCode() {
            return -1161165159;
        }

        public String toString() {
            return "ResetByEmailStart";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class ResetEverything extends PasswordSetNewAction {
        public static final int $stable = 0;
        public static final ResetEverything INSTANCE = new ResetEverything();

        private ResetEverything() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetEverything);
        }

        public int hashCode() {
            return 319536751;
        }

        public String toString() {
            return "ResetEverything";
        }
    }

    public /* synthetic */ PasswordSetNewAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PasswordSetNewAction() {
    }
}
