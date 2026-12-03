package com.stytch.sdk.ui.shared.utils;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.R;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.errors.StytchAPIError;
import com.stytch.sdk.common.errors.StytchAPIErrorType;
import com.stytch.sdk.common.errors.StytchError;
import defpackage.hc7;
import defpackage.j5f;
import defpackage.qc5;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StringExtensionsKt {
    private static final Pattern EMAIL_ADDRESS_PATTERN = Pattern.compile("[a-zA-Z0-9\\+\\.\\_\\%\\-\\+]{1,256}\\@[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}(\\.[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25})+");

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StytchAPIErrorType.values().length];
            try {
                iArr[StytchAPIErrorType.UNAUTHORIZED_CREDENTIALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StytchAPIErrorType.USER_UNAUTHENTICATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StytchAPIErrorType.EMAIL_NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StytchAPIErrorType.OTP_CODE_NOT_FOUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StytchAPIErrorType.BREACHED_PASSWORD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StytchAPIErrorType.NO_USER_PASSWORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StytchAPIErrorType.INVALID_CODE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[StytchAPIErrorType.TOO_MANY_REQUESTS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[StytchAPIErrorType.SESSION_NOT_FOUND.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[StytchAPIErrorType.USER_LOCK_LIMIT_REACHED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[StytchAPIErrorType.RESET_PASSWORD.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[StytchAPIErrorType.UNABLE_TO_AUTH_OTP_CODE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[StytchAPIErrorType.NO_ACTIVE_BIOMETRIC_REGISTRATIONS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[StytchAPIErrorType.UNABLE_TO_AUTH_MAGIC_LINK.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[StytchAPIErrorType.PHONE_NUMBER_NOT_FOUND.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[StytchAPIErrorType.INVALID_PHONE_NUMBER_COUNTRY_CODE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[StytchAPIErrorType.SESSION_TOO_OLD_TO_RESET_PASSWORD.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[StytchAPIErrorType.INVALID_EMAIL.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[StytchAPIErrorType.UNAUTHORIZED_ACTION.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[StytchAPIErrorType.WEAK_PASSWORD.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[StytchAPIErrorType.DUPLICATE_EMAIL.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[StytchAPIErrorType.INVALID_PHONE_NUMBER.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[StytchAPIErrorType.OAUTH_AUTH_CODE_ERROR.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[StytchAPIErrorType.OAUTH_FLOW_CALLBACK_ERROR.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[StytchAPIErrorType.OAUTH_TOKEN_NOT_FOUND.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[StytchAPIErrorType.PKCE_MISMATCH.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[StytchAPIErrorType.AD_BLOCKER_DETECTED.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[StytchAPIErrorType.STALE_FACTORS.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[StytchAPIErrorType.INTERNAL_SERVER_ERROR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[StytchAPIErrorType.INVALID_METHOD_ID.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[StytchAPIErrorType.UNABLE_TO_AUTH_BIOMETRIC_REGISTRATION.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[StytchAPIErrorType.UNSUBSCRIBED_PHONE_NUMBER.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[StytchAPIErrorType.EMAIL_TEMPLATE_NOT_FOUND.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[StytchAPIErrorType.PKCE_EXPECTED_CODE_VERIFIER.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[StytchAPIErrorType.CAPTCHA_REQUIRED.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[StytchAPIErrorType.INACTIVE_EMAIL.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[StytchAPIErrorType.MEMBER_PASSWORD_NOT_FOUND.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[StytchAPIErrorType.SERVER_UNAVAILABLE.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[StytchAPIErrorType.TOO_MANY_BIOMETRIC_REGISTRATIONS_FOR_USER.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[StytchAPIErrorType.DUPLICATE_PHONE_NUMBER.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[StytchAPIErrorType.OAUTH_INVALID_CALLBACK_REQUEST.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[StytchAPIErrorType.INTERMEDIATE_SESSION_NOT_FOUND.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[StytchAPIErrorType.NO_MATCH_FOR_PROVIDED_MAGIC_LINK_URL.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[StytchAPIErrorType.TOTP_CODE_ALREADY_AUTHENTICATED.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[StytchAPIErrorType.INVALID_SESSION_DURATION_MINUTES.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[StytchAPIErrorType.INVALID_CONSUMER_ENDPOINT.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[StytchAPIErrorType.CROSS_ORG_PASSWORDS_NOT_ENABLED.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[StytchAPIErrorType.INVALID_SESSION_DURATION.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[StytchAPIErrorType.INVALID_LOCALE.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr[StytchAPIErrorType.MAGIC_LINK_NOT_FOUND.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Integer getUserFacingErrorMessageId(StytchError stytchError) {
        stytchError.getClass();
        if (!(stytchError instanceof StytchAPIError)) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[((StytchAPIError) stytchError).getErrorType().ordinal()]) {
            case 1:
                return Integer.valueOf(R.string.stytch_error_unauthorized_credentials);
            case 2:
                return Integer.valueOf(R.string.stytch_error_user_unauthenticated);
            case 3:
                return Integer.valueOf(R.string.stytch_error_email_not_found);
            case 4:
                return Integer.valueOf(R.string.stytch_error_otp_code_not_found);
            case 5:
                return Integer.valueOf(R.string.stytch_error_breached_password);
            case 6:
                return Integer.valueOf(R.string.stytch_error_no_user_password);
            case 7:
                return Integer.valueOf(R.string.stytch_error_invalid_code);
            case 8:
                return Integer.valueOf(R.string.stytch_error_too_many_requests);
            case 9:
                return Integer.valueOf(R.string.stytch_error_session_not_found);
            case 10:
                return Integer.valueOf(R.string.stytch_error_user_lock_limit_reached);
            case 11:
                return Integer.valueOf(R.string.stytch_error_reset_password);
            case 12:
                return Integer.valueOf(R.string.stytch_error_unable_to_auth_otp_code);
            case 13:
                return Integer.valueOf(R.string.stytch_error_no_active_biometric_registrations);
            case 14:
                return Integer.valueOf(R.string.stytch_error_unable_to_auth_magic_link);
            case 15:
                return Integer.valueOf(R.string.stytch_error_phone_number_not_found);
            case 16:
                return Integer.valueOf(R.string.stytch_error_invalid_phone_number_country_code);
            case 17:
                return Integer.valueOf(R.string.stytch_error_session_too_old_to_reset_password);
            case 18:
                return Integer.valueOf(R.string.stytch_error_invalid_email);
            case 19:
                return Integer.valueOf(R.string.stytch_error_unauthorized_action);
            case 20:
                return Integer.valueOf(R.string.stytch_error_weak_password);
            case 21:
                return Integer.valueOf(R.string.stytch_error_duplicate_email);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return Integer.valueOf(R.string.stytch_error_invalid_phone_number);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return Integer.valueOf(R.string.stytch_error_oauth_auth_code_error);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return Integer.valueOf(R.string.stytch_error_oauth_flow_callback_error);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return Integer.valueOf(R.string.stytch_error_oauth_token_not_found);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return Integer.valueOf(R.string.stytch_error_pkce_mismatch);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return Integer.valueOf(R.string.stytch_error_ad_blocker_detected);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return Integer.valueOf(R.string.stytch_error_stale_factors);
            case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                return Integer.valueOf(R.string.stytch_error_internal_server_error);
            case 30:
                return Integer.valueOf(R.string.stytch_error_invalid_method_id);
            case 31:
                return Integer.valueOf(R.string.stytch_error_unable_to_auth_biometric_registration);
            case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                return Integer.valueOf(R.string.stytch_error_unsubscribed_phone_number);
            case 33:
                return Integer.valueOf(R.string.stytch_error_email_template_not_found);
            case 34:
                return Integer.valueOf(R.string.stytch_error_pkce_expected_code_verifier);
            case 35:
                return Integer.valueOf(R.string.stytch_error_captcha_required);
            case 36:
                return Integer.valueOf(R.string.stytch_error_inactive_email);
            case 37:
                return Integer.valueOf(R.string.stytch_error_member_password_not_found);
            case 38:
                return Integer.valueOf(R.string.stytch_error_server_unavailable);
            case 39:
                return Integer.valueOf(R.string.stytch_error_too_many_biometric_registrations_for_user);
            case 40:
                return Integer.valueOf(R.string.stytch_error_duplicate_phone_number);
            case 41:
                return Integer.valueOf(R.string.stytch_error_oauth_invalid_callback_request);
            case 42:
                return Integer.valueOf(R.string.stytch_error_intermediate_session_not_found);
            case 43:
                return Integer.valueOf(R.string.stytch_error_no_match_for_provided_magic_link_url);
            case 44:
                return Integer.valueOf(R.string.stytch_error_totp_code_already_authenticated);
            case 45:
                return Integer.valueOf(R.string.stytch_error_invalid_session_duration_minutes);
            case 46:
                return Integer.valueOf(R.string.stytch_error_invalid_consumer_endpoint);
            case 47:
                return Integer.valueOf(R.string.stytch_error_cross_org_passwords_not_enabled);
            case 48:
                return Integer.valueOf(R.string.stytch_error_invalid_session_duration);
            case 49:
                return Integer.valueOf(R.string.stytch_error_invalid_locale);
            case 50:
                return Integer.valueOf(R.string.stytch_error_magic_link_not_found);
            default:
                return null;
        }
    }

    public static final boolean isValidEmailAddress(String str) {
        str.getClass();
        return EMAIL_ADDRESS_PATTERN.matcher(str).matches();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x02d4  */
    public static final String mapZxcvbnToStringResource(String str, Composer composer, int i) {
        str.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(-114954168);
        switch (str) {
            case "Use a longer keyboard pattern with more turns.":
                qc5Var.e0(-97509402);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_4);
                qc5Var.q(false);
                break;
            case "Avoid repeated words and characters.":
                qc5Var.e0(-97506138);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_5);
                qc5Var.q(false);
                break;
            case "Avoid years that are associated with you.":
                qc5Var.e0(-97497370);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_8);
                qc5Var.q(false);
                break;
            case "Recent years are easy to guess.":
                qc5Var.e0(-97449689);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_19);
                qc5Var.q(false);
                break;
            case "Reversed words aren't much harder to guess.":
                qc5Var.e0(-97480025);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_12);
                qc5Var.q(false);
                break;
            case "Predictable substitutions like '@' instead of 'a' don't help very much.":
                qc5Var.e0(-97475194);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_13);
                qc5Var.q(false);
                break;
            case "This is a top-100 common password.":
                qc5Var.e0(-97440153);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_22);
                qc5Var.q(false);
                break;
            case "Avoid dates and years that are associated with you.":
                qc5Var.e0(-97493211);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_9);
                qc5Var.q(false);
                break;
            case "This is similar to a commonly used password.":
                qc5Var.e0(-97433465);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_24);
                qc5Var.q(false);
                break;
            case "Dates are often easy to guess.":
                qc5Var.e0(-97446585);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_20);
                qc5Var.q(false);
                break;
            case "Straight rows of keys are easy to guess.":
                qc5Var.e0(-97467321);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_15);
                qc5Var.q(false);
                break;
            case "This is a top-10 common password.":
                qc5Var.e0(-97443385);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_21);
                qc5Var.q(false);
                break;
            case "Avoid sequences.":
                qc5Var.e0(-97503514);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_6);
                qc5Var.q(false);
                break;
            case "Common names and surnames are easy to guess.":
                qc5Var.e0(-97421529);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_27);
                qc5Var.q(false);
                break;
            case "Avoid recent years.":
                qc5Var.e0(-97500794);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_7);
                qc5Var.q(false);
                break;
            case "Use a few words, avoid common phrases.":
                qc5Var.e0(-97523194);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_1);
                qc5Var.q(false);
                break;
            case "A word by itself is easy to guess.":
                qc5Var.e0(-97430233);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_25);
                qc5Var.q(false);
                break;
            case "Sequences like "abc" or "6543" are easy to guess.":
                qc5Var.e0(-97453786);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_18);
                qc5Var.q(false);
                break;
            case "Repeats like "abcabcabc" are only slightly harder to guess than "abc".":
                qc5Var.e0(-97462394);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_16);
                qc5Var.q(false);
                break;
            case "All-uppercase is almost as easy to guess as all-lowercase.":
                qc5Var.e0(-97484506);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_11);
                qc5Var.q(false);
                break;
            case "Capitalization doesn't help very much.":
                qc5Var.e0(-97488921);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_10);
                qc5Var.q(false);
                break;
            case "No need for symbols, digits, or uppercase letters.":
                qc5Var.e0(-97519067);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_2);
                qc5Var.q(false);
                break;
            case "This is a very common password.":
                qc5Var.e0(-97437017);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_23);
                qc5Var.q(false);
                break;
            case "Short keyboard patterns are easy to guess.":
                qc5Var.e0(-97470745);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_14);
                qc5Var.q(false);
                break;
            case "Repeats like "aaa" are easy to guess.":
                qc5Var.e0(-97458041);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_17);
                qc5Var.q(false);
                break;
            case "Add another word or two. Uncommon words are better.":
                qc5Var.e0(-97513947);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_3);
                qc5Var.q(false);
                break;
            case "Names and surnames by themselves are easy to guess.":
                qc5Var.e0(-97426042);
                str = j5f.i(qc5Var, R.string.stytch_zxcvbn_suggestion_26);
                qc5Var.q(false);
                break;
            default:
                qc5Var.e0(-97419369);
                qc5Var.q(false);
                break;
        }
        qc5Var.q(false);
        return str;
    }
}
