package com.stytch.sdk.ui.b2b.screens.recoveryCodesEntry;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RecoveryCodesEntryAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Recover extends RecoveryCodesEntryAction {
        public static final int $stable = 0;
        private final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Recover(String str) {
            super(null);
            str.getClass();
            this.code = str;
        }

        public static /* synthetic */ Recover copy$default(Recover recover, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recover.code;
            }
            return recover.copy(str);
        }

        public final String component1() {
            return this.code;
        }

        public final Recover copy(String str) {
            str.getClass();
            return new Recover(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Recover) && rg6.d(this.code, ((Recover) obj).code);
        }

        public final String getCode() {
            return this.code;
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return oe9.m("Recover(code=", this.code, ")");
        }
    }

    public /* synthetic */ RecoveryCodesEntryAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RecoveryCodesEntryAction() {
    }
}
