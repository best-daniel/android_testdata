package com.stytch.sdk.ui.b2b.screens.emailOTPEntry;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;
import defpackage.su;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class EmailOTPEntryScreenState {
    public static final int $stable = 0;
    private final Integer errorMessage;
    private final su recipientFormatted;

    public EmailOTPEntryScreenState(su suVar, Integer num) {
        suVar.getClass();
        this.recipientFormatted = suVar;
        this.errorMessage = num;
    }

    public static /* synthetic */ EmailOTPEntryScreenState copy$default(EmailOTPEntryScreenState emailOTPEntryScreenState, su suVar, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            suVar = emailOTPEntryScreenState.recipientFormatted;
        }
        if ((i & 2) != 0) {
            num = emailOTPEntryScreenState.errorMessage;
        }
        return emailOTPEntryScreenState.copy(suVar, num);
    }

    public final su component1() {
        return this.recipientFormatted;
    }

    public final Integer component2() {
        return this.errorMessage;
    }

    public final EmailOTPEntryScreenState copy(su suVar, Integer num) {
        suVar.getClass();
        return new EmailOTPEntryScreenState(suVar, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmailOTPEntryScreenState)) {
            return false;
        }
        EmailOTPEntryScreenState emailOTPEntryScreenState = (EmailOTPEntryScreenState) obj;
        return rg6.d(this.recipientFormatted, emailOTPEntryScreenState.recipientFormatted) && rg6.d(this.errorMessage, emailOTPEntryScreenState.errorMessage);
    }

    public final Integer getErrorMessage() {
        return this.errorMessage;
    }

    public final su getRecipientFormatted() {
        return this.recipientFormatted;
    }

    public int hashCode() {
        int iHashCode = this.recipientFormatted.hashCode() * 31;
        Integer num = this.errorMessage;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        su suVar = this.recipientFormatted;
        return "EmailOTPEntryScreenState(recipientFormatted=" + ((Object) suVar) + ", errorMessage=" + this.errorMessage + ")";
    }

    public /* synthetic */ EmailOTPEntryScreenState(su suVar, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(suVar, (i & 2) != 0 ? null : num);
    }
}
