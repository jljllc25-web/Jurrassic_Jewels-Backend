/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J]\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006!"}, d2={"Lorg/jurassic/server/dto/QuickBooksDeviceInfo;", "", "ipAddress", "", "deviceId", "type", "macAddress", "latitude", "longitude", "phoneNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getIpAddress", "getLatitude", "getLongitude", "getMacAddress", "getPhoneNumber", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksDeviceInfo {
    @Nullable
    private final String ipAddress;
    @Nullable
    private final String deviceId;
    @Nullable
    private final String type;
    @Nullable
    private final String macAddress;
    @Nullable
    private final String latitude;
    @Nullable
    private final String longitude;
    @Nullable
    private final String phoneNumber;

    public QuickBooksDeviceInfo(@Nullable String ipAddress, @Nullable String deviceId, @Nullable String type, @Nullable String macAddress, @Nullable String latitude, @Nullable String longitude, @Nullable String phoneNumber) {
        this.ipAddress = ipAddress;
        this.deviceId = deviceId;
        this.type = type;
        this.macAddress = macAddress;
        this.latitude = latitude;
        this.longitude = longitude;
        this.phoneNumber = phoneNumber;
    }

    public /* synthetic */ QuickBooksDeviceInfo(String string, String string2, String string3, String string4, String string5, String string6, String string7, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            string5 = null;
        }
        if ((n & 0x20) != 0) {
            string6 = null;
        }
        if ((n & 0x40) != 0) {
            string7 = null;
        }
        this(string, string2, string3, string4, string5, string6, string7);
    }

    @Nullable
    public final String getIpAddress() {
        return this.ipAddress;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getMacAddress() {
        return this.macAddress;
    }

    @Nullable
    public final String getLatitude() {
        return this.latitude;
    }

    @Nullable
    public final String getLongitude() {
        return this.longitude;
    }

    @Nullable
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Nullable
    public final String component1() {
        return this.ipAddress;
    }

    @Nullable
    public final String component2() {
        return this.deviceId;
    }

    @Nullable
    public final String component3() {
        return this.type;
    }

    @Nullable
    public final String component4() {
        return this.macAddress;
    }

    @Nullable
    public final String component5() {
        return this.latitude;
    }

    @Nullable
    public final String component6() {
        return this.longitude;
    }

    @Nullable
    public final String component7() {
        return this.phoneNumber;
    }

    @NotNull
    public final QuickBooksDeviceInfo copy(@Nullable String ipAddress, @Nullable String deviceId, @Nullable String type, @Nullable String macAddress, @Nullable String latitude, @Nullable String longitude, @Nullable String phoneNumber) {
        return new QuickBooksDeviceInfo(ipAddress, deviceId, type, macAddress, latitude, longitude, phoneNumber);
    }

    public static /* synthetic */ QuickBooksDeviceInfo copy$default(QuickBooksDeviceInfo quickBooksDeviceInfo, String string, String string2, String string3, String string4, String string5, String string6, String string7, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksDeviceInfo.ipAddress;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksDeviceInfo.deviceId;
        }
        if ((n & 4) != 0) {
            string3 = quickBooksDeviceInfo.type;
        }
        if ((n & 8) != 0) {
            string4 = quickBooksDeviceInfo.macAddress;
        }
        if ((n & 0x10) != 0) {
            string5 = quickBooksDeviceInfo.latitude;
        }
        if ((n & 0x20) != 0) {
            string6 = quickBooksDeviceInfo.longitude;
        }
        if ((n & 0x40) != 0) {
            string7 = quickBooksDeviceInfo.phoneNumber;
        }
        return quickBooksDeviceInfo.copy(string, string2, string3, string4, string5, string6, string7);
    }

    @NotNull
    public String toString() {
        return "QuickBooksDeviceInfo(ipAddress=" + this.ipAddress + ", deviceId=" + this.deviceId + ", type=" + this.type + ", macAddress=" + this.macAddress + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", phoneNumber=" + this.phoneNumber + ")";
    }

    public int hashCode() {
        int result2 = this.ipAddress == null ? 0 : this.ipAddress.hashCode();
        result2 = result2 * 31 + (this.deviceId == null ? 0 : this.deviceId.hashCode());
        result2 = result2 * 31 + (this.type == null ? 0 : this.type.hashCode());
        result2 = result2 * 31 + (this.macAddress == null ? 0 : this.macAddress.hashCode());
        result2 = result2 * 31 + (this.latitude == null ? 0 : this.latitude.hashCode());
        result2 = result2 * 31 + (this.longitude == null ? 0 : this.longitude.hashCode());
        result2 = result2 * 31 + (this.phoneNumber == null ? 0 : this.phoneNumber.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksDeviceInfo)) {
            return false;
        }
        QuickBooksDeviceInfo quickBooksDeviceInfo = (QuickBooksDeviceInfo)other;
        if (!Intrinsics.areEqual((Object)this.ipAddress, (Object)quickBooksDeviceInfo.ipAddress)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.deviceId, (Object)quickBooksDeviceInfo.deviceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.type, (Object)quickBooksDeviceInfo.type)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.macAddress, (Object)quickBooksDeviceInfo.macAddress)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.latitude, (Object)quickBooksDeviceInfo.latitude)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.longitude, (Object)quickBooksDeviceInfo.longitude)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.phoneNumber, (Object)quickBooksDeviceInfo.phoneNumber);
    }

    public QuickBooksDeviceInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}

