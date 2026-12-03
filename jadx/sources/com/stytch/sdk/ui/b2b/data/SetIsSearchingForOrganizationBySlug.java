package com.stytch.sdk.ui.b2b.data;

import defpackage.ih1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetIsSearchingForOrganizationBySlug implements B2BUIAction {
    public static final int $stable = 0;
    private final boolean isSearchingForOrganizationBySlug;

    public SetIsSearchingForOrganizationBySlug(boolean z) {
        this.isSearchingForOrganizationBySlug = z;
    }

    public static /* synthetic */ SetIsSearchingForOrganizationBySlug copy$default(SetIsSearchingForOrganizationBySlug setIsSearchingForOrganizationBySlug, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = setIsSearchingForOrganizationBySlug.isSearchingForOrganizationBySlug;
        }
        return setIsSearchingForOrganizationBySlug.copy(z);
    }

    public final boolean component1() {
        return this.isSearchingForOrganizationBySlug;
    }

    public final SetIsSearchingForOrganizationBySlug copy(boolean z) {
        return new SetIsSearchingForOrganizationBySlug(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetIsSearchingForOrganizationBySlug) && this.isSearchingForOrganizationBySlug == ((SetIsSearchingForOrganizationBySlug) obj).isSearchingForOrganizationBySlug;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isSearchingForOrganizationBySlug);
    }

    public final boolean isSearchingForOrganizationBySlug() {
        return this.isSearchingForOrganizationBySlug;
    }

    public String toString() {
        return ih1.j("SetIsSearchingForOrganizationBySlug(isSearchingForOrganizationBySlug=", ")", this.isSearchingForOrganizationBySlug);
    }
}
