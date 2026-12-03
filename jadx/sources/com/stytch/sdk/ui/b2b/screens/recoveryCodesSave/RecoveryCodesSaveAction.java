package com.stytch.sdk.ui.b2b.screens.recoveryCodesSave;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RecoveryCodesSaveAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class AcknowledgeSave extends RecoveryCodesSaveAction {
        public static final int $stable = 0;
        public static final AcknowledgeSave INSTANCE = new AcknowledgeSave();

        private AcknowledgeSave() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AcknowledgeSave);
        }

        public int hashCode() {
            return 1411200678;
        }

        public String toString() {
            return "AcknowledgeSave";
        }
    }

    public /* synthetic */ RecoveryCodesSaveAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RecoveryCodesSaveAction() {
    }
}
