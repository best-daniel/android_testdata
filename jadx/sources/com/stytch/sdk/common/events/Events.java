package com.stytch.sdk.common.events;

import defpackage.g8a;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface Events {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logEvent$default(Events events, String str, Map map, Exception exc, int i, Object obj) {
            if (obj != null) {
                g8a.r("Super calls with default arguments not supported in this target, function: logEvent");
                return;
            }
            if ((i & 2) != 0) {
                map = null;
            }
            if ((i & 4) != 0) {
                exc = null;
            }
            events.logEvent(str, map, exc);
        }
    }

    void logEvent(String str, Map<String, ? extends Object> map, Exception exc);
}
