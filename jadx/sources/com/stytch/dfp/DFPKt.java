package com.stytch.dfp;

import android.content.Context;
import android.os.Process;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DFPKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Boolean> checkPermissions(Context context, List<String> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : list) {
            linkedHashMap.put(str, Boolean.valueOf(context.checkPermission(str, Process.myPid(), Process.myUid()) == 0));
        }
        return linkedHashMap;
    }
}
