package com.stytch.sdk.ui.b2b.screens.emailOTPEntry;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EmailOTPEntryScreenAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Resend extends EmailOTPEntryScreenAction {
        public static final int $stable = 0;
        public static final Resend INSTANCE = new Resend();

        private Resend() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Resend);
        }

        public int hashCode() {
            return 1699545912;
        }

        public String toString() {
            return "Resend";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Submit extends EmailOTPEntryScreenAction {
        public static final int $stable = 0;
        private final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Submit(String str) {
            super(null);
            str.getClass();
            this.code = str;
        }

        public static /* synthetic */ Submit copy$default(Submit submit, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = submit.code;
            }
            return submit.copy(str);
        }

        public final String component1() {
            return this.code;
        }

        public final Submit copy(String str) {
            str.getClass();
            return new Submit(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Submit) && rg6.d(this.code, ((Submit) obj).code);
        }

        public final String getCode() {
            return this.code;
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return oe9.m("Submit(code=", this.code, ")");
        }
    }

    public /* synthetic */ EmailOTPEntryScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EmailOTPEntryScreenAction() {
    }
}
