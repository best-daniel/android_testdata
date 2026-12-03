package com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback;

import android.app.Activity;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SSODiscoveryFallbackScreenAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class ResetEverything extends SSODiscoveryFallbackScreenAction {
        public static final int $stable = 0;
        public static final ResetEverything INSTANCE = new ResetEverything();

        private ResetEverything() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetEverything);
        }

        public int hashCode() {
            return -1612971461;
        }

        public String toString() {
            return "ResetEverything";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Submit extends SSODiscoveryFallbackScreenAction {
        public static final int $stable = 8;
        private final Activity activity;
        private final String slug;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Submit(Activity activity, String str) {
            super(null);
            activity.getClass();
            str.getClass();
            this.activity = activity;
            this.slug = str;
        }

        public static /* synthetic */ Submit copy$default(Submit submit, Activity activity, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                activity = submit.activity;
            }
            if ((i & 2) != 0) {
                str = submit.slug;
            }
            return submit.copy(activity, str);
        }

        public final Activity component1() {
            return this.activity;
        }

        public final String component2() {
            return this.slug;
        }

        public final Submit copy(Activity activity, String str) {
            activity.getClass();
            str.getClass();
            return new Submit(activity, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Submit)) {
                return false;
            }
            Submit submit = (Submit) obj;
            return rg6.d(this.activity, submit.activity) && rg6.d(this.slug, submit.slug);
        }

        public final Activity getActivity() {
            return this.activity;
        }

        public final String getSlug() {
            return this.slug;
        }

        public int hashCode() {
            return this.slug.hashCode() + (this.activity.hashCode() * 31);
        }

        public String toString() {
            return "Submit(activity=" + this.activity + ", slug=" + this.slug + ")";
        }
    }

    public /* synthetic */ SSODiscoveryFallbackScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SSODiscoveryFallbackScreenAction() {
    }
}
