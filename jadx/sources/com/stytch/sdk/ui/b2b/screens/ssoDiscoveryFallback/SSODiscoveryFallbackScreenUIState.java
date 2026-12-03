package com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class SSODiscoveryFallbackScreenUIState {
    public static final int $stable = 0;
    private final Integer error;

    public /* synthetic */ SSODiscoveryFallbackScreenUIState(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num);
    }

    public static /* synthetic */ SSODiscoveryFallbackScreenUIState copy$default(SSODiscoveryFallbackScreenUIState sSODiscoveryFallbackScreenUIState, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = sSODiscoveryFallbackScreenUIState.error;
        }
        return sSODiscoveryFallbackScreenUIState.copy(num);
    }

    public final Integer component1() {
        return this.error;
    }

    public final SSODiscoveryFallbackScreenUIState copy(Integer num) {
        return new SSODiscoveryFallbackScreenUIState(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SSODiscoveryFallbackScreenUIState) && rg6.d(this.error, ((SSODiscoveryFallbackScreenUIState) obj).error);
    }

    public final Integer getError() {
        return this.error;
    }

    public int hashCode() {
        Integer num = this.error;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        return "SSODiscoveryFallbackScreenUIState(error=" + this.error + ")";
    }

    public SSODiscoveryFallbackScreenUIState(Integer num) {
        this.error = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SSODiscoveryFallbackScreenUIState() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
