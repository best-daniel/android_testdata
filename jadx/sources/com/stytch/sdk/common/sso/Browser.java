package com.stytch.sdk.common.sso;

import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class Browser {
    public static final int $stable = 0;
    private final String packageName;
    private final boolean supportsCustomTabs;

    public Browser(String str, boolean z) {
        str.getClass();
        this.packageName = str;
        this.supportsCustomTabs = z;
    }

    public static /* synthetic */ Browser copy$default(Browser browser, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = browser.packageName;
        }
        if ((i & 2) != 0) {
            z = browser.supportsCustomTabs;
        }
        return browser.copy(str, z);
    }

    public final String component1() {
        return this.packageName;
    }

    public final boolean component2() {
        return this.supportsCustomTabs;
    }

    public final Browser copy(String str, boolean z) {
        str.getClass();
        return new Browser(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Browser)) {
            return false;
        }
        Browser browser = (Browser) obj;
        return rg6.d(this.packageName, browser.packageName) && this.supportsCustomTabs == browser.supportsCustomTabs;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final boolean getSupportsCustomTabs() {
        return this.supportsCustomTabs;
    }

    public int hashCode() {
        return Boolean.hashCode(this.supportsCustomTabs) + (this.packageName.hashCode() * 31);
    }

    public String toString() {
        return "Browser(packageName=" + this.packageName + ", supportsCustomTabs=" + this.supportsCustomTabs + ")";
    }
}
