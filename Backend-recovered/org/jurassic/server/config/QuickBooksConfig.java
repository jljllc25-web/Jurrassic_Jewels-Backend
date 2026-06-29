/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.springframework.boot.context.properties.ConfigurationProperties
 *  org.springframework.context.annotation.Configuration
 */
package org.jurassic.server.config;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix="quickbooks")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\u0005\b\u0097\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\u000fJ\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u000bH\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u000bH\u00c6\u0003J\t\u00103\u001a\u00020\rH\u00c6\u0003Jm\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000bH\u00c6\u0001J\u0013\u00105\u001a\u00020\u000b2\b\u00106\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\b\u00107\u001a\u00020\u0003H\u0016J\b\u00108\u001a\u00020\u0003H\u0016J\t\u00109\u001a\u00020:H\u00d6\u0001J\b\u0010;\u001a\u00020\u000bH\u0016J\b\u0010<\u001a\u00020\u0003H\u0016J\b\u0010=\u001a\u00020\u0003H\u0016J\t\u0010>\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\t\u001a\u00020\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000e\u001a\u00020\u000bX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001a\u0010\f\u001a\u00020\rX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)\u00a8\u0006?"}, d2={"Lorg/jurassic/server/config/QuickBooksConfig;", "", "clientId", "", "clientSecret", "redirectUri", "environment", "paymentsBaseUrl", "oauthBaseUrl", "accountingBaseUrl", "taxInclusiveEnabled", "", "taxInclusiveRate", "", "autoSendInvoice", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZDZ)V", "getAccountingBaseUrl", "()Ljava/lang/String;", "setAccountingBaseUrl", "(Ljava/lang/String;)V", "getAutoSendInvoice", "()Z", "setAutoSendInvoice", "(Z)V", "getClientId", "setClientId", "getClientSecret", "setClientSecret", "getEnvironment", "setEnvironment", "getOauthBaseUrl", "setOauthBaseUrl", "getPaymentsBaseUrl", "setPaymentsBaseUrl", "getRedirectUri", "setRedirectUri", "getTaxInclusiveEnabled", "setTaxInclusiveEnabled", "getTaxInclusiveRate", "()D", "setTaxInclusiveRate", "(D)V", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "getEnvironmentInfo", "getOAuthBaseUrl", "hashCode", "", "isSandbox", "resolveAccountingUrl", "resolvePaymentsUrl", "toString", "server"})
public class QuickBooksConfig {
    @NotNull
    private String clientId;
    @NotNull
    private String clientSecret;
    @NotNull
    private String redirectUri;
    @NotNull
    private String environment;
    @NotNull
    private String paymentsBaseUrl;
    @NotNull
    private String oauthBaseUrl;
    @NotNull
    private String accountingBaseUrl;
    private boolean taxInclusiveEnabled;
    private double taxInclusiveRate;
    private boolean autoSendInvoice;

    public QuickBooksConfig(@NotNull String clientId, @NotNull String clientSecret, @NotNull String redirectUri, @NotNull String environment, @NotNull String paymentsBaseUrl, @NotNull String oauthBaseUrl, @NotNull String accountingBaseUrl, boolean taxInclusiveEnabled, double taxInclusiveRate, boolean autoSendInvoice) {
        Intrinsics.checkNotNullParameter((Object)clientId, (String)"clientId");
        Intrinsics.checkNotNullParameter((Object)clientSecret, (String)"clientSecret");
        Intrinsics.checkNotNullParameter((Object)redirectUri, (String)"redirectUri");
        Intrinsics.checkNotNullParameter((Object)environment, (String)"environment");
        Intrinsics.checkNotNullParameter((Object)paymentsBaseUrl, (String)"paymentsBaseUrl");
        Intrinsics.checkNotNullParameter((Object)oauthBaseUrl, (String)"oauthBaseUrl");
        Intrinsics.checkNotNullParameter((Object)accountingBaseUrl, (String)"accountingBaseUrl");
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.redirectUri = redirectUri;
        this.environment = environment;
        this.paymentsBaseUrl = paymentsBaseUrl;
        this.oauthBaseUrl = oauthBaseUrl;
        this.accountingBaseUrl = accountingBaseUrl;
        this.taxInclusiveEnabled = taxInclusiveEnabled;
        this.taxInclusiveRate = taxInclusiveRate;
        this.autoSendInvoice = autoSendInvoice;
    }

