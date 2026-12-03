package com.stytch.sdk.b2b;

import com.stytch.sdk.common.TokenType;
import defpackage.iqf;
import defpackage.pq4;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum B2BTokenType implements TokenType {
    MULTI_TENANT_MAGIC_LINKS,
    MULTI_TENANT_PASSWORDS,
    DISCOVERY,
    SSO,
    OAUTH,
    DISCOVERY_OAUTH,
    UNKNOWN;

    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());
    public static final Companion Companion = new Companion(null);

    public static pq4 getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final B2BTokenType fromString(String str) {
            String upperCase;
            if (str != null) {
                try {
                    Locale locale = Locale.ENGLISH;
                    locale.getClass();
                    upperCase = str.toUpperCase(locale);
                    upperCase.getClass();
                } catch (Exception unused) {
                    return B2BTokenType.UNKNOWN;
                }
            } else {
                upperCase = null;
            }
            upperCase.getClass();
            return B2BTokenType.valueOf(upperCase);
        }

        private Companion() {
        }
    }
}
