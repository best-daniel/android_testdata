package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.UpdatePhoneNumberState;
import com.stytch.sdk.ui.shared.data.PhoneNumberState;
import defpackage.zkb;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseUpdateMemberPhoneNumber {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final zkb state;

    public UseUpdateMemberPhoneNumber(zkb zkbVar, Function1 function1) {
        zkbVar.getClass();
        function1.getClass();
        this.state = zkbVar;
        this.dispatch = function1;
    }

    public final void invoke(String str, String str2) {
        Function1 function1 = this.dispatch;
        PhoneNumberState phoneNumberState = ((B2BUIState) this.state.getValue()).getPhoneNumberState();
        if (str == null) {
            str = ((B2BUIState) this.state.getValue()).getPhoneNumberState().getCountryCode();
        }
        String str3 = str;
        if (str2 == null) {
            str2 = ((B2BUIState) this.state.getValue()).getPhoneNumberState().getPhoneNumber();
        }
        function1.invoke(new UpdatePhoneNumberState(PhoneNumberState.copy$default(phoneNumberState, str3, str2, null, null, 12, null)));
    }
}
