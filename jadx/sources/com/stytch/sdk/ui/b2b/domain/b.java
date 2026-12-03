package com.stytch.sdk.ui.b2b.domain;

import com.stytch.sdk.ui.b2b.data.AuthFlowType;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.navigation.Route;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(Object obj, List list, int i) {
        this.a = i;
        this.c = obj;
        this.b = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        List list = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                return B2BUIStateMachine$1$1$18.invokeSuspend$lambda$0((AuthFlowType) obj2, list, (B2BUIState) obj);
            default:
                return B2BUIStateMachine$1$1$19.invokeSuspend$lambda$0((Route) obj2, list, (B2BUIState) obj);
        }
    }
}
