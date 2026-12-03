package com.stytch.sdk.common.utils;

import defpackage.cn6;
import defpackage.ka5;
import defpackage.pp6;
import defpackage.qo6;
import defpackage.rg6;
import defpackage.ro6;
import defpackage.t8c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumHelpersKt {

    /* JADX INFO: renamed from: com.stytch.sdk.common.utils.EnumHelpersKt$createEnumJsonAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class AnonymousClass1 extends cn6 {
        /* JADX WARN: Incorrect return type in method signature: (Lro6;)TT; */
        @Override // defpackage.cn6
        @ka5
        public Enum fromJson(ro6 ro6Var) {
            ro6Var.getClass();
            if (ro6Var.C() == qo6.Y) {
                ro6Var.z();
                return null;
            }
            ro6Var.B();
            rg6.k();
            throw null;
        }

        /* JADX WARN: Incorrect types in method signature: (Lpp6;TT;)V */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.cn6
        @t8c
        public void toJson(pp6 pp6Var, Enum r2) {
            pp6Var.getClass();
            pp6Var.J(r2 != 0 ? ((IEnumValue) r2).getJsonName() : null);
        }
    }

    public static final <T extends Enum<T> & IEnumValue> cn6 createEnumJsonAdapter() {
        rg6.k();
        throw null;
    }
}
