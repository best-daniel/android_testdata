package com.stytch.sdk.common;

import com.stytch.sdk.common.network.CommonApi;
import com.stytch.sdk.common.network.models.Vertical;
import defpackage.dm6;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface StytchClientCommon {
    CommonApi getCommonApi();

    Vertical getExpectedVertical();

    Function1 getOnFinishedInitialization();

    String getSessionToken();

    void logEvent(String str, Map<String, ? extends Object> map, Exception exc);

    dm6 rehydrateSession();

    void setOnFinishedInitialization(Function1 function1);

    void smsAutofillCallback(String str, Integer num);
}
