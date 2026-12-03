package com.stytch.sdk.common;

import defpackage.fv3;
import defpackage.in7;
import defpackage.oh3;
import defpackage.q84;
import defpackage.rg6;
import defpackage.ut3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchDispatchers {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: io, reason: collision with root package name */
    private final oh3 f4io;
    private final oh3 ui;

    /* JADX WARN: Illegal instructions before constructor call */
    public StytchDispatchers(oh3 oh3Var, oh3 oh3Var2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            fv3 fv3Var = q84.a;
            oh3Var = ut3.c;
        }
        if ((i & 2) != 0) {
            fv3 fv3Var2 = q84.a;
            oh3Var2 = in7.a;
        }
        this(oh3Var, oh3Var2);
    }

    public static /* synthetic */ StytchDispatchers copy$default(StytchDispatchers stytchDispatchers, oh3 oh3Var, oh3 oh3Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            oh3Var = stytchDispatchers.f4io;
        }
        if ((i & 2) != 0) {
            oh3Var2 = stytchDispatchers.ui;
        }
        return stytchDispatchers.copy(oh3Var, oh3Var2);
    }

    public final oh3 component1() {
        return this.f4io;
    }

    public final oh3 component2() {
        return this.ui;
    }

    public final StytchDispatchers copy(oh3 oh3Var, oh3 oh3Var2) {
        oh3Var.getClass();
        oh3Var2.getClass();
        return new StytchDispatchers(oh3Var, oh3Var2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchDispatchers)) {
            return false;
        }
        StytchDispatchers stytchDispatchers = (StytchDispatchers) obj;
        return rg6.d(this.f4io, stytchDispatchers.f4io) && rg6.d(this.ui, stytchDispatchers.ui);
    }

    public final oh3 getIo() {
        return this.f4io;
    }

    public final oh3 getUi() {
        return this.ui;
    }

    public int hashCode() {
        return this.ui.hashCode() + (this.f4io.hashCode() * 31);
    }

    public String toString() {
        return "StytchDispatchers(io=" + this.f4io + ", ui=" + this.ui + ")";
    }

    public StytchDispatchers(oh3 oh3Var, oh3 oh3Var2) {
        oh3Var.getClass();
        oh3Var2.getClass();
        this.f4io = oh3Var;
        this.ui = oh3Var2;
    }

    public StytchDispatchers() {
        this(null, null, 3, null);
    }
}
