package com.stytch.sdk.ui.b2b.screens.recoveryCodesSave;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.bn4;
import defpackage.ih1;
import defpackage.rg6;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class RecoveryCodesSaveScreenState {
    public static final int $stable = 8;
    private final List<String> backupCodes;

    public /* synthetic */ RecoveryCodesSaveScreenState(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? bn4.a : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecoveryCodesSaveScreenState copy$default(RecoveryCodesSaveScreenState recoveryCodesSaveScreenState, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = recoveryCodesSaveScreenState.backupCodes;
        }
        return recoveryCodesSaveScreenState.copy(list);
    }

    public final List<String> component1() {
        return this.backupCodes;
    }

    public final RecoveryCodesSaveScreenState copy(List<String> list) {
        list.getClass();
        return new RecoveryCodesSaveScreenState(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RecoveryCodesSaveScreenState) && rg6.d(this.backupCodes, ((RecoveryCodesSaveScreenState) obj).backupCodes);
    }

    public final List<String> getBackupCodes() {
        return this.backupCodes;
    }

    public int hashCode() {
        return this.backupCodes.hashCode();
    }

    public String toString() {
        return ih1.i("RecoveryCodesSaveScreenState(backupCodes=", ")", this.backupCodes);
    }

    public RecoveryCodesSaveScreenState(List<String> list) {
        list.getClass();
        this.backupCodes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecoveryCodesSaveScreenState() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
