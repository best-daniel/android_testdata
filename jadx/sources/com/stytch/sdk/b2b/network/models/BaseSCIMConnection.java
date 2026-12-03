package com.stytch.sdk.b2b.network.models;

import defpackage.zm6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface BaseSCIMConnection {
    String getBaseUrl();

    String getConnectionId();

    String getDisplayName();

    String getIdentityProvider();

    String getOrganizationId();

    List<SCIMGroupImplicitRoleAssignment> getScimGroupImplicitRoleAssignments();

    String getStatus();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class DefaultImpls {
        @zm6(name = "base_url")
        public static /* synthetic */ void getBaseUrl$annotations() {
        }

        @zm6(name = "connection_id")
        public static /* synthetic */ void getConnectionId$annotations() {
        }

        @zm6(name = "display_name")
        public static /* synthetic */ void getDisplayName$annotations() {
        }

        @zm6(name = "identity_provider")
        public static /* synthetic */ void getIdentityProvider$annotations() {
        }

        @zm6(name = "organization_id")
        public static /* synthetic */ void getOrganizationId$annotations() {
        }

        @zm6(name = "scim_group_implicit_role_assignments")
        public static /* synthetic */ void getScimGroupImplicitRoleAssignments$annotations() {
        }
    }
}
