package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface ega {
    public static final rea a = rea.a;

    default String a() {
        if (this instanceof pea) {
            return "chatRoom";
        }
        if (equals(qea.b)) {
            return "chatVoiceCall";
        }
        if (this instanceof dga) {
            return "widget";
        }
        if (this instanceof yea) {
            return "handoffPlan";
        }
        if (this instanceof zea) {
            return "handoffProgress";
        }
        if (this instanceof afa) {
            return "handoffResult";
        }
        if (equals(ufa.b)) {
            return "scheduledActions";
        }
        if (this instanceof rfa) {
            return "scheduledActionDetail";
        }
        if (this instanceof tfa) {
            return "scheduledActionRunLog";
        }
        if (this instanceof qfa) {
            return "scheduledActionBrief";
        }
        if (this instanceof sfa) {
            return "scheduledActionResult";
        }
        if (this instanceof oea) {
            return "chatArchive";
        }
        if (this instanceof yfa) {
            return "tasks";
        }
        if (this instanceof efa) {
            return "page";
        }
        if (this instanceof ffa) {
            return "pageDetail";
        }
        if (equals(uea.b)) {
            return "connections";
        }
        if (equals(vea.b)) {
            return "connectionsEnabled";
        }
        if (this instanceof sea) {
            return "connectionDetail";
        }
        if (equals(jfa.b)) {
            return "profileEdit";
        }
        if (equals(vda.b)) {
            return "account";
        }
        if (equals(dfa.b)) {
            return "notifications";
        }
        if (equals(wda.b)) {
            return "activityFeed";
        }
        if (equals(mfa.b)) {
            return "profileNameEdit";
        }
        if (equals(kfa.b)) {
            return "profileHandleEdit";
        }
        if (equals(nfa.b)) {
            return "profilePhoneEdit";
        }
        if (equals(ifa.b)) {
            return "profileBirthdayEdit";
        }
        if (equals(xfa.b)) {
            return "socialLinks";
        }
        if (this instanceof wfa) {
            return "socialLinkEdit";
        }
        if (this instanceof lfa) {
            return "profileLinks";
        }
        if (equals(wea.b)) {
            return "dataPrivacy";
        }
        if (equals(tea.b)) {
            return "connectionSharing";
        }
        if (equals(bfa.b)) {
            return "issueReport";
        }
        if (equals(cfa.b)) {
            return "legalInfo";
        }
        if (equals(yda.b)) {
            return "appearance";
        }
        if (equals(zda.b)) {
            return "blockedUsers";
        }
        if (this instanceof zfa) {
            return "userProfile";
        }
        if (this instanceof gfa) {
            return "peerCharacterProfile";
        }
        if (this instanceof pfa) {
            return "roomInfo";
        }
        if (this instanceof jea) {
            return "characterProfile";
        }
        if (equals(gea.b)) {
            return "characterEdit";
        }
        if (this instanceof xda) {
            return "appReference";
        }
        if (equals(nea.b)) {
            return "characterVisibility";
        }
        if (equals(kea.b)) {
            return "characterRoamingRange";
        }
        if (equals(lea.b)) {
            return "characterSharing";
        }
        if (equals(mea.b)) {
            return "characterSharingExclusions";
        }
        if (equals(hea.b)) {
            return "characterNameEdit";
        }
        if (equals(fea.b)) {
            return "characterCustomize";
        }
        if (equals(iea.b)) {
            return "characterPhoto";
        }
        if (equals(bga.b)) {
            return "vault";
        }
        if (this instanceof cga) {
            return "vaultCardEdit";
        }
        if (this instanceof eea) {
            return "bubbles";
        }
        if (this instanceof cea) {
            return "bubble";
        }
        if (this instanceof dea) {
            return "bubbleEdit";
        }
        if (this instanceof bea) {
            return "browserLiveView";
        }
        if (equals(aea.b)) {
            return "browserHelp";
        }
        if (this instanceof hfa) {
            return "phoneRegionPicker";
        }
        if (this instanceof aga) {
            return "userProfileMenu";
        }
        if (this instanceof ofa) {
            return "report";
        }
        if (equals(vfa.b)) {
            return "settings";
        }
        if (this instanceof xea) {
            return ((xea) this).b;
        }
        x21.d();
        return null;
    }

    default Map b() {
        boolean z = this instanceof xda;
        rea reaVar = a;
        if (z) {
            xda xdaVar = (xda) this;
            rea reaVar2 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("url", rea.a(xdaVar.b)), new lr8("message_id", rea.a(xdaVar.c)));
        }
        if (this instanceof dga) {
            dga dgaVar = (dga) this;
            rea reaVar3 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("path", tn6.c(dgaVar.b)), new lr8("title", tn6.c(dgaVar.c)), new lr8("origin", tn6.c(dgaVar.d)));
        }
        if (this instanceof yea) {
            rea reaVar4 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap = Collections.singletonMap("name", rea.a(((yea) this).b));
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        if (this instanceof afa) {
            rea reaVar5 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap2 = Collections.singletonMap("name", tn6.c(((afa) this).b));
            mapSingletonMap2.getClass();
            return mapSingletonMap2;
        }
        if (this instanceof qfa) {
            rea reaVar6 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap3 = Collections.singletonMap("name", rea.a(((qfa) this).b));
            mapSingletonMap3.getClass();
            return mapSingletonMap3;
        }
        if (this instanceof zea) {
            zea zeaVar = (zea) this;
            rea reaVar7 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("name", rea.a(zeaVar.b)), new lr8("title", rea.a(zeaVar.c)));
        }
        if (this instanceof yfa) {
            yfa yfaVar = (yfa) this;
            rea reaVar8 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("name", rea.a(yfaVar.b)), new lr8("title", rea.a(yfaVar.c)));
        }
        if (this instanceof rfa) {
            rfa rfaVar = (rfa) this;
            rea reaVar9 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("name", rea.a(rfaVar.b)), new lr8("title", rea.a(rfaVar.c)), new lr8("header_title", rea.a(rfaVar.d)), new lr8("active", tn6.a(Boolean.valueOf(rfaVar.e))));
        }
        if (this instanceof tfa) {
            tfa tfaVar = (tfa) this;
            rea reaVar10 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("name", tn6.c(tfaVar.b)), new lr8("run_id", tn6.c(tfaVar.c)), new lr8("date_text", tn6.c(tfaVar.d)));
        }
        if (this instanceof sfa) {
            sfa sfaVar = (sfa) this;
            rea reaVar11 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("name", tn6.c(sfaVar.b)), new lr8("run_id", tn6.c(sfaVar.c)));
        }
        if (this instanceof efa) {
            efa efaVar = (efa) this;
            rea reaVar12 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("path", tn6.c(efaVar.b)), new lr8("title", rea.a(efaVar.c)));
        }
        if (this instanceof ffa) {
            ffa ffaVar = (ffa) this;
            rea reaVar13 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("path", tn6.c(ffaVar.b)), new lr8("title", rea.a(ffaVar.c)));
        }
        if (this instanceof oea) {
            oea oeaVar = (oea) this;
            rea reaVar14 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("tab", tn6.c(oeaVar.b)), new lr8("room_id", tn6.c(oeaVar.c)));
        }
        if (this instanceof cga) {
            cga cgaVar = (cga) this;
            rea reaVar15 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("request_id", rea.a(cgaVar.b)), new lr8("name", rea.a(cgaVar.c)));
        }
        if (this instanceof bea) {
            rea reaVar16 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap4 = Collections.singletonMap("request_id", tn6.c(((bea) this).b));
            mapSingletonMap4.getClass();
            return mapSingletonMap4;
        }
        if (this instanceof cea) {
            rea reaVar17 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap5 = Collections.singletonMap("path", tn6.c(((cea) this).b));
            mapSingletonMap5.getClass();
            return mapSingletonMap5;
        }
        if (this instanceof dea) {
            rea reaVar18 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap6 = Collections.singletonMap("path", tn6.c(((dea) this).b));
            mapSingletonMap6.getClass();
            return mapSingletonMap6;
        }
        if (this instanceof sea) {
            sea seaVar = (sea) this;
            rea reaVar19 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("source", tn6.c(seaVar.b)), new lr8("label", tn6.c(seaVar.c)));
        }
        if (this instanceof wfa) {
            wfa wfaVar = (wfa) this;
            rea reaVar20 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("kind", tn6.c(wfaVar.b)), new lr8("label", tn6.c(wfaVar.c)));
        }
        if (this instanceof zfa) {
            rea reaVar21 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap7 = Collections.singletonMap("user_id", tn6.c(((zfa) this).b));
            mapSingletonMap7.getClass();
            return mapSingletonMap7;
        }
        if (this instanceof gfa) {
            rea reaVar22 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap8 = Collections.singletonMap("user_id", tn6.c(((gfa) this).b));
            mapSingletonMap8.getClass();
            return mapSingletonMap8;
        }
        if (this instanceof aga) {
            rea reaVar23 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap9 = Collections.singletonMap("user_id", tn6.c(((aga) this).b));
            mapSingletonMap9.getClass();
            return mapSingletonMap9;
        }
        if (this instanceof lfa) {
            rea reaVar24 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap10 = Collections.singletonMap("user_id", tn6.c(((lfa) this).b));
            mapSingletonMap10.getClass();
            return mapSingletonMap10;
        }
        if (this instanceof ofa) {
            ofa ofaVar = (ofa) this;
            rea reaVar25 = rea.a;
            reaVar.getClass();
            return jq7.g(new lr8("kind", tn6.c(ofaVar.b)), new lr8("user_id", tn6.c(ofaVar.c)), new lr8("post_id", tn6.c(ofaVar.d)), new lr8("comment_id", tn6.c(ofaVar.e)), new lr8("display_name", tn6.c(ofaVar.f)));
        }
        if (this instanceof pea) {
            rea reaVar26 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap11 = Collections.singletonMap("room_id", tn6.c(((pea) this).b));
            mapSingletonMap11.getClass();
            return mapSingletonMap11;
        }
        if (this instanceof pfa) {
            rea reaVar27 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap12 = Collections.singletonMap("room_id", tn6.c(((pfa) this).b));
            mapSingletonMap12.getClass();
            return mapSingletonMap12;
        }
        if (this instanceof hfa) {
            rea reaVar28 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap13 = Collections.singletonMap("selected", tn6.c(((hfa) this).b));
            mapSingletonMap13.getClass();
            return mapSingletonMap13;
        }
        if (this instanceof jea) {
            rea reaVar29 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap14 = Collections.singletonMap("section", rea.a(((jea) this).b));
            mapSingletonMap14.getClass();
            return mapSingletonMap14;
        }
        if (this instanceof eea) {
            rea reaVar30 = rea.a;
            reaVar.getClass();
            Map mapSingletonMap15 = Collections.singletonMap("day", rea.a(((eea) this).b));
            mapSingletonMap15.getClass();
            return mapSingletonMap15;
        }
        if (this instanceof xea) {
            return ((xea) this).c;
        }
        if (equals(qea.b) || equals(ufa.b) || equals(uea.b) || equals(vea.b) || equals(jfa.b) || equals(mfa.b) || equals(kfa.b) || equals(nfa.b) || equals(ifa.b) || equals(xfa.b) || equals(vda.b) || equals(dfa.b) || equals(wda.b) || equals(wea.b) || equals(tea.b) || equals(bfa.b) || equals(cfa.b) || equals(yda.b) || equals(zda.b) || equals(gea.b) || equals(lea.b) || equals(nea.b) || equals(kea.b) || equals(mea.b) || equals(hea.b) || equals(fea.b) || equals(iea.b) || equals(bga.b) || equals(aea.b) || equals(vfa.b)) {
            return cn4.a;
        }
        x21.d();
        return null;
    }

    default a14 c(cy2 cy2Var) {
        cy2Var.getClass();
        return (a14) cy2Var.d.get(a());
    }

    default qca d(cy2 cy2Var) {
        cy2Var.getClass();
        a14 a14Var = (a14) cy2Var.d.get(a());
        if (a14Var == null) {
            return new pca(this);
        }
        Set setA0 = jv2.A0(a14Var.o);
        String strA = a();
        Map mapB = b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapB.entrySet()) {
            if (!setA0.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new oca(strA, linkedHashMap);
    }
}
