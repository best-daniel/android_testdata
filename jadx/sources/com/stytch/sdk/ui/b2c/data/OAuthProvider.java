package com.stytch.sdk.ui.b2c.data;

import com.stytch.sdk.R;
import defpackage.iqf;
import defpackage.pq4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum OAuthProvider {
    AMAZON(R.drawable.amazon, R.string.stytch_provider_name_amazon),
    APPLE(R.drawable.apple, R.string.stytch_provider_name_apple),
    BITBUCKET(R.drawable.bitbucket, R.string.stytch_provider_name_bitbucket),
    COINBASE(R.drawable.coinbase, R.string.stytch_provider_name_coinbase),
    DISCORD(R.drawable.discord, R.string.stytch_provider_name_discord),
    FACEBOOK(R.drawable.facebook, R.string.stytch_provider_name_facebook),
    FIGMA(R.drawable.figma, R.string.stytch_provider_name_figma),
    GITHUB(R.drawable.github, R.string.stytch_provider_name_github),
    GITLAB(R.drawable.gitlab, R.string.stytch_provider_name_gitlab),
    GOOGLE(R.drawable.google, R.string.stytch_provider_name_google),
    LINKEDIN(R.drawable.linkedin, R.string.stytch_provider_name_linkedin),
    MICROSOFT(R.drawable.microsoft, R.string.stytch_provider_name_microsoft),
    SALESFORCE(R.drawable.salesforce, R.string.stytch_provider_name_salesforce),
    SLACK(R.drawable.slack, R.string.stytch_provider_name_slack),
    SNAPCHAT(R.drawable.snapchat, R.string.stytch_provider_name_snapchat),
    TIKTOK(R.drawable.tiktok, R.string.stytch_provider_name_tiktok),
    TWITCH(R.drawable.twitch, R.string.stytch_provider_name_twitch),
    TWITTER(R.drawable.twitter, R.string.stytch_provider_name_twitter);

    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());
    private final int iconDrawable;
    private final int providerName;

    OAuthProvider(int i, int i2) {
        this.iconDrawable = i;
        this.providerName = i2;
    }

    public static pq4 getEntries() {
        return $ENTRIES;
    }

    public final int getIconDrawable$sdk_release() {
        return this.iconDrawable;
    }

    public final int getProviderName$sdk_release() {
        return this.providerName;
    }
}
