package com.pickle.client.protocol.session;

import defpackage.oe9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SessionBootstrapError extends Exception {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class HttpStatus extends SessionBootstrapError {
        public final double a;

        public HttpStatus(int i, double d) {
            super(oe9.j(i, "http "));
            this.a = d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OnboardingRequired extends SessionBootstrapError {
        public static final OnboardingRequired a = new OnboardingRequired("onboarding_required");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OnboardingRequired);
        }

        public final int hashCode() {
            return -2018232182;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "OnboardingRequired";
        }
    }
}
