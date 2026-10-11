/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.player.mediasession.MediaItem$a;
import com.transsion.player.mediasession.MediaItem$b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MediaItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final MediaItem$a Companion;
    public static final String MUSIC_FLOAT_STATE_COMPLETION = "completion";
    public static final String MUSIC_FLOAT_STATE_ERROR = "error";
    public static final String MUSIC_FLOAT_STATE_IDEA = "idea";
    public static final String MUSIC_FLOAT_STATE_PAUSE = "pause";
    public static final String MUSIC_FLOAT_STATE_PLAY = "play";
    private Intent clickIntent;
    private String coverUrl;
    private Long duration;
    private Boolean inBackground;
    private Boolean isMusic;
    private String mediaId;
    private String ops;
    private String pageName;
    private PendingIntent pendingIntent;
    private Long position;
    private String state;
    private String subTitle;
    private String subjectId;
    private String title;

    static {
        Object object = new MediaItem$a(null);
        Companion = object;
        CREATOR = object = new MediaItem$b();
    }

    public MediaItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public MediaItem(String string2, String string3, String string4, Long l8, Long l9, String string5, PendingIntent pendingIntent, Intent intent, String string6, String string7, Boolean bl, String string8, Boolean bl2, String string9) {
        this.title = string2;
        this.subTitle = string3;
        this.coverUrl = string4;
        this.duration = l8;
        this.position = l9;
        this.state = string5;
        this.pendingIntent = pendingIntent;
        this.clickIntent = intent;
        this.subjectId = string6;
        this.mediaId = string7;
        this.isMusic = bl;
        this.pageName = string8;
        this.inBackground = bl2;
        this.ops = string9;
    }

    public /* synthetic */ MediaItem(String object, String string2, String string3, Long object2, Long l8, String object3, PendingIntent object4, Intent parcelable, String object5, String string4, Boolean object6, String object7, Boolean object8, String object9, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bl;
        String string5;
        String string6;
        Intent intent;
        PendingIntent pendingIntent;
        Long l9;
        Long l10;
        String string7;
        String string8;
        String string9;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = null;
        if (n10 != 0) {
            n10 = 0;
            string9 = null;
        } else {
            string9 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            string8 = null;
        } else {
            string8 = string2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            string7 = null;
        } else {
            string7 = string3;
        }
        int n13 = n9 & 8;
        if (n13 != 0) {
            n13 = 0;
            l10 = null;
        } else {
            l10 = object2;
        }
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            l9 = null;
        } else {
            l9 = l8;
        }
        int n15 = n9 & 0x20;
        Object object10 = n15 != 0 ? MUSIC_FLOAT_STATE_IDEA : object3;
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            pendingIntent = null;
        } else {
            pendingIntent = object4;
        }
        int n17 = n9 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            intent = null;
        } else {
            intent = parcelable;
        }
        int n18 = n9 & 0x100;
        if (n18 != 0) {
            n18 = 0;
            string6 = null;
        } else {
            string6 = object5;
        }
        int n19 = n9 & 0x200;
        if (n19 != 0) {
            n19 = 0;
            string5 = null;
        } else {
            string5 = string4;
        }
        int n20 = n9 & 0x400;
        if (n20 != 0) {
            n20 = 0;
            bl = null;
        } else {
            bl = object6;
        }
        int n21 = n9 & 0x800;
        Object object11 = n21 != 0 ? "" : object7;
        int n22 = n9 & 0x1000;
        Object object12 = n22 != 0 ? Boolean.FALSE : object8;
        if ((n9 &= 0x2000) == 0) {
            string10 = object9;
        }
        object = this;
        string2 = string9;
        string3 = string8;
        object2 = string7;
        l8 = l10;
        object3 = l9;
        object4 = object10;
        parcelable = pendingIntent;
        object5 = intent;
        string4 = string6;
        object6 = string5;
        object7 = bl;
        object8 = object11;
        object9 = object12;
        this(string9, string8, string7, l10, l9, (String)object10, pendingIntent, intent, string6, string5, bl, (String)object11, (Boolean)object12, string10);
    }

    public static /* synthetic */ MediaItem copy$default(MediaItem mediaItem, String string2, String string3, String string4, Long l8, Long l9, String string5, PendingIntent pendingIntent, Intent intent, String string6, String string7, Boolean bl, String string8, Boolean bl2, String string9, int n8, Object object) {
        MediaItem mediaItem2 = mediaItem;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = n10 != 0 ? mediaItem.title : string2;
        int n11 = n9 & 2;
        String string11 = n11 != 0 ? mediaItem2.subTitle : string3;
        int n12 = n9 & 4;
        String string12 = n12 != 0 ? mediaItem2.coverUrl : string4;
        int n13 = n9 & 8;
        Long l10 = n13 != 0 ? mediaItem2.duration : l8;
        int n14 = n9 & 0x10;
        Long l11 = n14 != 0 ? mediaItem2.position : l9;
        int n15 = n9 & 0x20;
        String string13 = n15 != 0 ? mediaItem2.state : string5;
        int n16 = n9 & 0x40;
        PendingIntent pendingIntent2 = n16 != 0 ? mediaItem2.pendingIntent : pendingIntent;
        int n17 = n9 & 0x80;
        Intent intent2 = n17 != 0 ? mediaItem2.clickIntent : intent;
        int n18 = n9 & 0x100;
        String string14 = n18 != 0 ? mediaItem2.subjectId : string6;
        int n19 = n9 & 0x200;
        String string15 = n19 != 0 ? mediaItem2.mediaId : string7;
        int n20 = n9 & 0x400;
        Boolean bl3 = n20 != 0 ? mediaItem2.isMusic : bl;
        int n21 = n9 & 0x800;
        String string16 = n21 != 0 ? mediaItem2.pageName : string8;
        int n22 = n9 & 0x1000;
        Boolean bl4 = n22 != 0 ? mediaItem2.inBackground : bl2;
        String string17 = (n9 &= 0x2000) != 0 ? mediaItem2.ops : string9;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        l8 = l10;
        l9 = l11;
        string5 = string13;
        pendingIntent = pendingIntent2;
        intent = intent2;
        string6 = string14;
        string7 = string15;
        bl = bl3;
        string8 = string16;
        bl2 = bl4;
        string9 = string17;
        return mediaItem.copy(string10, string11, string12, l10, l11, string13, pendingIntent2, intent2, string14, string15, bl3, string16, bl4, string17);
    }

    public final String component1() {
        return this.title;
    }

    public final String component10() {
        return this.mediaId;
    }

    public final Boolean component11() {
        return this.isMusic;
    }

    public final String component12() {
        return this.pageName;
    }

    public final Boolean component13() {
        return this.inBackground;
    }

    public final String component14() {
        return this.ops;
    }

    public final String component2() {
        return this.subTitle;
    }

    public final String component3() {
        return this.coverUrl;
    }

    public final Long component4() {
        return this.duration;
    }

    public final Long component5() {
        return this.position;
    }

    public final String component6() {
        return this.state;
    }

    public final PendingIntent component7() {
        return this.pendingIntent;
    }

    public final Intent component8() {
        return this.clickIntent;
    }

    public final String component9() {
        return this.subjectId;
    }

    public final MediaItem copy(String string2, String string3, String string4, Long l8, Long l9, String string5, PendingIntent pendingIntent, Intent intent, String string6, String string7, Boolean bl, String string8, Boolean bl2, String string9) {
        MediaItem mediaItem = new MediaItem(string2, string3, string4, l8, l9, string5, pendingIntent, intent, string6, string7, bl, string8, bl2, string9);
        return mediaItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MediaItem;
        if (!bl2) {
            return false;
        }
        object = (MediaItem)object;
        Object object2 = this.title;
        Object object3 = ((MediaItem)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subTitle;
        object3 = ((MediaItem)object).subTitle;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.coverUrl;
        object3 = ((MediaItem)object).coverUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.duration;
        object3 = ((MediaItem)object).duration;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.position;
        object3 = ((MediaItem)object).position;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.state;
        object3 = ((MediaItem)object).state;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pendingIntent;
        object3 = ((MediaItem)object).pendingIntent;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.clickIntent;
        object3 = ((MediaItem)object).clickIntent;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjectId;
        object3 = ((MediaItem)object).subjectId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.mediaId;
        object3 = ((MediaItem)object).mediaId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.isMusic;
        object3 = ((MediaItem)object).isMusic;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pageName;
        object3 = ((MediaItem)object).pageName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.inBackground;
        object3 = ((MediaItem)object).inBackground;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((MediaItem)object).ops;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Intent getClickIntent() {
        return this.clickIntent;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final Boolean getInBackground() {
        return this.inBackground;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final PendingIntent getPendingIntent() {
        return this.pendingIntent;
    }

    public final Long getPosition() {
        return this.position;
    }

    public final String getState() {
        return this.state;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.subTitle;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.coverUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.duration;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.position;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.state;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.pendingIntent;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((PendingIntent)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.clickIntent;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subjectId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.mediaId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.isMusic;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.pageName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.inBackground;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final Boolean isMusic() {
        return this.isMusic;
    }

    public final void setClickIntent(Intent intent) {
        this.clickIntent = intent;
    }

    public final void setCoverUrl(String string2) {
        this.coverUrl = string2;
    }

    public final void setDuration(Long l8) {
        this.duration = l8;
    }

    public final void setInBackground(Boolean bl) {
        this.inBackground = bl;
    }

    public final void setMediaId(String string2) {
        this.mediaId = string2;
    }

    public final void setMusic(Boolean bl) {
        this.isMusic = bl;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPageName(String string2) {
        this.pageName = string2;
    }

    public final void setPendingIntent(PendingIntent pendingIntent) {
        this.pendingIntent = pendingIntent;
    }

    public final void setPosition(Long l8) {
        this.position = l8;
    }

    public final void setState(String string2) {
        this.state = string2;
    }

    public final void setSubTitle(String string2) {
        this.subTitle = string2;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.subTitle;
        String string4 = this.coverUrl;
        Long l8 = this.duration;
        Long l9 = this.position;
        String string5 = this.state;
        PendingIntent pendingIntent = this.pendingIntent;
        Intent intent = this.clickIntent;
        String string6 = this.subjectId;
        String string7 = this.mediaId;
        Boolean bl = this.isMusic;
        String string8 = this.pageName;
        Boolean bl2 = this.inBackground;
        String string9 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediaItem(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", subTitle=");
        stringBuilder.append(string3);
        stringBuilder.append(", coverUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", duration=");
        stringBuilder.append(l8);
        stringBuilder.append(", position=");
        stringBuilder.append(l9);
        stringBuilder.append(", state=");
        stringBuilder.append(string5);
        stringBuilder.append(", pendingIntent=");
        stringBuilder.append(pendingIntent);
        stringBuilder.append(", clickIntent=");
        stringBuilder.append(intent);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string6);
        stringBuilder.append(", mediaId=");
        stringBuilder.append(string7);
        stringBuilder.append(", isMusic=");
        stringBuilder.append(bl);
        stringBuilder.append(", pageName=");
        stringBuilder.append(string8);
        stringBuilder.append(", inBackground=");
        stringBuilder.append(bl2);
        stringBuilder.append(", ops=");
        stringBuilder.append(string9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        long l8;
        Intrinsics.h(parcel, "dest");
        Object object = this.title;
        parcel.writeString((String)object);
        object = this.subTitle;
        parcel.writeString((String)object);
        object = this.coverUrl;
        parcel.writeString((String)object);
        object = this.duration;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.position;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.state;
        parcel.writeString((String)object);
        object = this.pendingIntent;
        parcel.writeParcelable((Parcelable)object, n8);
        object = this.clickIntent;
        parcel.writeParcelable((Parcelable)object, n8);
        Object object2 = this.subjectId;
        parcel.writeString((String)object2);
        object2 = this.mediaId;
        parcel.writeString((String)object2);
        object2 = this.isMusic;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object2).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object2 = this.pageName;
        parcel.writeString((String)object2);
        object2 = this.inBackground;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object2).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object2 = this.ops;
        parcel.writeString((String)object2);
    }
}

