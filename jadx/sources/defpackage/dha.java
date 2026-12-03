package defpackage;

import androidx.compose.runtime.Composer;
import com.pickle.client.protocol.account.AccountApiRequestError;
import com.stytch.sdk.ui.shared.utils.StringResourceStyler;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dha {
    public static final nf4 a = new nf4(1, new v1a(26));
    public static final jc6 b;
    public static final jc6 c;
    public static final kp9 d;
    public static final Set e;
    public static final List f;
    public static final Set g;
    public static final go7 h;
    public static final go7 i;

    static {
        int i2 = 1;
        gj4 gj4Var = jc6.d;
        b = gj4.j("invalid_params");
        c = gj4.j("unhandled_kind");
        d = new kp9("^[0-9A-F]{6}$");
        e = x40.O(new String[]{"hidden", "small", StringResourceStyler.VALUE_NORMAL, "large", "xlarge"});
        f = kv2.n("share_strangers", "share_friends", "map_visibility", "disclosure_default_invited", "disclosure_default_address_book", "disclosure_default_unknown");
        g = x40.O(new String[]{"up", "down"});
        go7 go7Var = new go7();
        int i3 = 4;
        jf3 jf3Var = null;
        go7Var.put("character_say", new vj8(i3, jf3Var));
        h = go7Var.b();
        go7 go7Var2 = new go7();
        int i4 = 3;
        go7Var2.put("request_handoff", new pga(i4, jf3Var, 21));
        go7Var2.put("cancel_handoff", new pga(i4, jf3Var, 29));
        int i5 = 2;
        go7Var2.put("end_phone_call", new aha(i4, jf3Var, i5));
        go7Var2.put("acknowledge_handoff_result", new aha(i4, jf3Var, 13));
        int i6 = 24;
        go7Var2.put("create_scheduled_action", new aha(i4, jf3Var, i6));
        int i7 = 0;
        go7Var2.put("delete_scheduled_action", new bha(i4, jf3Var, i7));
        int i8 = 8;
        go7Var2.put("toggle_scheduled_action", new bha(i4, jf3Var, i8));
        int i9 = 10;
        go7Var2.put("memory_archive_now", new qga(i4, jf3Var, i9));
        go7Var2.put("bgm_command", new bha(i4, jf3Var, i6));
        go7Var2.put("charge_energy", new sga(i4, jf3Var, i7));
        go7Var2.put("credit_ticket_use", new pga(i4, jf3Var, i9));
        int i10 = 17;
        go7Var2.put("credit_ticket_auto_use", new pga(i4, jf3Var, i10));
        int i11 = 5;
        go7Var2.put("credit_balance_use", new qga(i4, jf3Var, i11));
        int i12 = 20;
        go7Var2.put("credit_settings", new pga(i4, jf3Var, i12));
        go7Var2.put("mark_seen", new zga(i4, jf3Var, i7));
        go7Var2.put("redraw_color_combo", new sga(i4, jf3Var, i2));
        go7Var2.put("set_color_combo", new zga(i4, jf3Var, i2));
        go7Var2.put("level_up_character", new sga(i4, jf3Var, i5));
        go7Var2.put("level_down_character", new sga(i4, jf3Var, i4));
        go7Var2.put("preview_character_voice", new pga(i4, jf3Var, 22));
        int i13 = 6;
        go7Var2.put("welcome_chat_now", new qga(i4, jf3Var, i13));
        go7Var2.put("start_focus_session", new tga(i4, jf3Var, i3));
        go7Var2.put("edit_episode", new pga(i4, jf3Var, 23));
        go7Var2.put("delete_episode", new pga(i4, jf3Var, i6));
        go7Var2.put("profile_update", new pga(i4, jf3Var, 25));
        go7Var2.put("profile_link_update", new pga(i4, jf3Var, 26));
        go7Var2.put("profile_phone_request", new pga(i4, jf3Var, 27));
        go7Var2.put("profile_phone_verify", new pga(i4, jf3Var, 28));
        int i14 = 7;
        go7Var2.put("profile_photo_delete", new qga(i4, jf3Var, i14));
        go7Var2.put("region_waitlist_join", new aha(i4, jf3Var, i7));
        go7Var2.put("invite_code_use", new aha(i4, jf3Var, i2));
        go7Var2.put("onboarding_consents", new v91(3, null, 5));
        go7Var2.put("onboarding_region_check", new v91(3, null, 6));
        go7Var2.put("invite_waitlist_join", new v91(3, null, 7));
        go7Var2.put("invite_code_claim", new v91(3, null, 8));
        int i15 = 9;
        go7Var2.put("onboarding_complete", new v91(3, null, 9));
        go7Var2.put("bio_generate", new v91(3, null, 10));
        int i16 = 11;
        go7Var2.put("x_bio_read", new v91(3, null, 11));
        int i17 = 12;
        go7Var2.put("onboarding_bio_continue", new v91(3, null, 12));
        go7Var2.put("vault_delete_login", new aha(i4, jf3Var, i4));
        go7Var2.put("vault_put_address", new aha(i4, jf3Var, i3));
        go7Var2.put("vault_delete_address", new aha(i4, jf3Var, i11));
        go7Var2.put("vault_put_phone", new aha(i4, jf3Var, i13));
        go7Var2.put("vault_delete_phone", new aha(i4, jf3Var, i14));
        go7Var2.put("vault_delete_payment_card", new aha(i4, jf3Var, i8));
        go7Var2.put("save_character_name", new aha(i4, jf3Var, i15));
        go7Var2.put("save_character_voice", new aha(i4, jf3Var, i9));
        go7Var2.put("save_character_settings", new aha(i4, jf3Var, i16));
        go7Var2.put("set_character_body", new aha(i4, jf3Var, i17));
        go7Var2.put("select_character_avatar", new aha(i4, jf3Var, 14));
        go7Var2.put("delete_character_avatar", new aha(i4, jf3Var, 15));
        go7Var2.put("save_connection_sharing", new aha(i4, jf3Var, 16));
        go7Var2.put("save_connection_permission", new aha(i4, jf3Var, i10));
        go7Var2.put("save_clone_brief", new aha(i4, jf3Var, 18));
        go7Var2.put("save_notification_settings", new aha(i4, jf3Var, 19));
        go7Var2.put("review_submission_submit", new aha(i4, jf3Var, i12));
        go7Var2.put("user_report", new aha(i4, jf3Var, 21));
        go7Var2.put("offer_like", new aha(i4, jf3Var, 22));
        go7Var2.put("offer_reject", new aha(i4, jf3Var, 23));
        go7Var2.put("offer_reject_undo", new aha(i4, jf3Var, 25));
        go7Var2.put("offer_seen", new tga(i4, jf3Var, i11));
        go7Var2.put("set_guide_dismissed", new tga(i4, jf3Var, i13));
        go7Var2.put("tab_layout_move", new tga(i4, jf3Var, i14));
        go7Var2.put("set_language", new tga(i4, jf3Var, i8));
        go7Var2.put("rewind_conversation", new aha(i4, jf3Var, 26));
        go7Var2.put("set_room_notifications", new aha(i4, jf3Var, 27));
        go7Var2.put("set_room_pinned", new aha(i4, jf3Var, 28));
        go7Var2.put("leave_room", new aha(i4, jf3Var, 29));
        go7Var2.put("open_character_room_with_draft", new tga(i4, jf3Var, i15));
        go7Var2.put("open_direct_room", new bha(i4, jf3Var, 1));
        go7Var2.put("open_character_direct_room", new bha(i4, jf3Var, 2));
        go7Var2.put("user_chat_request_send", new bha(i4, jf3Var, i4));
        go7Var2.put("chat_request_accept", new bha(i4, jf3Var, i3));
        go7Var2.put("chat_request_decline", new bha(i4, jf3Var, i11));
        go7Var2.put("set_device_preference", new tga(i4, jf3Var, i9));
        go7Var2.put("home_widget_add", new yga(i4, jf3Var, 1));
        go7Var2.put("request_store_review", new bha(i4, jf3Var, i13));
        go7Var2.put("set_appearance", new tga(i4, jf3Var, i16));
        go7Var2.put("set_app_lock", new bha(i4, jf3Var, i14));
        go7Var2.put("set_notification_content_hidden", new bha(i4, jf3Var, i15));
        go7Var2.put("authenticator_enroll_begin", new qga(i4, jf3Var, i8));
        go7Var2.put("authenticator_enroll_confirm", new bha(i4, jf3Var, i9));
        go7Var2.put("authenticator_recovery_rotate", new bha(i4, jf3Var, i16));
        go7Var2.put("authenticator_disable", new bha(i4, jf3Var, i17));
        go7Var2.put("factor_proof_begin", new bha(i4, jf3Var, 13));
        go7Var2.put("factor_proof_confirm", new bha(i4, jf3Var, 14));
        go7Var2.put("login_session_revoke", new bha(i4, jf3Var, 15));
        go7Var2.put("login_session_revoke_others", new qga(i4, jf3Var, i15));
        go7Var2.put("share_text", new tga(i4, jf3Var, i17));
        go7Var2.put("copy_text", new tga(i4, jf3Var, 13));
        go7Var2.put("open_chat_file", new bha(i4, jf3Var, 16));
        go7Var2.put("share_chat_file", new bha(i4, jf3Var, i10));
        go7Var2.put("save_chat_file", new bha(i4, jf3Var, 18));
        go7Var2.put("copy_chat_file", new bha(i4, jf3Var, 19));
        go7Var2.put("open_chat_file_message", new tga(i4, jf3Var, 14));
        go7Var2.put("delete_chat_file", new bha(i4, jf3Var, i12));
        go7Var2.put("account_market_update", new bha(i4, jf3Var, 21));
        go7Var2.put("account_consents", new bha(i4, jf3Var, 22));
        go7Var2.put("extra_conversation_rename", new bha(i4, jf3Var, 23));
        int i18 = 0;
        go7Var2.put("extra_conversation_store", new pga(i4, jf3Var, i18));
        int i19 = 1;
        go7Var2.put("extra_conversation_delete", new pga(i4, jf3Var, i19));
        go7Var2.put("profile_photo_take", new qga(i4, jf3Var, i18));
        go7Var2.put("profile_photo_choose", new qga(i4, jf3Var, i19));
        go7Var2.put("friend_request_send", new pga(i4, jf3Var, 2));
        go7Var2.put("friend_request_accept", new pga(i4, jf3Var, i4));
        go7Var2.put("friend_request_decline", new pga(i4, jf3Var, i3));
        go7Var2.put("activity_seen", new qga(i4, jf3Var, 2));
        go7Var2.put("friend_remove", new pga(i4, jf3Var, i11));
        go7Var2.put("friend_block", new rga(i4, jf3Var));
        go7Var2.put("friend_unblock", new pga(i4, jf3Var, i13));
        go7Var2.put("share_profile_link", new tga(i4, jf3Var, 0));
        go7Var2.put("share_invite_link", new mz(go7Var2, jf3Var, i11));
        go7Var2.put("share_screenshot", new mf6(i4, jf3Var, 1));
        go7Var2.put("invite_contact", new mf6(i4, jf3Var, 2));
        go7Var2.put("contacts_match", new qga(i4, jf3Var, i4));
        go7Var2.put("contacts_sync", new qga(i4, jf3Var, i3));
        go7Var2.put("contact_phone_lookup", new pga(i4, jf3Var, i14));
        go7Var2.put("contact_save", new pga(i4, jf3Var, i8));
        go7Var2.put("contact_delete", new pga(i4, jf3Var, i15));
        go7Var2.put("contact_group_save", new pga(i4, jf3Var, i16));
        go7Var2.put("contact_group_delete", new pga(i4, jf3Var, i17));
        go7Var2.put("contact_group_move", new pga(i4, jf3Var, 13));
        go7Var2.put("contacts_candidate_query", new tga(i4, jf3Var, 1));
        go7Var2.put("storekit_reload", new yga(i4, jf3Var, 0));
        go7Var2.put("dismiss_contact_match", new tga(i4, jf3Var, 2));
        go7Var2.put("dismiss_contact_candidate", new tga(i4, jf3Var, i4));
        go7Var2.put("user_search", new pga(i4, jf3Var, 14));
        go7Var2.put("user_lookup", new pga(i4, jf3Var, 15));
        go7Var2.put("save_friend_settings", new pga(i4, jf3Var, 16));
        go7Var2.put("offer_accept", new pga(i4, jf3Var, 18));
        go7Var2.put("scan_friend_qr", new mz(go7Var2, (jf3) null));
        go7Var2.put("issue_report", new pga(i4, jf3Var, 19));
        i = go7Var2.b();
    }

    public static final void a(final String str, final v1b v1bVar, final z23 z23Var, Composer composer, final int i2) {
        final z23 z23Var2;
        w10 w10Var = v1bVar.a;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1067584004);
        int i3 = (qc5Var.g(str) ? 4 : 2) | i2 | (qc5Var.i(v1bVar) ? 32 : 16);
        if (qc5Var.V(i3 & 1, (i3 & 147) != 146)) {
            boolean z = (i3 & 14) == 4;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new jn2[1];
                qc5Var.o0(objS);
            }
            jn2[] jn2VarArr = (jn2[]) objS;
            jn2 jn2VarI = jn2VarArr[0];
            if (jn2VarI == null) {
                qc5Var.e0(162466864);
                m0f.b(w10Var.d1, qc5Var, 0).getValue();
                jn2VarI = w10Var.S0.i(str);
                qc5Var.q(false);
            } else {
                qc5Var.e0(-548948803);
                qc5Var.q(false);
            }
            if (jn2VarI == null) {
                qc5Var.e0(162659684);
                my0.a(m8b.c, qc5Var, 6);
                qc5Var.q(false);
                sm9 sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    final int i4 = 0;
                    sm9VarU.d = new bb5(str, v1bVar, z23Var, i2, i4) { // from class: hga
                        public final /* synthetic */ int a;
                        public final /* synthetic */ String b;
                        public final /* synthetic */ v1b c;
                        public final /* synthetic */ z23 d;

                        {
                            this.a = i4;
                        }

                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.a;
                            iic iicVar = iic.a;
                            z23 z23Var3 = this.d;
                            v1b v1bVar2 = this.c;
                            String str2 = this.b;
                            Composer composer2 = (Composer) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    dha.a(str2, v1bVar2, z23Var3, composer2, bc3.h(449));
                                    break;
                                default:
                                    dha.a(str2, v1bVar2, z23Var3, composer2, bc3.h(449));
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    return;
                }
                return;
            }
            z23Var2 = z23Var;
            qc5Var.e0(162715422);
            qc5Var.q(false);
            boolean zI = qc5Var.i(jn2VarArr) | qc5Var.i(jn2VarI);
            Object objS2 = qc5Var.S();
            if (zI || objS2 == j48Var) {
                objS2 = new wr9(10, jn2VarArr, jn2VarI);
                qc5Var.o0(objS2);
            }
            xze.j((ma5) objS2, qc5Var);
            z23Var2.invoke(jn2VarI, qc5Var, 56);
        } else {
            z23Var2 = z23Var;
            qc5Var.Y();
        }
        sm9 sm9VarU2 = qc5Var.u();
        if (sm9VarU2 != null) {
            final int i5 = 1;
            sm9VarU2.d = new bb5(str, v1bVar, z23Var2, i2, i5) { // from class: hga
                public final /* synthetic */ int a;
                public final /* synthetic */ String b;
                public final /* synthetic */ v1b c;
                public final /* synthetic */ z23 d;

                {
                    this.a = i5;
                }

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.a;
                    iic iicVar = iic.a;
                    z23 z23Var3 = this.d;
                    v1b v1bVar2 = this.c;
                    String str2 = this.b;
                    Composer composer2 = (Composer) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            dha.a(str2, v1bVar2, z23Var3, composer2, bc3.h(449));
                            break;
                        default:
                            dha.a(str2, v1bVar2, z23Var3, composer2, bc3.h(449));
                            break;
                    }
                    return iicVar;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x013e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0180  */
    /* JADX WARN: Code duplicated, block: B:108:0x0193  */
    /* JADX WARN: Code duplicated, block: B:110:0x0199  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:133:0x0305  */
    /* JADX WARN: Code duplicated, block: B:134:0x0308  */
    /* JADX WARN: Code duplicated, block: B:137:0x030d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0313  */
    /* JADX WARN: Code duplicated, block: B:140:0x0317  */
    /* JADX WARN: Code duplicated, block: B:141:0x031d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0321  */
    /* JADX WARN: Code duplicated, block: B:144:0x0327  */
    /* JADX WARN: Code duplicated, block: B:146:0x032b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0331  */
    /* JADX WARN: Code duplicated, block: B:149:0x0334 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x036d  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:163:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:164:0x03cc A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x009f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x0100  */
    /* JADX WARN: Code duplicated, block: B:80:0x0108  */
    /* JADX WARN: Code duplicated, block: B:83:0x010d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0111  */
    /* JADX WARN: Code duplicated, block: B:86:0x0114  */
    /* JADX WARN: Code duplicated, block: B:87:0x0117  */
    /* JADX WARN: Code duplicated, block: B:89:0x011b  */
    /* JADX WARN: Code duplicated, block: B:90:0x011f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0122  */
    /* JADX WARN: Code duplicated, block: B:93:0x0125  */
    /* JADX WARN: Code duplicated, block: B:95:0x0129  */
    /* JADX WARN: Code duplicated, block: B:96:0x012d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0130  */
    /* JADX WARN: Code duplicated, block: B:99:0x0133  */
    public static final void b(final fha fhaVar, final tc6 tc6Var, final Map map, boolean z, boolean z2, boolean z3, Composer composer, final int i2, final int i3) {
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        int i6;
        boolean z6;
        int i7;
        int i8;
        boolean z7;
        Map map2;
        final boolean z8;
        final boolean z9;
        final boolean z10;
        sm9 sm9VarU;
        bb5 bb5Var;
        boolean z11;
        int i9;
        final boolean z12;
        final boolean z13;
        rda rdaVar;
        final boolean z14;
        final String strA;
        uda udaVar;
        final uda udaVar2;
        a14 a14Var;
        String str;
        pea peaVar;
        pfa pfaVar;
        oea oeaVar;
        String str2;
        final v1b v1bVar;
        boolean z15;
        p73 p73Var;
        String str3;
        int i10;
        boolean z16;
        Map map3;
        p73 p73Var2;
        Object obj;
        qc6 qc6Var;
        boolean zG;
        Object objS;
        final boolean z17;
        fhaVar.getClass();
        ega egaVar = fhaVar.b;
        tc6Var.getClass();
        map.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-21179097);
        int i11 = (qc5Var.i(fhaVar) ? 4 : 2) | i2 | (qc5Var.i(tc6Var) ? 32 : 16) | (qc5Var.g(map) ? 256 : 128);
        int i12 = i3 & 8;
        if (i12 == 0) {
            if ((i2 & 3072) == 0) {
                z4 = z;
                i11 |= qc5Var.h(z4) ? 2048 : 1024;
            }
            i4 = i3 & 16;
            if (i4 != 0) {
                if ((i2 & 24576) == 0) {
                    z5 = z2;
                    if (qc5Var.h(z5)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i11 |= i5;
                }
                i6 = i3 & 32;
                if (i6 != 0) {
                    i8 = i11 | 196608;
                    z6 = z3;
                } else {
                    z6 = z3;
                    if (qc5Var.h(z6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i8 = i11 | i7;
                }
                if ((i8 & 74899) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (qc5Var.V(i8 & 1, z7)) {
                    if (i12 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    i9 = i8;
                    z12 = z11;
                    if (i4 != 0) {
                        z13 = false;
                    } else {
                        z13 = z5;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    } else {
                        z8 = z6;
                    }
                    rdaVar = (rda) qc5Var.k(pf6.d);
                    if (rdaVar == null) {
                        sm9VarU = qc5Var.u();
                        if (sm9VarU != null) {
                            return;
                        }
                        final int i13 = 0;
                        bb5Var = new bb5() { // from class: fga
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj2, Object obj3) {
                                int i14 = i13;
                                iic iicVar = iic.a;
                                int i15 = i2;
                                switch (i14) {
                                    case 0:
                                        ((Integer) obj3).getClass();
                                        int iH = bc3.h(i15 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH, i3);
                                        break;
                                    case 1:
                                        ((Integer) obj3).getClass();
                                        int iH2 = bc3.h(i15 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH2, i3);
                                        break;
                                    case 2:
                                        ((Integer) obj3).getClass();
                                        int iH3 = bc3.h(i15 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH3, i3);
                                        break;
                                    default:
                                        ((Integer) obj3).getClass();
                                        int iH4 = bc3.h(i15 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH4, i3);
                                        break;
                                }
                                return iicVar;
                            }
                        };
                    } else {
                        z14 = z13;
                        y68 y68VarB = m0f.b(rdaVar.a.j, qc5Var, 0);
                        strA = egaVar.a();
                        if (z12) {
                            udaVar = uda.Card;
                        } else if (z14) {
                            udaVar = uda.GroupBase;
                        } else {
                            udaVar = uda.SystemPush;
                        }
                        udaVar2 = udaVar;
                        a14Var = (a14) ((cy2) y68VarB.getValue()).d.get(strA);
                        if (a14Var == null && a14Var.k) {
                            str = fhaVar.a;
                        } else {
                            str = null;
                        }
                        if (egaVar instanceof pea) {
                            peaVar = (pea) egaVar;
                        } else {
                            peaVar = null;
                        }
                        if (peaVar != null) {
                            str2 = peaVar.b;
                        } else {
                            if (egaVar instanceof pfa) {
                                pfaVar = (pfa) egaVar;
                            } else {
                                pfaVar = null;
                            }
                            if (pfaVar != null) {
                                str2 = pfaVar.b;
                            } else {
                                if (egaVar instanceof oea) {
                                    oeaVar = (oea) egaVar;
                                } else {
                                    oeaVar = null;
                                }
                                if (oeaVar != null) {
                                    str2 = oeaVar.c;
                                } else {
                                    str2 = null;
                                }
                            }
                        }
                        v1bVar = (v1b) qc5Var.k(a);
                        if (str2 != null || v1bVar == null) {
                            qc5Var.e0(416849499);
                            qc5Var.q(false);
                            j48 j48Var = s43.a;
                            if (v1bVar != null) {
                                p73Var2 = v1bVar.d;
                                if (!(egaVar instanceof dga) || (egaVar instanceof bea)) {
                                    qc5Var.e0(416987883);
                                    obj = tc6Var.c;
                                    if (obj instanceof qc6) {
                                        qc6Var = (qc6) obj;
                                    } else {
                                        qc6Var = null;
                                    }
                                    if (qc6Var == null) {
                                        qc6Var = new qc6(null, null, null, null, null, null, null, null, null, null, 1023);
                                    }
                                    zG = qc5Var.g(v1bVar) | qc5Var.g(tc6Var);
                                    objS = qc5Var.S();
                                    if (zG || objS == j48Var) {
                                        Set set = eb3.a;
                                        p73Var2.getClass();
                                        w10 w10Var = p73Var2.a;
                                        pvc pvcVar = w10Var.S;
                                        yaa yaaVar = w10Var.R;
                                        cf3 cf3Var = w10Var.c;
                                        objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar, (jf3) null, 5), new u93(cf3Var, yaaVar, 0), new l83(2, cf3Var, yaaVar), new u93(cf3Var, yaaVar, 1), new w93(0, cf3Var, yaaVar), new i10(yaaVar, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var), "widget_executor").a(new kc6(new v83(w10Var.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                                        qc5Var.o0(objS);
                                    }
                                    qc5Var.c0(1121846412, strA);
                                    z17 = z8;
                                    pf6.d(strA, egaVar.b(), (tc6) objS, map, z12, z17, false, str, null, null, qc5Var, ((i9 << 3) & 64512) | (i9 & 458752), 832);
                                    qc5Var.q(false);
                                    qc5Var.q(false);
                                    sm9VarU = qc5Var.u();
                                    if (sm9VarU == null) {
                                        return;
                                    }
                                    final int i14 = 2;
                                    bb5Var = new bb5() { // from class: fga
                                        @Override // defpackage.bb5
                                        public final Object invoke(Object obj2, Object obj3) {
                                            int i15 = i14;
                                            iic iicVar = iic.a;
                                            int i16 = i2;
                                            switch (i15) {
                                                case 0:
                                                    ((Integer) obj3).getClass();
                                                    int iH = bc3.h(i16 | 1);
                                                    dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH, i3);
                                                    break;
                                                case 1:
                                                    ((Integer) obj3).getClass();
                                                    int iH2 = bc3.h(i16 | 1);
                                                    dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH2, i3);
                                                    break;
                                                case 2:
                                                    ((Integer) obj3).getClass();
                                                    int iH3 = bc3.h(i16 | 1);
                                                    dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH3, i3);
                                                    break;
                                                default:
                                                    ((Integer) obj3).getClass();
                                                    int iH4 = bc3.h(i16 | 1);
                                                    dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH4, i3);
                                                    break;
                                            }
                                            return iicVar;
                                        }
                                    };
                                } else {
                                    z15 = true;
                                }
                            } else {
                                z15 = true;
                            }
                            map2 = map;
                            qc5Var.e0(417864315);
                            qc5Var.q(false);
                            if (v1bVar != null) {
                                p73Var = v1bVar.d;
                            } else {
                                p73Var = null;
                            }
                            if (egaVar instanceof zfa) {
                                str3 = ((zfa) egaVar).b;
                            } else if (egaVar instanceof gfa) {
                                str3 = ((gfa) egaVar).b;
                            } else if (egaVar instanceof aga) {
                                str3 = ((aga) egaVar).b;
                            } else if (egaVar instanceof lfa) {
                                str3 = ((lfa) egaVar).b;
                            } else {
                                str3 = null;
                            }
                            if (p73Var != null || str3 == null) {
                                i10 = i9;
                                z16 = false;
                                qc5Var.e0(418144028);
                                qc5Var.q(false);
                                map3 = map2;
                            } else {
                                qc5Var.e0(418027561);
                                i10 = i9;
                                if ((i10 & 896) != 256) {
                                    z15 = false;
                                }
                                boolean zG2 = z15 | qc5Var.g(egaVar);
                                Object objS2 = qc5Var.S();
                                if (zG2 || objS2 == j48Var) {
                                    objS2 = jq7.j(map2, nb3.i(p73Var, new eda(str3, 2)));
                                    qc5Var.o0(objS2);
                                }
                                z16 = false;
                                qc5Var.q(false);
                                map3 = (Map) objS2;
                            }
                            qc5Var.c0(1121868639, strA);
                            pf6.d(strA, egaVar.b(), tc6.a(tc6Var, null, null, udaVar2, 223), map3, z12, z8, false, str, null, null, qc5Var, ((i10 << 3) & 57344) | (i10 & 458752), 832);
                            z9 = z12;
                            qc5Var.q(z16);
                            z10 = z14;
                        } else {
                            qc5Var.e0(414770856);
                            final boolean z18 = z8;
                            final String str4 = str;
                            final String str5 = str2;
                            a(str5, v1bVar, xse.k(1649274751, new Function3() { // from class: gga
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    ega egaVar2;
                                    int i15;
                                    jf3 jf3Var;
                                    boolean z19;
                                    jn2 jn2Var = (jn2) obj2;
                                    Composer composer2 = (Composer) obj3;
                                    int iIntValue = ((Integer) obj4).intValue();
                                    jn2Var.getClass();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= (iIntValue & 8) == 0 ? ((qc5) composer2).g(jn2Var) : ((qc5) composer2).i(jn2Var) ? 4 : 2;
                                    }
                                    qc5 qc5Var2 = (qc5) composer2;
                                    if (qc5Var2.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        v1b v1bVar2 = v1bVar;
                                        p73 p73Var3 = v1bVar2.d;
                                        tc6 tc6Var2 = tc6Var;
                                        Object obj5 = tc6Var2.c;
                                        qc6 qc6Var2 = obj5 instanceof qc6 ? (qc6) obj5 : null;
                                        if (qc6Var2 == null) {
                                            qc6Var2 = new qc6(null, null, null, null, null, null, null, null, null, null, 1023);
                                        }
                                        int i16 = iIntValue & 14;
                                        boolean zG3 = qc5Var2.g(tc6Var2) | (i16 == 4 || ((iIntValue & 8) != 0 && qc5Var2.g(jn2Var)));
                                        Object objS3 = qc5Var2.S();
                                        j48 j48Var2 = s43.a;
                                        if (zG3 || objS3 == j48Var2) {
                                            Map map4 = r93.a;
                                            p73Var3.getClass();
                                            qc6 qc6VarA = jn2Var.g;
                                            if (qc6VarA == null) {
                                                qc6VarA = qc6Var2.a(r93.j(p73Var3, jn2Var, false), "chat_room");
                                                jn2Var.g = qc6VarA;
                                            }
                                            objS3 = tc6.a(tc6Var2.b(qc6VarA), null, null, udaVar2, 223);
                                            qc5Var2.o0(objS3);
                                        }
                                        tc6 tc6Var3 = (tc6) objS3;
                                        Map mapJ = map;
                                        boolean zG4 = qc5Var2.g(mapJ) | (i16 == 4 || ((iIntValue & 8) != 0 && qc5Var2.g(jn2Var)));
                                        Object objS4 = qc5Var2.S();
                                        fha fhaVar2 = fhaVar;
                                        String str6 = str5;
                                        if (zG4 || objS4 == j48Var2) {
                                            if (fhaVar2.b instanceof pfa) {
                                                mapJ = jq7.j(mapJ, nb3.i(p73Var3, new gu1(p73Var3, str6)));
                                            }
                                            objS4 = r93.h(p73Var3, mapJ, jn2Var);
                                            qc5Var2.o0(objS4);
                                        }
                                        Map map5 = (Map) objS4;
                                        ega egaVar3 = fhaVar2.b;
                                        boolean z20 = egaVar3 instanceof oea;
                                        if (z20) {
                                            qc5Var2.e0(110130827);
                                            Object[] objArr = {jn2Var};
                                            boolean z21 = i16 == 4 || ((iIntValue & 8) != 0 && qc5Var2.i(jn2Var));
                                            Object objS5 = qc5Var2.S();
                                            if (z21 || objS5 == j48Var2) {
                                                objS5 = new eda(jn2Var, 1);
                                                qc5Var2.o0(objS5);
                                            }
                                            ma5 ma5Var = (ma5) objS5;
                                            i15 = i16;
                                            egaVar2 = egaVar3;
                                            jf3Var = null;
                                            v3f.a(objArr, true, ma5Var, qc5Var2, 48, 0);
                                            z19 = false;
                                        } else {
                                            egaVar2 = egaVar3;
                                            i15 = i16;
                                            jf3Var = null;
                                            z19 = false;
                                            qc5Var2.e0(-880838621);
                                        }
                                        qc5Var2.q(z19);
                                        boolean zI = (i15 == 4 || ((iIntValue & 8) != 0 && qc5Var2.i(jn2Var))) | qc5Var2.i(v1bVar2);
                                        Object objS6 = qc5Var2.S();
                                        if (zI || objS6 == j48Var2) {
                                            objS6 = new nu1(jn2Var, v1bVar2, jf3Var, 2);
                                            qc5Var2.o0(objS6);
                                        }
                                        xze.f((bb5) objS6, qc5Var2, jn2Var);
                                        if (z20) {
                                            qc5Var2.e0(-880453539);
                                            boolean zI2 = (i15 == 4 || ((iIntValue & 8) != 0 && qc5Var2.i(jn2Var))) | qc5Var2.i(v1bVar2);
                                            Object objS7 = qc5Var2.S();
                                            if (zI2 || objS7 == j48Var2) {
                                                objS7 = new nu1(jn2Var, v1bVar2, jf3Var, 3);
                                                qc5Var2.o0(objS7);
                                            }
                                            xze.f((bb5) objS7, qc5Var2, jn2Var);
                                            qc5Var2.q(false);
                                        } else {
                                            qc5Var2.e0(-880140253);
                                            qc5Var2.q(false);
                                        }
                                        String str7 = strA;
                                        qc5Var2.c0(110156545, qc5Var2.J(str7, str6));
                                        pf6.d(str7, egaVar2.b(), tc6Var3, map5, z12, z18, false, str4, null, null, qc5Var2, 0, 832);
                                        qc5Var2.q(false);
                                    } else {
                                        qc5Var2.Y();
                                    }
                                    return iic.a;
                                }
                            }, qc5Var), qc5Var, 448);
                            qc5Var.q(false);
                            sm9VarU = qc5Var.u();
                            if (sm9VarU == null) {
                                return;
                            }
                            final int i15 = 1;
                            bb5Var = new bb5() { // from class: fga
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj2, Object obj3) {
                                    int i16 = i15;
                                    iic iicVar = iic.a;
                                    int i17 = i2;
                                    switch (i16) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            int iH = bc3.h(i17 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z18, (Composer) obj2, iH, i3);
                                            break;
                                        case 1:
                                            ((Integer) obj3).getClass();
                                            int iH2 = bc3.h(i17 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z18, (Composer) obj2, iH2, i3);
                                            break;
                                        case 2:
                                            ((Integer) obj3).getClass();
                                            int iH3 = bc3.h(i17 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z18, (Composer) obj2, iH3, i3);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            int iH4 = bc3.h(i17 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z18, (Composer) obj2, iH4, i3);
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                        }
                    }
                    sm9VarU.d = bb5Var;
                }
                map2 = map;
                qc5Var.Y();
                z8 = z6;
                z9 = z4;
                z10 = z5;
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    final int i16 = 3;
                    final Map map4 = map2;
                    bb5Var = new bb5() { // from class: fga
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj2, Object obj3) {
                            int i17 = i16;
                            iic iicVar = iic.a;
                            int i18 = i2;
                            switch (i17) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iH = bc3.h(i18 | 1);
                                    dha.b(fhaVar, tc6Var, map4, z9, z10, z8, (Composer) obj2, iH, i3);
                                    break;
                                case 1:
                                    ((Integer) obj3).getClass();
                                    int iH2 = bc3.h(i18 | 1);
                                    dha.b(fhaVar, tc6Var, map4, z9, z10, z8, (Composer) obj2, iH2, i3);
                                    break;
                                case 2:
                                    ((Integer) obj3).getClass();
                                    int iH3 = bc3.h(i18 | 1);
                                    dha.b(fhaVar, tc6Var, map4, z9, z10, z8, (Composer) obj2, iH3, i3);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iH4 = bc3.h(i18 | 1);
                                    dha.b(fhaVar, tc6Var, map4, z9, z10, z8, (Composer) obj2, iH4, i3);
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    sm9VarU.d = bb5Var;
                }
            }
            i11 |= 24576;
            z5 = z2;
            i6 = i3 & 32;
            if (i6 != 0) {
                i8 = i11 | 196608;
                z6 = z3;
            } else {
                z6 = z3;
                if (qc5Var.h(z6)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i8 = i11 | i7;
            }
            if ((i8 & 74899) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (qc5Var.V(i8 & 1, z7)) {
                if (i12 != 0) {
                    z11 = false;
                } else {
                    z11 = z4;
                }
                i9 = i8;
                z12 = z11;
                if (i4 != 0) {
                    z13 = false;
                } else {
                    z13 = z5;
                }
                if (i6 != 0) {
                    z8 = false;
                } else {
                    z8 = z6;
                }
                rdaVar = (rda) qc5Var.k(pf6.d);
                if (rdaVar == null) {
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        return;
                    }
                    final int i17 = 0;
                    bb5Var = new bb5() { // from class: fga
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj2, Object obj3) {
                            int i18 = i17;
                            iic iicVar = iic.a;
                            int i19 = i2;
                            switch (i18) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iH = bc3.h(i19 | 1);
                                    dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH, i3);
                                    break;
                                case 1:
                                    ((Integer) obj3).getClass();
                                    int iH2 = bc3.h(i19 | 1);
                                    dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH2, i3);
                                    break;
                                case 2:
                                    ((Integer) obj3).getClass();
                                    int iH3 = bc3.h(i19 | 1);
                                    dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH3, i3);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iH4 = bc3.h(i19 | 1);
                                    dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH4, i3);
                                    break;
                            }
                            return iicVar;
                        }
                    };
                } else {
                    z14 = z13;
                    y68 y68VarB2 = m0f.b(rdaVar.a.j, qc5Var, 0);
                    strA = egaVar.a();
                    if (z12) {
                        udaVar = uda.Card;
                    } else if (z14) {
                        udaVar = uda.GroupBase;
                    } else {
                        udaVar = uda.SystemPush;
                    }
                    udaVar2 = udaVar;
                    a14Var = (a14) ((cy2) y68VarB2.getValue()).d.get(strA);
                    if (a14Var == null) {
                        str = null;
                    } else {
                        str = null;
                    }
                    if (egaVar instanceof pea) {
                        peaVar = (pea) egaVar;
                    } else {
                        peaVar = null;
                    }
                    if (peaVar != null) {
                        str2 = peaVar.b;
                    } else {
                        if (egaVar instanceof pfa) {
                            pfaVar = (pfa) egaVar;
                        } else {
                            pfaVar = null;
                        }
                        if (pfaVar != null) {
                            str2 = pfaVar.b;
                        } else {
                            if (egaVar instanceof oea) {
                                oeaVar = (oea) egaVar;
                            } else {
                                oeaVar = null;
                            }
                            if (oeaVar != null) {
                                str2 = oeaVar.c;
                            } else {
                                str2 = null;
                            }
                        }
                    }
                    v1bVar = (v1b) qc5Var.k(a);
                    if (str2 != null) {
                        qc5Var.e0(416849499);
                        qc5Var.q(false);
                        j48 j48Var2 = s43.a;
                        if (v1bVar != null) {
                            p73Var2 = v1bVar.d;
                            if (egaVar instanceof dga) {
                            }
                            qc5Var.e0(416987883);
                            obj = tc6Var.c;
                            if (obj instanceof qc6) {
                                qc6Var = (qc6) obj;
                            } else {
                                qc6Var = null;
                            }
                            if (qc6Var == null) {
                                qc6Var = new qc6(null, null, null, null, null, null, null, null, null, null, 1023);
                            }
                            zG = qc5Var.g(v1bVar) | qc5Var.g(tc6Var);
                            objS = qc5Var.S();
                            if (zG) {
                                Set set2 = eb3.a;
                                p73Var2.getClass();
                                w10 w10Var2 = p73Var2.a;
                                pvc pvcVar2 = w10Var2.S;
                                yaa yaaVar2 = w10Var2.R;
                                cf3 cf3Var2 = w10Var2.c;
                                objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar2, (jf3) null, 5), new u93(cf3Var2, yaaVar2, 0), new l83(2, cf3Var2, yaaVar2), new u93(cf3Var2, yaaVar2, 1), new w93(0, cf3Var2, yaaVar2), new i10(yaaVar2, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var2), "widget_executor").a(new kc6(new v83(w10Var2.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                                qc5Var.o0(objS);
                            } else {
                                Set set3 = eb3.a;
                                p73Var2.getClass();
                                w10 w10Var3 = p73Var2.a;
                                pvc pvcVar3 = w10Var3.S;
                                yaa yaaVar3 = w10Var3.R;
                                cf3 cf3Var3 = w10Var3.c;
                                objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar3, (jf3) null, 5), new u93(cf3Var3, yaaVar3, 0), new l83(2, cf3Var3, yaaVar3), new u93(cf3Var3, yaaVar3, 1), new w93(0, cf3Var3, yaaVar3), new i10(yaaVar3, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var3), "widget_executor").a(new kc6(new v83(w10Var3.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                                qc5Var.o0(objS);
                            }
                            qc5Var.c0(1121846412, strA);
                            z17 = z8;
                            pf6.d(strA, egaVar.b(), (tc6) objS, map, z12, z17, false, str, null, null, qc5Var, ((i9 << 3) & 64512) | (i9 & 458752), 832);
                            qc5Var.q(false);
                            qc5Var.q(false);
                            sm9VarU = qc5Var.u();
                            if (sm9VarU == null) {
                                return;
                            }
                            final int i18 = 2;
                            bb5Var = new bb5() { // from class: fga
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj2, Object obj3) {
                                    int i19 = i18;
                                    iic iicVar = iic.a;
                                    int i110 = i2;
                                    switch (i19) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            int iH = bc3.h(i110 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH, i3);
                                            break;
                                        case 1:
                                            ((Integer) obj3).getClass();
                                            int iH2 = bc3.h(i110 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH2, i3);
                                            break;
                                        case 2:
                                            ((Integer) obj3).getClass();
                                            int iH3 = bc3.h(i110 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH3, i3);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            int iH4 = bc3.h(i110 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH4, i3);
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                        } else {
                            z15 = true;
                        }
                        map2 = map;
                        qc5Var.e0(417864315);
                        qc5Var.q(false);
                        if (v1bVar != null) {
                            p73Var = v1bVar.d;
                        } else {
                            p73Var = null;
                        }
                        if (egaVar instanceof zfa) {
                            str3 = ((zfa) egaVar).b;
                        } else if (egaVar instanceof gfa) {
                            str3 = ((gfa) egaVar).b;
                        } else if (egaVar instanceof aga) {
                            str3 = ((aga) egaVar).b;
                        } else if (egaVar instanceof lfa) {
                            str3 = ((lfa) egaVar).b;
                        } else {
                            str3 = null;
                        }
                        if (p73Var != null) {
                            i10 = i9;
                            z16 = false;
                            qc5Var.e0(418144028);
                            qc5Var.q(false);
                            map3 = map2;
                        } else {
                            i10 = i9;
                            z16 = false;
                            qc5Var.e0(418144028);
                            qc5Var.q(false);
                            map3 = map2;
                        }
                        qc5Var.c0(1121868639, strA);
                        pf6.d(strA, egaVar.b(), tc6.a(tc6Var, null, null, udaVar2, 223), map3, z12, z8, false, str, null, null, qc5Var, ((i10 << 3) & 57344) | (i10 & 458752), 832);
                        z9 = z12;
                        qc5Var.q(z16);
                        z10 = z14;
                    } else {
                        qc5Var.e0(416849499);
                        qc5Var.q(false);
                        j48 j48Var3 = s43.a;
                        if (v1bVar != null) {
                            p73Var2 = v1bVar.d;
                            if (egaVar instanceof dga) {
                            }
                            qc5Var.e0(416987883);
                            obj = tc6Var.c;
                            if (obj instanceof qc6) {
                                qc6Var = (qc6) obj;
                            } else {
                                qc6Var = null;
                            }
                            if (qc6Var == null) {
                                qc6Var = new qc6(null, null, null, null, null, null, null, null, null, null, 1023);
                            }
                            zG = qc5Var.g(v1bVar) | qc5Var.g(tc6Var);
                            objS = qc5Var.S();
                            if (zG) {
                                Set set4 = eb3.a;
                                p73Var2.getClass();
                                w10 w10Var4 = p73Var2.a;
                                pvc pvcVar4 = w10Var4.S;
                                yaa yaaVar4 = w10Var4.R;
                                cf3 cf3Var4 = w10Var4.c;
                                objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar4, (jf3) null, 5), new u93(cf3Var4, yaaVar4, 0), new l83(2, cf3Var4, yaaVar4), new u93(cf3Var4, yaaVar4, 1), new w93(0, cf3Var4, yaaVar4), new i10(yaaVar4, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var4), "widget_executor").a(new kc6(new v83(w10Var4.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                                qc5Var.o0(objS);
                            } else {
                                Set set5 = eb3.a;
                                p73Var2.getClass();
                                w10 w10Var5 = p73Var2.a;
                                pvc pvcVar5 = w10Var5.S;
                                yaa yaaVar5 = w10Var5.R;
                                cf3 cf3Var5 = w10Var5.c;
                                objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar5, (jf3) null, 5), new u93(cf3Var5, yaaVar5, 0), new l83(2, cf3Var5, yaaVar5), new u93(cf3Var5, yaaVar5, 1), new w93(0, cf3Var5, yaaVar5), new i10(yaaVar5, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var5), "widget_executor").a(new kc6(new v83(w10Var5.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                                qc5Var.o0(objS);
                            }
                            qc5Var.c0(1121846412, strA);
                            z17 = z8;
                            pf6.d(strA, egaVar.b(), (tc6) objS, map, z12, z17, false, str, null, null, qc5Var, ((i9 << 3) & 64512) | (i9 & 458752), 832);
                            qc5Var.q(false);
                            qc5Var.q(false);
                            sm9VarU = qc5Var.u();
                            if (sm9VarU == null) {
                                return;
                            }
                            final int i19 = 2;
                            bb5Var = new bb5() { // from class: fga
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj2, Object obj3) {
                                    int i110 = i19;
                                    iic iicVar = iic.a;
                                    int i111 = i2;
                                    switch (i110) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            int iH = bc3.h(i111 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH, i3);
                                            break;
                                        case 1:
                                            ((Integer) obj3).getClass();
                                            int iH2 = bc3.h(i111 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH2, i3);
                                            break;
                                        case 2:
                                            ((Integer) obj3).getClass();
                                            int iH3 = bc3.h(i111 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH3, i3);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            int iH4 = bc3.h(i111 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH4, i3);
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                        } else {
                            z15 = true;
                        }
                        map2 = map;
                        qc5Var.e0(417864315);
                        qc5Var.q(false);
                        if (v1bVar != null) {
                            p73Var = v1bVar.d;
                        } else {
                            p73Var = null;
                        }
                        if (egaVar instanceof zfa) {
                            str3 = ((zfa) egaVar).b;
                        } else if (egaVar instanceof gfa) {
                            str3 = ((gfa) egaVar).b;
                        } else if (egaVar instanceof aga) {
                            str3 = ((aga) egaVar).b;
                        } else if (egaVar instanceof lfa) {
                            str3 = ((lfa) egaVar).b;
                        } else {
                            str3 = null;
                        }
                        if (p73Var != null) {
                            i10 = i9;
                            z16 = false;
                            qc5Var.e0(418144028);
                            qc5Var.q(false);
                            map3 = map2;
                        } else {
                            i10 = i9;
                            z16 = false;
                            qc5Var.e0(418144028);
                            qc5Var.q(false);
                            map3 = map2;
                        }
                        qc5Var.c0(1121868639, strA);
                        pf6.d(strA, egaVar.b(), tc6.a(tc6Var, null, null, udaVar2, 223), map3, z12, z8, false, str, null, null, qc5Var, ((i10 << 3) & 57344) | (i10 & 458752), 832);
                        z9 = z12;
                        qc5Var.q(z16);
                        z10 = z14;
                    }
                }
                sm9VarU.d = bb5Var;
            }
            map2 = map;
            qc5Var.Y();
            z8 = z6;
            z9 = z4;
            z10 = z5;
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                final int i110 = 3;
                final Map map5 = map2;
                bb5Var = new bb5() { // from class: fga
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj2, Object obj3) {
                        int i111 = i110;
                        iic iicVar = iic.a;
                        int i112 = i2;
                        switch (i111) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iH = bc3.h(i112 | 1);
                                dha.b(fhaVar, tc6Var, map5, z9, z10, z8, (Composer) obj2, iH, i3);
                                break;
                            case 1:
                                ((Integer) obj3).getClass();
                                int iH2 = bc3.h(i112 | 1);
                                dha.b(fhaVar, tc6Var, map5, z9, z10, z8, (Composer) obj2, iH2, i3);
                                break;
                            case 2:
                                ((Integer) obj3).getClass();
                                int iH3 = bc3.h(i112 | 1);
                                dha.b(fhaVar, tc6Var, map5, z9, z10, z8, (Composer) obj2, iH3, i3);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iH4 = bc3.h(i112 | 1);
                                dha.b(fhaVar, tc6Var, map5, z9, z10, z8, (Composer) obj2, iH4, i3);
                                break;
                        }
                        return iicVar;
                    }
                };
                sm9VarU.d = bb5Var;
            }
        }
        i11 |= 3072;
        z4 = z;
        i4 = i3 & 16;
        if (i4 != 0) {
            if ((i2 & 24576) == 0) {
                z5 = z2;
                if (qc5Var.h(z5)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i11 |= i5;
            }
            i6 = i3 & 32;
            if (i6 != 0) {
                i8 = i11 | 196608;
                z6 = z3;
            } else {
                z6 = z3;
                if (qc5Var.h(z6)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i8 = i11 | i7;
            }
            if ((i8 & 74899) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (qc5Var.V(i8 & 1, z7)) {
                if (i12 != 0) {
                    z11 = false;
                } else {
                    z11 = z4;
                }
                i9 = i8;
                z12 = z11;
                if (i4 != 0) {
                    z13 = false;
                } else {
                    z13 = z5;
                }
                if (i6 != 0) {
                    z8 = false;
                } else {
                    z8 = z6;
                }
                rdaVar = (rda) qc5Var.k(pf6.d);
                if (rdaVar == null) {
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        return;
                    }
                    final int i111 = 0;
                    bb5Var = new bb5() { // from class: fga
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj2, Object obj3) {
                            int i112 = i111;
                            iic iicVar = iic.a;
                            int i113 = i2;
                            switch (i112) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iH = bc3.h(i113 | 1);
                                    dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH, i3);
                                    break;
                                case 1:
                                    ((Integer) obj3).getClass();
                                    int iH2 = bc3.h(i113 | 1);
                                    dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH2, i3);
                                    break;
                                case 2:
                                    ((Integer) obj3).getClass();
                                    int iH3 = bc3.h(i113 | 1);
                                    dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH3, i3);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iH4 = bc3.h(i113 | 1);
                                    dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH4, i3);
                                    break;
                            }
                            return iicVar;
                        }
                    };
                } else {
                    z14 = z13;
                    y68 y68VarB3 = m0f.b(rdaVar.a.j, qc5Var, 0);
                    strA = egaVar.a();
                    if (z12) {
                        udaVar = uda.Card;
                    } else if (z14) {
                        udaVar = uda.GroupBase;
                    } else {
                        udaVar = uda.SystemPush;
                    }
                    udaVar2 = udaVar;
                    a14Var = (a14) ((cy2) y68VarB3.getValue()).d.get(strA);
                    if (a14Var == null) {
                        str = null;
                    } else {
                        str = null;
                    }
                    if (egaVar instanceof pea) {
                        peaVar = (pea) egaVar;
                    } else {
                        peaVar = null;
                    }
                    if (peaVar != null) {
                        str2 = peaVar.b;
                    } else {
                        if (egaVar instanceof pfa) {
                            pfaVar = (pfa) egaVar;
                        } else {
                            pfaVar = null;
                        }
                        if (pfaVar != null) {
                            str2 = pfaVar.b;
                        } else {
                            if (egaVar instanceof oea) {
                                oeaVar = (oea) egaVar;
                            } else {
                                oeaVar = null;
                            }
                            if (oeaVar != null) {
                                str2 = oeaVar.c;
                            } else {
                                str2 = null;
                            }
                        }
                    }
                    v1bVar = (v1b) qc5Var.k(a);
                    if (str2 != null) {
                        qc5Var.e0(416849499);
                        qc5Var.q(false);
                        j48 j48Var4 = s43.a;
                        if (v1bVar != null) {
                            p73Var2 = v1bVar.d;
                            if (egaVar instanceof dga) {
                            }
                            qc5Var.e0(416987883);
                            obj = tc6Var.c;
                            if (obj instanceof qc6) {
                                qc6Var = (qc6) obj;
                            } else {
                                qc6Var = null;
                            }
                            if (qc6Var == null) {
                                qc6Var = new qc6(null, null, null, null, null, null, null, null, null, null, 1023);
                            }
                            zG = qc5Var.g(v1bVar) | qc5Var.g(tc6Var);
                            objS = qc5Var.S();
                            if (zG) {
                                Set set6 = eb3.a;
                                p73Var2.getClass();
                                w10 w10Var6 = p73Var2.a;
                                pvc pvcVar6 = w10Var6.S;
                                yaa yaaVar6 = w10Var6.R;
                                cf3 cf3Var6 = w10Var6.c;
                                objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar6, (jf3) null, 5), new u93(cf3Var6, yaaVar6, 0), new l83(2, cf3Var6, yaaVar6), new u93(cf3Var6, yaaVar6, 1), new w93(0, cf3Var6, yaaVar6), new i10(yaaVar6, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var6), "widget_executor").a(new kc6(new v83(w10Var6.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                                qc5Var.o0(objS);
                            } else {
                                Set set7 = eb3.a;
                                p73Var2.getClass();
                                w10 w10Var7 = p73Var2.a;
                                pvc pvcVar7 = w10Var7.S;
                                yaa yaaVar7 = w10Var7.R;
                                cf3 cf3Var7 = w10Var7.c;
                                objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar7, (jf3) null, 5), new u93(cf3Var7, yaaVar7, 0), new l83(2, cf3Var7, yaaVar7), new u93(cf3Var7, yaaVar7, 1), new w93(0, cf3Var7, yaaVar7), new i10(yaaVar7, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var7), "widget_executor").a(new kc6(new v83(w10Var7.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                                qc5Var.o0(objS);
                            }
                            qc5Var.c0(1121846412, strA);
                            z17 = z8;
                            pf6.d(strA, egaVar.b(), (tc6) objS, map, z12, z17, false, str, null, null, qc5Var, ((i9 << 3) & 64512) | (i9 & 458752), 832);
                            qc5Var.q(false);
                            qc5Var.q(false);
                            sm9VarU = qc5Var.u();
                            if (sm9VarU == null) {
                                return;
                            }
                            final int i112 = 2;
                            bb5Var = new bb5() { // from class: fga
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj2, Object obj3) {
                                    int i113 = i112;
                                    iic iicVar = iic.a;
                                    int i114 = i2;
                                    switch (i113) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            int iH = bc3.h(i114 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH, i3);
                                            break;
                                        case 1:
                                            ((Integer) obj3).getClass();
                                            int iH2 = bc3.h(i114 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH2, i3);
                                            break;
                                        case 2:
                                            ((Integer) obj3).getClass();
                                            int iH3 = bc3.h(i114 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH3, i3);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            int iH4 = bc3.h(i114 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH4, i3);
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                        } else {
                            z15 = true;
                        }
                        map2 = map;
                        qc5Var.e0(417864315);
                        qc5Var.q(false);
                        if (v1bVar != null) {
                            p73Var = v1bVar.d;
                        } else {
                            p73Var = null;
                        }
                        if (egaVar instanceof zfa) {
                            str3 = ((zfa) egaVar).b;
                        } else if (egaVar instanceof gfa) {
                            str3 = ((gfa) egaVar).b;
                        } else if (egaVar instanceof aga) {
                            str3 = ((aga) egaVar).b;
                        } else if (egaVar instanceof lfa) {
                            str3 = ((lfa) egaVar).b;
                        } else {
                            str3 = null;
                        }
                        if (p73Var != null) {
                            i10 = i9;
                            z16 = false;
                            qc5Var.e0(418144028);
                            qc5Var.q(false);
                            map3 = map2;
                        } else {
                            i10 = i9;
                            z16 = false;
                            qc5Var.e0(418144028);
                            qc5Var.q(false);
                            map3 = map2;
                        }
                        qc5Var.c0(1121868639, strA);
                        pf6.d(strA, egaVar.b(), tc6.a(tc6Var, null, null, udaVar2, 223), map3, z12, z8, false, str, null, null, qc5Var, ((i10 << 3) & 57344) | (i10 & 458752), 832);
                        z9 = z12;
                        qc5Var.q(z16);
                        z10 = z14;
                    } else {
                        qc5Var.e0(416849499);
                        qc5Var.q(false);
                        j48 j48Var5 = s43.a;
                        if (v1bVar != null) {
                            p73Var2 = v1bVar.d;
                            if (egaVar instanceof dga) {
                            }
                            qc5Var.e0(416987883);
                            obj = tc6Var.c;
                            if (obj instanceof qc6) {
                                qc6Var = (qc6) obj;
                            } else {
                                qc6Var = null;
                            }
                            if (qc6Var == null) {
                                qc6Var = new qc6(null, null, null, null, null, null, null, null, null, null, 1023);
                            }
                            zG = qc5Var.g(v1bVar) | qc5Var.g(tc6Var);
                            objS = qc5Var.S();
                            if (zG) {
                                Set set8 = eb3.a;
                                p73Var2.getClass();
                                w10 w10Var8 = p73Var2.a;
                                pvc pvcVar8 = w10Var8.S;
                                yaa yaaVar8 = w10Var8.R;
                                cf3 cf3Var8 = w10Var8.c;
                                objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar8, (jf3) null, 5), new u93(cf3Var8, yaaVar8, 0), new l83(2, cf3Var8, yaaVar8), new u93(cf3Var8, yaaVar8, 1), new w93(0, cf3Var8, yaaVar8), new i10(yaaVar8, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var8), "widget_executor").a(new kc6(new v83(w10Var8.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                                qc5Var.o0(objS);
                            } else {
                                Set set9 = eb3.a;
                                p73Var2.getClass();
                                w10 w10Var9 = p73Var2.a;
                                pvc pvcVar9 = w10Var9.S;
                                yaa yaaVar9 = w10Var9.R;
                                cf3 cf3Var9 = w10Var9.c;
                                objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar9, (jf3) null, 5), new u93(cf3Var9, yaaVar9, 0), new l83(2, cf3Var9, yaaVar9), new u93(cf3Var9, yaaVar9, 1), new w93(0, cf3Var9, yaaVar9), new i10(yaaVar9, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var9), "widget_executor").a(new kc6(new v83(w10Var9.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                                qc5Var.o0(objS);
                            }
                            qc5Var.c0(1121846412, strA);
                            z17 = z8;
                            pf6.d(strA, egaVar.b(), (tc6) objS, map, z12, z17, false, str, null, null, qc5Var, ((i9 << 3) & 64512) | (i9 & 458752), 832);
                            qc5Var.q(false);
                            qc5Var.q(false);
                            sm9VarU = qc5Var.u();
                            if (sm9VarU == null) {
                                return;
                            }
                            final int i113 = 2;
                            bb5Var = new bb5() { // from class: fga
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj2, Object obj3) {
                                    int i114 = i113;
                                    iic iicVar = iic.a;
                                    int i115 = i2;
                                    switch (i114) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            int iH = bc3.h(i115 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH, i3);
                                            break;
                                        case 1:
                                            ((Integer) obj3).getClass();
                                            int iH2 = bc3.h(i115 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH2, i3);
                                            break;
                                        case 2:
                                            ((Integer) obj3).getClass();
                                            int iH3 = bc3.h(i115 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH3, i3);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            int iH4 = bc3.h(i115 | 1);
                                            dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH4, i3);
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                        } else {
                            z15 = true;
                        }
                        map2 = map;
                        qc5Var.e0(417864315);
                        qc5Var.q(false);
                        if (v1bVar != null) {
                            p73Var = v1bVar.d;
                        } else {
                            p73Var = null;
                        }
                        if (egaVar instanceof zfa) {
                            str3 = ((zfa) egaVar).b;
                        } else if (egaVar instanceof gfa) {
                            str3 = ((gfa) egaVar).b;
                        } else if (egaVar instanceof aga) {
                            str3 = ((aga) egaVar).b;
                        } else if (egaVar instanceof lfa) {
                            str3 = ((lfa) egaVar).b;
                        } else {
                            str3 = null;
                        }
                        if (p73Var != null) {
                            i10 = i9;
                            z16 = false;
                            qc5Var.e0(418144028);
                            qc5Var.q(false);
                            map3 = map2;
                        } else {
                            i10 = i9;
                            z16 = false;
                            qc5Var.e0(418144028);
                            qc5Var.q(false);
                            map3 = map2;
                        }
                        qc5Var.c0(1121868639, strA);
                        pf6.d(strA, egaVar.b(), tc6.a(tc6Var, null, null, udaVar2, 223), map3, z12, z8, false, str, null, null, qc5Var, ((i10 << 3) & 57344) | (i10 & 458752), 832);
                        z9 = z12;
                        qc5Var.q(z16);
                        z10 = z14;
                    }
                }
                sm9VarU.d = bb5Var;
            }
            map2 = map;
            qc5Var.Y();
            z8 = z6;
            z9 = z4;
            z10 = z5;
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                final int i114 = 3;
                final Map map6 = map2;
                bb5Var = new bb5() { // from class: fga
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj2, Object obj3) {
                        int i115 = i114;
                        iic iicVar = iic.a;
                        int i116 = i2;
                        switch (i115) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iH = bc3.h(i116 | 1);
                                dha.b(fhaVar, tc6Var, map6, z9, z10, z8, (Composer) obj2, iH, i3);
                                break;
                            case 1:
                                ((Integer) obj3).getClass();
                                int iH2 = bc3.h(i116 | 1);
                                dha.b(fhaVar, tc6Var, map6, z9, z10, z8, (Composer) obj2, iH2, i3);
                                break;
                            case 2:
                                ((Integer) obj3).getClass();
                                int iH3 = bc3.h(i116 | 1);
                                dha.b(fhaVar, tc6Var, map6, z9, z10, z8, (Composer) obj2, iH3, i3);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iH4 = bc3.h(i116 | 1);
                                dha.b(fhaVar, tc6Var, map6, z9, z10, z8, (Composer) obj2, iH4, i3);
                                break;
                        }
                        return iicVar;
                    }
                };
                sm9VarU.d = bb5Var;
            }
        }
        i11 |= 24576;
        z5 = z2;
        i6 = i3 & 32;
        if (i6 != 0) {
            i8 = i11 | 196608;
            z6 = z3;
        } else {
            z6 = z3;
            if (qc5Var.h(z6)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i8 = i11 | i7;
        }
        if ((i8 & 74899) != 74898) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (qc5Var.V(i8 & 1, z7)) {
            if (i12 != 0) {
                z11 = false;
            } else {
                z11 = z4;
            }
            i9 = i8;
            z12 = z11;
            if (i4 != 0) {
                z13 = false;
            } else {
                z13 = z5;
            }
            if (i6 != 0) {
                z8 = false;
            } else {
                z8 = z6;
            }
            rdaVar = (rda) qc5Var.k(pf6.d);
            if (rdaVar == null) {
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    return;
                }
                final int i115 = 0;
                bb5Var = new bb5() { // from class: fga
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj2, Object obj3) {
                        int i116 = i115;
                        iic iicVar = iic.a;
                        int i117 = i2;
                        switch (i116) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iH = bc3.h(i117 | 1);
                                dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH, i3);
                                break;
                            case 1:
                                ((Integer) obj3).getClass();
                                int iH2 = bc3.h(i117 | 1);
                                dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH2, i3);
                                break;
                            case 2:
                                ((Integer) obj3).getClass();
                                int iH3 = bc3.h(i117 | 1);
                                dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH3, i3);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iH4 = bc3.h(i117 | 1);
                                dha.b(fhaVar, tc6Var, map, z12, z13, z8, (Composer) obj2, iH4, i3);
                                break;
                        }
                        return iicVar;
                    }
                };
            } else {
                z14 = z13;
                y68 y68VarB4 = m0f.b(rdaVar.a.j, qc5Var, 0);
                strA = egaVar.a();
                if (z12) {
                    udaVar = uda.Card;
                } else if (z14) {
                    udaVar = uda.GroupBase;
                } else {
                    udaVar = uda.SystemPush;
                }
                udaVar2 = udaVar;
                a14Var = (a14) ((cy2) y68VarB4.getValue()).d.get(strA);
                if (a14Var == null) {
                    str = null;
                } else {
                    str = null;
                }
                if (egaVar instanceof pea) {
                    peaVar = (pea) egaVar;
                } else {
                    peaVar = null;
                }
                if (peaVar != null) {
                    str2 = peaVar.b;
                } else {
                    if (egaVar instanceof pfa) {
                        pfaVar = (pfa) egaVar;
                    } else {
                        pfaVar = null;
                    }
                    if (pfaVar != null) {
                        str2 = pfaVar.b;
                    } else {
                        if (egaVar instanceof oea) {
                            oeaVar = (oea) egaVar;
                        } else {
                            oeaVar = null;
                        }
                        if (oeaVar != null) {
                            str2 = oeaVar.c;
                        } else {
                            str2 = null;
                        }
                    }
                }
                v1bVar = (v1b) qc5Var.k(a);
                if (str2 != null) {
                    qc5Var.e0(416849499);
                    qc5Var.q(false);
                    j48 j48Var6 = s43.a;
                    if (v1bVar != null) {
                        p73Var2 = v1bVar.d;
                        if (egaVar instanceof dga) {
                        }
                        qc5Var.e0(416987883);
                        obj = tc6Var.c;
                        if (obj instanceof qc6) {
                            qc6Var = (qc6) obj;
                        } else {
                            qc6Var = null;
                        }
                        if (qc6Var == null) {
                            qc6Var = new qc6(null, null, null, null, null, null, null, null, null, null, 1023);
                        }
                        zG = qc5Var.g(v1bVar) | qc5Var.g(tc6Var);
                        objS = qc5Var.S();
                        if (zG) {
                            Set set10 = eb3.a;
                            p73Var2.getClass();
                            w10 w10Var10 = p73Var2.a;
                            pvc pvcVar10 = w10Var10.S;
                            yaa yaaVar10 = w10Var10.R;
                            cf3 cf3Var10 = w10Var10.c;
                            objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar10, (jf3) null, 5), new u93(cf3Var10, yaaVar10, 0), new l83(2, cf3Var10, yaaVar10), new u93(cf3Var10, yaaVar10, 1), new w93(0, cf3Var10, yaaVar10), new i10(yaaVar10, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var10), "widget_executor").a(new kc6(new v83(w10Var10.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                            qc5Var.o0(objS);
                        } else {
                            Set set11 = eb3.a;
                            p73Var2.getClass();
                            w10 w10Var11 = p73Var2.a;
                            pvc pvcVar11 = w10Var11.S;
                            yaa yaaVar11 = w10Var11.R;
                            cf3 cf3Var11 = w10Var11.c;
                            objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar11, (jf3) null, 5), new u93(cf3Var11, yaaVar11, 0), new l83(2, cf3Var11, yaaVar11), new u93(cf3Var11, yaaVar11, 1), new w93(0, cf3Var11, yaaVar11), new i10(yaaVar11, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var11), "widget_executor").a(new kc6(new v83(w10Var11.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                            qc5Var.o0(objS);
                        }
                        qc5Var.c0(1121846412, strA);
                        z17 = z8;
                        pf6.d(strA, egaVar.b(), (tc6) objS, map, z12, z17, false, str, null, null, qc5Var, ((i9 << 3) & 64512) | (i9 & 458752), 832);
                        qc5Var.q(false);
                        qc5Var.q(false);
                        sm9VarU = qc5Var.u();
                        if (sm9VarU == null) {
                            return;
                        }
                        final int i116 = 2;
                        bb5Var = new bb5() { // from class: fga
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj2, Object obj3) {
                                int i117 = i116;
                                iic iicVar = iic.a;
                                int i118 = i2;
                                switch (i117) {
                                    case 0:
                                        ((Integer) obj3).getClass();
                                        int iH = bc3.h(i118 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH, i3);
                                        break;
                                    case 1:
                                        ((Integer) obj3).getClass();
                                        int iH2 = bc3.h(i118 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH2, i3);
                                        break;
                                    case 2:
                                        ((Integer) obj3).getClass();
                                        int iH3 = bc3.h(i118 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH3, i3);
                                        break;
                                    default:
                                        ((Integer) obj3).getClass();
                                        int iH4 = bc3.h(i118 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH4, i3);
                                        break;
                                }
                                return iicVar;
                            }
                        };
                    } else {
                        z15 = true;
                    }
                    map2 = map;
                    qc5Var.e0(417864315);
                    qc5Var.q(false);
                    if (v1bVar != null) {
                        p73Var = v1bVar.d;
                    } else {
                        p73Var = null;
                    }
                    if (egaVar instanceof zfa) {
                        str3 = ((zfa) egaVar).b;
                    } else if (egaVar instanceof gfa) {
                        str3 = ((gfa) egaVar).b;
                    } else if (egaVar instanceof aga) {
                        str3 = ((aga) egaVar).b;
                    } else if (egaVar instanceof lfa) {
                        str3 = ((lfa) egaVar).b;
                    } else {
                        str3 = null;
                    }
                    if (p73Var != null) {
                        i10 = i9;
                        z16 = false;
                        qc5Var.e0(418144028);
                        qc5Var.q(false);
                        map3 = map2;
                    } else {
                        i10 = i9;
                        z16 = false;
                        qc5Var.e0(418144028);
                        qc5Var.q(false);
                        map3 = map2;
                    }
                    qc5Var.c0(1121868639, strA);
                    pf6.d(strA, egaVar.b(), tc6.a(tc6Var, null, null, udaVar2, 223), map3, z12, z8, false, str, null, null, qc5Var, ((i10 << 3) & 57344) | (i10 & 458752), 832);
                    z9 = z12;
                    qc5Var.q(z16);
                    z10 = z14;
                } else {
                    qc5Var.e0(416849499);
                    qc5Var.q(false);
                    j48 j48Var7 = s43.a;
                    if (v1bVar != null) {
                        p73Var2 = v1bVar.d;
                        if (egaVar instanceof dga) {
                        }
                        qc5Var.e0(416987883);
                        obj = tc6Var.c;
                        if (obj instanceof qc6) {
                            qc6Var = (qc6) obj;
                        } else {
                            qc6Var = null;
                        }
                        if (qc6Var == null) {
                            qc6Var = new qc6(null, null, null, null, null, null, null, null, null, null, 1023);
                        }
                        zG = qc5Var.g(v1bVar) | qc5Var.g(tc6Var);
                        objS = qc5Var.S();
                        if (zG) {
                            Set set12 = eb3.a;
                            p73Var2.getClass();
                            w10 w10Var12 = p73Var2.a;
                            pvc pvcVar12 = w10Var12.S;
                            yaa yaaVar12 = w10Var12.R;
                            cf3 cf3Var12 = w10Var12.c;
                            objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar12, (jf3) null, 5), new u93(cf3Var12, yaaVar12, 0), new l83(2, cf3Var12, yaaVar12), new u93(cf3Var12, yaaVar12, 1), new w93(0, cf3Var12, yaaVar12), new i10(yaaVar12, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var12), "widget_executor").a(new kc6(new v83(w10Var12.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                            qc5Var.o0(objS);
                        } else {
                            Set set13 = eb3.a;
                            p73Var2.getClass();
                            w10 w10Var13 = p73Var2.a;
                            pvc pvcVar13 = w10Var13.S;
                            yaa yaaVar13 = w10Var13.R;
                            cf3 cf3Var13 = w10Var13.c;
                            objS = tc6.a(tc6Var.b(qc6Var.a(new bg6(new x23(new v83(pvcVar13, (jf3) null, 5), new u93(cf3Var13, yaaVar13, 0), new l83(2, cf3Var13, yaaVar13), new u93(cf3Var13, yaaVar13, 1), new w93(0, cf3Var13, yaaVar13), new i10(yaaVar13, null, 1), new ze2(p73Var2.A, 16)), new f83(p73Var2, 15), cf3Var13), "widget_executor").a(new kc6(new v83(w10Var13.w0, (jf3) null, 4), new v93(p73Var2, 1), new s73(p73Var2, null, 3), new v93(p73Var2, 2), new f83(p73Var2, 16)), "browser_live_view")), null, null, udaVar2, 223);
                            qc5Var.o0(objS);
                        }
                        qc5Var.c0(1121846412, strA);
                        z17 = z8;
                        pf6.d(strA, egaVar.b(), (tc6) objS, map, z12, z17, false, str, null, null, qc5Var, ((i9 << 3) & 64512) | (i9 & 458752), 832);
                        qc5Var.q(false);
                        qc5Var.q(false);
                        sm9VarU = qc5Var.u();
                        if (sm9VarU == null) {
                            return;
                        }
                        final int i117 = 2;
                        bb5Var = new bb5() { // from class: fga
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj2, Object obj3) {
                                int i118 = i117;
                                iic iicVar = iic.a;
                                int i119 = i2;
                                switch (i118) {
                                    case 0:
                                        ((Integer) obj3).getClass();
                                        int iH = bc3.h(i119 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH, i3);
                                        break;
                                    case 1:
                                        ((Integer) obj3).getClass();
                                        int iH2 = bc3.h(i119 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH2, i3);
                                        break;
                                    case 2:
                                        ((Integer) obj3).getClass();
                                        int iH3 = bc3.h(i119 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH3, i3);
                                        break;
                                    default:
                                        ((Integer) obj3).getClass();
                                        int iH4 = bc3.h(i119 | 1);
                                        dha.b(fhaVar, tc6Var, map, z12, z14, z17, (Composer) obj2, iH4, i3);
                                        break;
                                }
                                return iicVar;
                            }
                        };
                    } else {
                        z15 = true;
                    }
                    map2 = map;
                    qc5Var.e0(417864315);
                    qc5Var.q(false);
                    if (v1bVar != null) {
                        p73Var = v1bVar.d;
                    } else {
                        p73Var = null;
                    }
                    if (egaVar instanceof zfa) {
                        str3 = ((zfa) egaVar).b;
                    } else if (egaVar instanceof gfa) {
                        str3 = ((gfa) egaVar).b;
                    } else if (egaVar instanceof aga) {
                        str3 = ((aga) egaVar).b;
                    } else if (egaVar instanceof lfa) {
                        str3 = ((lfa) egaVar).b;
                    } else {
                        str3 = null;
                    }
                    if (p73Var != null) {
                        i10 = i9;
                        z16 = false;
                        qc5Var.e0(418144028);
                        qc5Var.q(false);
                        map3 = map2;
                    } else {
                        i10 = i9;
                        z16 = false;
                        qc5Var.e0(418144028);
                        qc5Var.q(false);
                        map3 = map2;
                    }
                    qc5Var.c0(1121868639, strA);
                    pf6.d(strA, egaVar.b(), tc6.a(tc6Var, null, null, udaVar2, 223), map3, z12, z8, false, str, null, null, qc5Var, ((i10 << 3) & 57344) | (i10 & 458752), 832);
                    z9 = z12;
                    qc5Var.q(z16);
                    z10 = z14;
                }
            }
            sm9VarU.d = bb5Var;
        }
        map2 = map;
        qc5Var.Y();
        z8 = z6;
        z9 = z4;
        z10 = z5;
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final int i118 = 3;
            final Map map7 = map2;
            bb5Var = new bb5() { // from class: fga
                @Override // defpackage.bb5
                public final Object invoke(Object obj2, Object obj3) {
                    int i119 = i118;
                    iic iicVar = iic.a;
                    int i1110 = i2;
                    switch (i119) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iH = bc3.h(i1110 | 1);
                            dha.b(fhaVar, tc6Var, map7, z9, z10, z8, (Composer) obj2, iH, i3);
                            break;
                        case 1:
                            ((Integer) obj3).getClass();
                            int iH2 = bc3.h(i1110 | 1);
                            dha.b(fhaVar, tc6Var, map7, z9, z10, z8, (Composer) obj2, iH2, i3);
                            break;
                        case 2:
                            ((Integer) obj3).getClass();
                            int iH3 = bc3.h(i1110 | 1);
                            dha.b(fhaVar, tc6Var, map7, z9, z10, z8, (Composer) obj2, iH3, i3);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iH4 = bc3.h(i1110 | 1);
                            dha.b(fhaVar, tc6Var, map7, z9, z10, z8, (Composer) obj2, iH4, i3);
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(Function1 function1, jf3 jf3Var) {
        mga mgaVar;
        String str;
        if (jf3Var instanceof mga) {
            mgaVar = (mga) jf3Var;
            int i2 = mgaVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mgaVar.b = i2 - Integer.MIN_VALUE;
            } else {
                mgaVar = new mga(jf3Var);
            }
        } else {
            mgaVar = new mga(jf3Var);
        }
        Object objInvoke = mgaVar.a;
        int i3 = mgaVar.b;
        try {
            if (i3 == 0) {
                mwc.g(objInvoke);
                mgaVar.b = 1;
                objInvoke = function1.invoke(mgaVar);
                Object obj = zh3.a;
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objInvoke);
            }
            Map map = (Map) objInvoke;
            if (map.isEmpty()) {
                return jc6.e;
            }
            gj4 gj4Var = jc6.d;
            LinkedHashMap linkedHashMap = new LinkedHashMap(kq7.d(map.size()));
            for (Object obj2 : map.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj2).getKey(), ((jp6) ((Map.Entry) obj2).getValue()).g());
            }
            return gj4.r(linkedHashMap);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            gj4 gj4Var2 = jc6.d;
            AccountApiRequestError accountApiRequestError = e3 instanceof AccountApiRequestError ? (AccountApiRequestError) e3 : null;
            if (accountApiRequestError == null || (str = accountApiRequestError.a) == null) {
                str = "transport";
            }
            return gj4.j(str);
        }
    }

    public static final jc6 d(xwb xwbVar) {
        if (xwbVar.a()) {
            return jc6.e;
        }
        gj4 gj4Var = jc6.d;
        String str = xwbVar.b;
        if (str == null) {
            str = "failed";
        }
        return gj4.j(str);
    }

    public static final Boolean e(String str, Map map) {
        Object obj = map.get(str);
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            if (dVar.c()) {
                dVar = null;
            }
            if (dVar != null) {
                InlineClassDescriptor inlineClassDescriptor = tn6.a;
                return kob.b(dVar.a());
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(tfb tfbVar, kf3 kf3Var) {
        nga ngaVar;
        String str;
        if (kf3Var instanceof nga) {
            ngaVar = (nga) kf3Var;
            int i2 = ngaVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ngaVar.b = i2 - Integer.MIN_VALUE;
            } else {
                ngaVar = new nga(kf3Var);
            }
        } else {
            ngaVar = new nga(kf3Var);
        }
        Object objK = ngaVar.a;
        int i3 = ngaVar.b;
        if (i3 == 0) {
            mwc.g(objK);
            ngaVar.b = 1;
            objK = tfbVar.k(ngaVar);
            Object obj = zh3.a;
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objK);
        }
        seb sebVar = (seb) objK;
        if (sebVar == null || (str = sebVar.b) == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    public static final String g(String str, Map map) {
        String strL = l("message", map);
        if (strL == null) {
            return str;
        }
        if (strL.length() <= 0) {
            strL = null;
        }
        return strL == null ? str : oe9.m(strL, " ", str);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object h(v1b v1bVar, Function1 function1, kf3 kf3Var) {
        oga ogaVar;
        Function1 function2;
        jc6 jc6Var;
        p73 p73Var;
        if (kf3Var instanceof oga) {
            ogaVar = (oga) kf3Var;
            int i2 = ogaVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ogaVar.e = i2 - Integer.MIN_VALUE;
            } else {
                ogaVar = new oga(kf3Var);
            }
        } else {
            ogaVar = new oga(kf3Var);
        }
        Object objC = ogaVar.d;
        int i3 = ogaVar.e;
        zh3 zh3Var = zh3.a;
        if (i3 == 0) {
            mwc.g(objC);
            q34 q34Var = v1bVar.a.t0;
            String strA = qr7.b.a();
            ogaVar.a = v1bVar;
            ogaVar.b = (utb) function1;
            ogaVar.e = 1;
            objC = q34Var.c(ogaVar, strA, true);
            if (objC != zh3Var) {
            }
            function2 = function1;
            return zh3Var;
        }
        if (i3 == 1) {
            Function1 function3 = (Function1) ogaVar.b;
            v1bVar = ogaVar.a;
            mwc.g(objC);
            function2 = function3;
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jc6 jc6Var2 = ogaVar.c;
                mwc.g(objC);
                return jc6Var2;
            }
            v1bVar = ogaVar.a;
            mwc.g(objC);
        }
        jc6Var = (jc6) objC;
        if (jc6Var.a) {
            p73Var = v1bVar.d;
            ogaVar.a = null;
            ogaVar.b = null;
            ogaVar.c = jc6Var;
            ogaVar.e = 3;
            if (eb3.T(p73Var, ogaVar) == zh3Var) {
                function2 = function1;
                return zh3Var;
            }
        }
        return jc6Var;
        function2 = function1;
        if (!((Boolean) objC).booleanValue()) {
            gj4 gj4Var = jc6.d;
            return gj4.j("cancelled");
        }
        ogaVar.a = v1bVar;
        ogaVar.b = null;
        ogaVar.e = 2;
        objC = c(function2, ogaVar);
        if (objC != zh3Var) {
            jc6Var = (jc6) objC;
            if (jc6Var.a) {
                p73Var = v1bVar.d;
                ogaVar.a = null;
                ogaVar.b = null;
                ogaVar.c = jc6Var;
                ogaVar.e = 3;
                if (eb3.T(p73Var, ogaVar) == zh3Var) {
                }
            }
            return jc6Var;
        }
        function2 = function1;
        return zh3Var;
    }

    public static final Double i(String str, Map map) {
        Object obj = map.get(str);
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            if (dVar.c()) {
                dVar = null;
            }
            if (dVar != null) {
                InlineClassDescriptor inlineClassDescriptor = tn6.a;
                return yob.h(dVar.a());
            }
        }
        return null;
    }

    public static final jc6 j(String str) {
        if (str == null) {
            return jc6.e;
        }
        gj4 gj4Var = jc6.d;
        return gj4.j(str);
    }

    public static final jc6 k(yfb yfbVar) {
        int iOrdinal = yfbVar.ordinal();
        if (iOrdinal == 0) {
            return jc6.e;
        }
        if (iOrdinal == 1) {
            return b;
        }
        if (iOrdinal == 2) {
            gj4 gj4Var = jc6.d;
            return gj4.j("transport");
        }
        x21.d();
        return null;
    }

    public static final String l(String str, Map map) {
        Object obj = map.get(str);
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            if (!dVar.c()) {
                dVar = null;
            }
            if (dVar != null) {
                return dVar.a();
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    public static final ArrayList m(String str, Map map) {
        String strA;
        Object obj = map.get(str);
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar : aVar.a) {
            d dVar = bVar instanceof d ? (d) bVar : null;
            if (dVar == null) {
                strA = null;
            } else {
                if (!dVar.c()) {
                    dVar = null;
                }
                if (dVar != null) {
                    strA = dVar.a();
                } else {
                    strA = null;
                }
            }
            if (strA != null) {
                arrayList.add(strA);
            }
        }
        return arrayList;
    }
}