    public /* synthetic */ QuickBooksConfig(String string, String string2, String string3, String string4, String string5, String string6, String string7, boolean bl, double d, boolean bl2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            string3 = "";
        }
        if ((n & 8) != 0) {
            string4 = "production";
        }
        if ((n & 0x10) != 0) {
            string5 = "https://sandbox.api.intuit.com/quickbooks/v4/payments";
        }
        if ((n & 0x20) != 0) {
            string6 = "https://oauth.platform.intuit.com/oauth2/v1";
        }
        if ((n & 0x40) != 0) {
            string7 = "https://sandbox-quickbooks.api.intuit.com";
        }
        if ((n & 0x80) != 0) {
            bl = false;
        }
        if ((n & 0x100) != 0) {
            d = 0.0;
        }
        if ((n & 0x200) != 0) {
            bl2 = false;
        }
        this(string, string2, string3, string4, string5, string6, string7, bl, d, bl2);
    }

    @NotNull
    public String getClientId() {
        return this.clientId;
    }

    public void setClientId(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.clientId = string;
    }

    @NotNull
    public String getClientSecret() {
        return this.clientSecret;
    }

    public void setClientSecret(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.clientSecret = string;
    }

    @NotNull
    public String getRedirectUri() {
        return this.redirectUri;
    }

    public void setRedirectUri(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.redirectUri = string;
    }

    @NotNull
    public String getEnvironment() {
        return this.environment;
    }

    public void setEnvironment(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.environment = string;
    }

    @NotNull
    public String getPaymentsBaseUrl() {
        return this.paymentsBaseUrl;
    }

    public void setPaymentsBaseUrl(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.paymentsBaseUrl = string;
    }

    @NotNull
    public String getOauthBaseUrl() {
        return this.oauthBaseUrl;
    }

    public void setOauthBaseUrl(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.oauthBaseUrl = string;
    }

    @NotNull
    public String getAccountingBaseUrl() {
        return this.accountingBaseUrl;
    }

    public void setAccountingBaseUrl(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.accountingBaseUrl = string;
    }

    public boolean getTaxInclusiveEnabled() {
        return this.taxInclusiveEnabled;
    }

    public void setTaxInclusiveEnabled(boolean bl) {
        this.taxInclusiveEnabled = bl;
    }

    public double getTaxInclusiveRate() {
        return this.taxInclusiveRate;
    }

    public void setTaxInclusiveRate(double d) {
        this.taxInclusiveRate = d;
    }

    public boolean getAutoSendInvoice() {
        return this.autoSendInvoice;
    }

    public void setAutoSendInvoice(boolean bl) {
        this.autoSendInvoice = bl;
    }

    public boolean isSandbox() {
        boolean result2 = StringsKt.equals((String)this.getEnvironment(), (String)"sandbox", (boolean)true);
        System.out.println((Object)"\ud83d\udd0d QuickBooks Environment Debug:");
        System.out.println((Object)("   Environment value: '" + this.getEnvironment() + "'"));
        System.out.println((Object)("   Is sandbox: " + result2));
        System.out.println((Object)"   Expected: 'sandbox' for dev profile, 'production' for prod profile");
        return result2;
    }

    @NotNull
    public String resolvePaymentsUrl() {
        return this.isSandbox() ? "https://sandbox.api.intuit.com/quickbooks/v4/payments" : "https://api.intuit.com/quickbooks/v4/payments";
    }

    @NotNull
    public String resolveAccountingUrl() {
        return this.isSandbox() ? "https://sandbox-quickbooks.api.intuit.com" : "https://quickbooks.api.intuit.com";
    }

    @NotNull
    public String getOAuthBaseUrl() {
        return "https://oauth.platform.intuit.com/oauth2/v1";
    }

    @NotNull
    public String getEnvironmentInfo() {
        return this.isSandbox() ? "SANDBOX (Development/Testing - No Real Payments)" : "PRODUCTION (Live Environment - Real Payments)";
    }

    @NotNull
    public final String component1() {
        return this.getClientId();
    }

    @NotNull
    public final String component2() {
        return this.getClientSecret();
    }

    @NotNull
    public final String component3() {
        return this.getRedirectUri();
    }

    @NotNull
    public final String component4() {
        return this.getEnvironment();
    }

    @NotNull
    public final String component5() {
        return this.getPaymentsBaseUrl();
    }

    @NotNull
    public final String component6() {
        return this.getOauthBaseUrl();
    }

    @NotNull
    public final String component7() {
        return this.getAccountingBaseUrl();
    }

    public final boolean component8() {
        return this.getTaxInclusiveEnabled();
    }

    public final double component9() {
        return this.getTaxInclusiveRate();
    }

    public final boolean component10() {
        return this.getAutoSendInvoice();
    }

    @NotNull
    public final QuickBooksConfig copy(@NotNull String clientId, @NotNull String clientSecret, @NotNull String redirectUri, @NotNull String environment, @NotNull String paymentsBaseUrl, @NotNull String oauthBaseUrl, @NotNull String accountingBaseUrl, boolean taxInclusiveEnabled, double taxInclusiveRate, boolean autoSendInvoice) {
        Intrinsics.checkNotNullParameter((Object)clientId, (String)"clientId");
        Intrinsics.checkNotNullParameter((Object)clientSecret, (String)"clientSecret");
        Intrinsics.checkNotNullParameter((Object)redirectUri, (String)"redirectUri");
        Intrinsics.checkNotNullParameter((Object)environment, (String)"environment");
        Intrinsics.checkNotNullParameter((Object)paymentsBaseUrl, (String)"paymentsBaseUrl");
        Intrinsics.checkNotNullParameter((Object)oauthBaseUrl, (String)"oauthBaseUrl");
        Intrinsics.checkNotNullParameter((Object)accountingBaseUrl, (String)"accountingBaseUrl");
        return new QuickBooksConfig(clientId, clientSecret, redirectUri, environment, paymentsBaseUrl, oauthBaseUrl, accountingBaseUrl, taxInclusiveEnabled, taxInclusiveRate, autoSendInvoice);
    }

    public static /* synthetic */ QuickBooksConfig copy$default(QuickBooksConfig quickBooksConfig, String string, String string2, String string3, String string4, String string5, String string6, String string7, boolean bl, double d, boolean bl2, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((n & 1) != 0) {
            string = quickBooksConfig.getClientId();
        }
        if ((n & 2) != 0) {
            string2 = quickBooksConfig.getClientSecret();
        }
        if ((n & 4) != 0) {
            string3 = quickBooksConfig.getRedirectUri();
        }
        if ((n & 8) != 0) {
            string4 = quickBooksConfig.getEnvironment();
        }
        if ((n & 0x10) != 0) {
            string5 = quickBooksConfig.getPaymentsBaseUrl();
        }
        if ((n & 0x20) != 0) {
            string6 = quickBooksConfig.getOauthBaseUrl();
        }
        if ((n & 0x40) != 0) {
            string7 = quickBooksConfig.getAccountingBaseUrl();
        }
        if ((n & 0x80) != 0) {
            bl = quickBooksConfig.getTaxInclusiveEnabled();
        }
        if ((n & 0x100) != 0) {
            d = quickBooksConfig.getTaxInclusiveRate();
        }
        if ((n & 0x200) != 0) {
            bl2 = quickBooksConfig.getAutoSendInvoice();
        }
        return quickBooksConfig.copy(string, string2, string3, string4, string5, string6, string7, bl, d, bl2);
    }

    @NotNull
    public String toString() {
        return "QuickBooksConfig(clientId=" + this.getClientId() + ", clientSecret=" + this.getClientSecret() + ", redirectUri=" + this.getRedirectUri() + ", environment=" + this.getEnvironment() + ", paymentsBaseUrl=" + this.getPaymentsBaseUrl() + ", oauthBaseUrl=" + this.getOauthBaseUrl() + ", accountingBaseUrl=" + this.getAccountingBaseUrl() + ", taxInclusiveEnabled=" + this.getTaxInclusiveEnabled() + ", taxInclusiveRate=" + this.getTaxInclusiveRate() + ", autoSendInvoice=" + this.getAutoSendInvoice() + ")";
    }

    public int hashCode() {
        int result2 = this.getClientId().hashCode();
        result2 = result2 * 31 + this.getClientSecret().hashCode();
        result2 = result2 * 31 + this.getRedirectUri().hashCode();
        result2 = result2 * 31 + this.getEnvironment().hashCode();
        result2 = result2 * 31 + this.getPaymentsBaseUrl().hashCode();
        result2 = result2 * 31 + this.getOauthBaseUrl().hashCode();
        result2 = result2 * 31 + this.getAccountingBaseUrl().hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.getTaxInclusiveEnabled());
        result2 = result2 * 31 + Double.hashCode(this.getTaxInclusiveRate());
        result2 = result2 * 31 + Boolean.hashCode(this.getAutoSendInvoice());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksConfig)) {
            return false;
        }
        QuickBooksConfig quickBooksConfig = (QuickBooksConfig)other;
        if (!Intrinsics.areEqual((Object)this.getClientId(), (Object)quickBooksConfig.getClientId())) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.getClientSecret(), (Object)quickBooksConfig.getClientSecret())) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.getRedirectUri(), (Object)quickBooksConfig.getRedirectUri())) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.getEnvironment(), (Object)quickBooksConfig.getEnvironment())) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.getPaymentsBaseUrl(), (Object)quickBooksConfig.getPaymentsBaseUrl())) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.getOauthBaseUrl(), (Object)quickBooksConfig.getOauthBaseUrl())) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.getAccountingBaseUrl(), (Object)quickBooksConfig.getAccountingBaseUrl())) {
            return false;
        }
        if (this.getTaxInclusiveEnabled() != quickBooksConfig.getTaxInclusiveEnabled()) {
            return false;
        }
        if (Double.compare(this.getTaxInclusiveRate(), quickBooksConfig.getTaxInclusiveRate()) != 0) {
            return false;
        }
        return this.getAutoSendInvoice() == quickBooksConfig.getAutoSendInvoice();
    }

    public QuickBooksConfig() {
        this(null, null, null, null, null, null, null, false, 0.0, false, 1023, null);
    }
}

