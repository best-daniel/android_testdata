package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.common.DeeplinkTokenPair;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetDeeplinkTokenPair implements B2BUIAction {
    public static final int $stable = 0;
    private final DeeplinkTokenPair deeplinkTokenPair;

    public SetDeeplinkTokenPair(DeeplinkTokenPair deeplinkTokenPair) {
        this.deeplinkTokenPair = deeplinkTokenPair;
    }

    public static /* synthetic */ SetDeeplinkTokenPair copy$default(SetDeeplinkTokenPair setDeeplinkTokenPair, DeeplinkTokenPair deeplinkTokenPair, int i, Object obj) {
        if ((i & 1) != 0) {
            deeplinkTokenPair = setDeeplinkTokenPair.deeplinkTokenPair;
        }
        return setDeeplinkTokenPair.copy(deeplinkTokenPair);
    }

    public final DeeplinkTokenPair component1() {
        return this.deeplinkTokenPair;
    }

    public final SetDeeplinkTokenPair copy(DeeplinkTokenPair deeplinkTokenPair) {
        return new SetDeeplinkTokenPair(deeplinkTokenPair);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetDeeplinkTokenPair) && rg6.d(this.deeplinkTokenPair, ((SetDeeplinkTokenPair) obj).deeplinkTokenPair);
    }

    public final DeeplinkTokenPair getDeeplinkTokenPair() {
        return this.deeplinkTokenPair;
    }

    public int hashCode() {
        DeeplinkTokenPair deeplinkTokenPair = this.deeplinkTokenPair;
        if (deeplinkTokenPair == null) {
            return 0;
        }
        return deeplinkTokenPair.hashCode();
    }

    public String toString() {
        return "SetDeeplinkTokenPair(deeplinkTokenPair=" + this.deeplinkTokenPair + ")";
    }
}
