package com.stytch.sdk.b2b.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fmc;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MemberSearchResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfMemberDataAdapter;
    private final cn6 mapOfStringOrganizationDataAdapter;
    private final po6 options;
    private final cn6 resultsMetadataAdapter;

    public MemberSearchResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("members", "organizations", "results_metadata");
        fmc fmcVarI = idf.i(List.class, MemberData.class);
        fn4 fn4Var = fn4.a;
        this.listOfMemberDataAdapter = m18Var.a(fmcVarI, fn4Var, "members");
        this.mapOfStringOrganizationDataAdapter = m18Var.a(idf.i(Map.class, String.class, OrganizationData.class), fn4Var, "organizations");
        this.resultsMetadataAdapter = m18Var.a(ResultsMetadata.class, fn4Var, "resultsMetadata");
    }

    @Override // defpackage.cn6
    public MemberSearchResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        List list = null;
        Map map = null;
        ResultsMetadata resultsMetadata = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                list = (List) this.listOfMemberDataAdapter.fromJson(ro6Var);
                if (list == null) {
                    throw lmc.l("members", "members", ro6Var);
                }
            } else if (iK == 1) {
                map = (Map) this.mapOfStringOrganizationDataAdapter.fromJson(ro6Var);
                if (map == null) {
                    throw lmc.l("organizations", "organizations", ro6Var);
                }
            } else if (iK == 2 && (resultsMetadata = (ResultsMetadata) this.resultsMetadataAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("resultsMetadata", "results_metadata", ro6Var);
            }
        }
        ro6Var.h();
        if (list == null) {
            throw lmc.f("members", "members", ro6Var);
        }
        if (map == null) {
            throw lmc.f("organizations", "organizations", ro6Var);
        }
        if (resultsMetadata != null) {
            return new MemberSearchResponseData(list, map, resultsMetadata);
        }
        throw lmc.f("resultsMetadata", "results_metadata", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, MemberSearchResponseData memberSearchResponseData) {
        pp6Var.getClass();
        if (memberSearchResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("members");
        this.listOfMemberDataAdapter.toJson(pp6Var, memberSearchResponseData.getMembers());
        pp6Var.p("organizations");
        this.mapOfStringOrganizationDataAdapter.toJson(pp6Var, memberSearchResponseData.getOrganizations());
        pp6Var.p("results_metadata");
        this.resultsMetadataAdapter.toJson(pp6Var, memberSearchResponseData.getResultsMetadata());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(46, "GeneratedJsonAdapter(MemberSearchResponseData)");
    }
}
