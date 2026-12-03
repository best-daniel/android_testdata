package com.stytch.sdk.common.events;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.InfoHeaderModel;
import com.stytch.sdk.common.network.models.NoResponseData;
import defpackage.g8a;
import defpackage.jf3;
import java.util.Date;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface EventsAPI {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object logEvent$default(EventsAPI eventsAPI, String str, String str2, String str3, Date date, String str4, String str5, InfoHeaderModel infoHeaderModel, Map map, Exception exc, jf3 jf3Var, int i, Object obj) {
            if (obj != null) {
                g8a.r("Super calls with default arguments not supported in this target, function: logEvent");
                return null;
            }
            if ((i & 128) != 0) {
                map = null;
            }
            if ((i & 256) != 0) {
                exc = null;
            }
            return eventsAPI.logEvent(str, str2, str3, date, str4, str5, infoHeaderModel, map, exc, jf3Var);
        }
    }

    Object logEvent(String str, String str2, String str3, Date date, String str4, String str5, InfoHeaderModel infoHeaderModel, Map<String, ? extends Object> map, Exception exc, jf3<? super StytchResult<NoResponseData>> jf3Var);
}
