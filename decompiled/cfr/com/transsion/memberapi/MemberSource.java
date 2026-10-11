/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.MemberSource$a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

public final class MemberSource
extends Enum
implements Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MemberSource[] $VALUES;
    public static final Parcelable.Creator CREATOR;
    public static final /* enum */ MemberSource SOURCE_AD;
    public static final /* enum */ MemberSource SOURCE_AD_DIALOG;
    public static final /* enum */ MemberSource SOURCE_DOWNLOAD_DIALOG;
    public static final /* enum */ MemberSource SOURCE_HDDL;
    public static final /* enum */ MemberSource SOURCE_LANDSCAPE_PLAY;
    public static final /* enum */ MemberSource SOURCE_MEMBER_PROMOTION;
    public static final /* enum */ MemberSource SOURCE_MULTI_DL;
    public static final /* enum */ MemberSource SOURCE_OTHER_DOWNLOAD_DIALOG;
    public static final /* enum */ MemberSource SOURCE_STREAM_RESOLUTION_ACTIVATE_DIALOG;
    public static final /* enum */ MemberSource SOURCE_STREAM_RESOLUTION_ACTIVATE_DOWNLOAD_INTERCEPT;
    public static final /* enum */ MemberSource SOURCE_STREAM_RESOLUTION_DIALOG;
    public static final /* enum */ MemberSource SOURCE_STREAM_RESOLUTION_START_PLAY_ERROR;
    public static final /* enum */ MemberSource SOURCE_STREAM_RESOLUTION_TIP;
    public static final /* enum */ MemberSource THREE_IN_ONE_POPUP;
    private final String value;

    private static final /* synthetic */ MemberSource[] $values() {
        MemberSource memberSource = SOURCE_HDDL;
        memberSource = SOURCE_MULTI_DL;
        memberSource = SOURCE_AD_DIALOG;
        memberSource = SOURCE_DOWNLOAD_DIALOG;
        memberSource = SOURCE_LANDSCAPE_PLAY;
        memberSource = SOURCE_OTHER_DOWNLOAD_DIALOG;
        memberSource = SOURCE_AD;
        memberSource = THREE_IN_ONE_POPUP;
        memberSource = SOURCE_STREAM_RESOLUTION_DIALOG;
        memberSource = SOURCE_STREAM_RESOLUTION_TIP;
        memberSource = SOURCE_STREAM_RESOLUTION_START_PLAY_ERROR;
        memberSource = SOURCE_STREAM_RESOLUTION_ACTIVATE_DIALOG;
        memberSource = SOURCE_STREAM_RESOLUTION_ACTIVATE_DOWNLOAD_INTERCEPT;
        memberSource = SOURCE_MEMBER_PROMOTION;
        MemberSource[] memberSourceArray = new MemberSource[]{memberSource, memberSource, memberSource, memberSource, memberSource, memberSource, memberSource, memberSource, memberSource, memberSource, memberSource, memberSource, memberSource, memberSource};
        return memberSourceArray;
    }

    static {
        Object object = new MemberSource("SOURCE_HDDL", 0, "HDDL");
        SOURCE_HDDL = object;
        object = new MemberSource("SOURCE_MULTI_DL", 1, "Multi_DL_DIALOG");
        SOURCE_MULTI_DL = object;
        object = new MemberSource("SOURCE_AD_DIALOG", 2, "AD_DIALOG");
        SOURCE_AD_DIALOG = object;
        object = new MemberSource("SOURCE_DOWNLOAD_DIALOG", 3, "DOWNLOAD_DIALOG");
        SOURCE_DOWNLOAD_DIALOG = object;
        object = new MemberSource("SOURCE_LANDSCAPE_PLAY", 4, "LANDSCAPE_PLAY");
        SOURCE_LANDSCAPE_PLAY = object;
        object = new MemberSource("SOURCE_OTHER_DOWNLOAD_DIALOG", 5, "OTHER_DOWNLOAD_DIALOG");
        SOURCE_OTHER_DOWNLOAD_DIALOG = object;
        String string2 = "SOURCE_AD";
        object = new MemberSource(string2, 6, string2);
        SOURCE_AD = object;
        string2 = "THREE_IN_ONE_POPUP";
        object = new MemberSource(string2, 7, string2);
        THREE_IN_ONE_POPUP = object;
        object = new MemberSource("SOURCE_STREAM_RESOLUTION_DIALOG", 8, "STREAM_RESOLUTION_DIALOG");
        SOURCE_STREAM_RESOLUTION_DIALOG = object;
        object = new MemberSource("SOURCE_STREAM_RESOLUTION_TIP", 9, "STREAM_RESOLUTION_TIP");
        SOURCE_STREAM_RESOLUTION_TIP = object;
        string2 = "SOURCE_STREAM_RESOLUTION_START_PLAY_ERROR";
        object = new MemberSource(string2, 10, string2);
        SOURCE_STREAM_RESOLUTION_START_PLAY_ERROR = object;
        string2 = "SOURCE_STREAM_RESOLUTION_ACTIVATE_DIALOG";
        object = new MemberSource(string2, 11, string2);
        SOURCE_STREAM_RESOLUTION_ACTIVATE_DIALOG = object;
        string2 = "SOURCE_STREAM_RESOLUTION_ACTIVATE_DOWNLOAD_INTERCEPT";
        object = new MemberSource(string2, 12, string2);
        SOURCE_STREAM_RESOLUTION_ACTIVATE_DOWNLOAD_INTERCEPT = object;
        object = new MemberSource("SOURCE_MEMBER_PROMOTION", 13, "MEMBER_PROMOTION");
        SOURCE_MEMBER_PROMOTION = object;
        object = MemberSource.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        CREATOR = object = new MemberSource$a();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MemberSource() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MemberSource valueOf(String string2) {
        return Enum.valueOf(MemberSource.class, string2);
    }

    public static MemberSource[] values() {
        return (MemberSource[])$VALUES.clone();
    }

    public final int describeContents() {
        return 0;
    }

    public final String getValue() {
        return this.value;
    }

    public String toString() {
        return this.value;
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.name();
        parcel.writeString(string2);
    }
}

