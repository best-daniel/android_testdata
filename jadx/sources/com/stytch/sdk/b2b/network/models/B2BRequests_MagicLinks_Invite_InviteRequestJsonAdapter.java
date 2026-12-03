package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.network.models.Locale;
import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BRequests_MagicLinks_Invite_InviteRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.MagicLinks.Invite.InviteRequest> constructorRef;
    private final cn6 nullableListOfStringAdapter;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableMapOfStringNullableAnyAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_MagicLinks_Invite_InviteRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email_address", "invite_redirect_url", "invite_template_id", "name", "untrusted_metadata", "locale", "roles");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "emailAddress");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "inviteRedirectUrl");
        this.nullableMapOfStringNullableAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "untrustedMetadata");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
        this.nullableListOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "roles");
    }

    @Override // defpackage.cn6
    public B2BRequests.MagicLinks.Invite.InviteRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Map map = null;
        Locale locale = null;
        List list = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("emailAddress", "email_address", ro6Var);
                    }
                    break;
                    break;
                case 1:
                    str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -3;
                    break;
                case 2:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -5;
                    break;
                case 3:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -9;
                    break;
                case 4:
                    map = (Map) this.nullableMapOfStringNullableAnyAdapter.fromJson(ro6Var);
                    i &= -17;
                    break;
                case 5:
                    locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                    i &= -33;
                    break;
                case 6:
                    list = (List) this.nullableListOfStringAdapter.fromJson(ro6Var);
                    i &= -65;
                    break;
            }
        }
        ro6Var.h();
        if (i == -127) {
            List list2 = list;
            Locale locale2 = locale;
            Map map2 = map;
            String str5 = str4;
            String str6 = str3;
            String str7 = str2;
            String str8 = str;
            if (str8 != null) {
                return new B2BRequests.MagicLinks.Invite.InviteRequest(str8, str7, str6, str5, map2, locale2, list2);
            }
            throw lmc.f("emailAddress", "email_address", ro6Var);
        }
        List list3 = list;
        Locale locale3 = locale;
        Map map3 = map;
        String str9 = str4;
        String str10 = str3;
        String str11 = str2;
        String str12 = str;
        Constructor<B2BRequests.MagicLinks.Invite.InviteRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.MagicLinks.Invite.InviteRequest.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, Map.class, Locale.class, List.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str12 == null) {
            throw lmc.f("emailAddress", "email_address", ro6Var);
        }
        B2BRequests.MagicLinks.Invite.InviteRequest inviteRequestNewInstance = declaredConstructor.newInstance(str12, str11, str10, str9, map3, locale3, list3, Integer.valueOf(i), null);
        inviteRequestNewInstance.getClass();
        return inviteRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.MagicLinks.Invite.InviteRequest inviteRequest) {
        pp6Var.getClass();
        if (inviteRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, inviteRequest.getEmailAddress());
        pp6Var.p("invite_redirect_url");
        this.nullableStringAdapter.toJson(pp6Var, inviteRequest.getInviteRedirectUrl());
        pp6Var.p("invite_template_id");
        this.nullableStringAdapter.toJson(pp6Var, inviteRequest.getInviteTemplateId());
        pp6Var.p("name");
        this.nullableStringAdapter.toJson(pp6Var, inviteRequest.getName());
        pp6Var.p("untrusted_metadata");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, inviteRequest.getUntrustedMetadata());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, inviteRequest.getLocale());
        pp6Var.p("roles");
        this.nullableListOfStringAdapter.toJson(pp6Var, inviteRequest.getRoles());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(65, "GeneratedJsonAdapter(B2BRequests.MagicLinks.Invite.InviteRequest)");
    }
}
