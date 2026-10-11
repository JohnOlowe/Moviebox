package com.transsion.player.mediasession;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b+\b\b\u0018\u0000 `2\u00020\u0001:\u0001aB¯\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0012\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010!J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010!J\u0012\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010!J\u0012\u00101\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b1\u0010/J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010!J¸\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b5\u0010!J\u0010\u00106\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b6\u0010\u001fJ\u001a\u00109\u001a\u00020\u00102\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b9\u0010:R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010!\"\u0004\b=\u0010>R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010;\u001a\u0004\b?\u0010!\"\u0004\b@\u0010>R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010;\u001a\u0004\bA\u0010!\"\u0004\bB\u0010>R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010C\u001a\u0004\bD\u0010%\"\u0004\bE\u0010FR$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010C\u001a\u0004\bG\u0010%\"\u0004\bH\u0010FR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010;\u001a\u0004\bI\u0010!\"\u0004\bJ\u0010>R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010K\u001a\u0004\bL\u0010)\"\u0004\bM\u0010NR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010O\u001a\u0004\bP\u0010+\"\u0004\bQ\u0010RR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010;\u001a\u0004\bS\u0010!\"\u0004\bT\u0010>R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010;\u001a\u0004\bU\u0010!\"\u0004\bV\u0010>R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010W\u001a\u0004\b\u0011\u0010/\"\u0004\bX\u0010YR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010;\u001a\u0004\bZ\u0010!\"\u0004\b[\u0010>R$\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010W\u001a\u0004\b\\\u0010/\"\u0004\b]\u0010YR$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010;\u001a\u0004\b^\u0010!\"\u0004\b_\u0010>¨\u0006b"}, d2 = {"Lcom/transsion/player/mediasession/MediaItem;", "Landroid/os/Parcelable;", "", "title", "subTitle", "coverUrl", "", "duration", "position", "state", "Landroid/app/PendingIntent;", "pendingIntent", "Landroid/content/Intent;", "clickIntent", "subjectId", "mediaId", "", "isMusic", "pageName", "inBackground", "ops", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Long;", "component5", "component6", "component7", "()Landroid/app/PendingIntent;", "component8", "()Landroid/content/Intent;", "component9", "component10", "component11", "()Ljava/lang/Boolean;", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/transsion/player/mediasession/MediaItem;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getSubTitle", "setSubTitle", "getCoverUrl", "setCoverUrl", "Ljava/lang/Long;", "getDuration", "setDuration", "(Ljava/lang/Long;)V", "getPosition", "setPosition", "getState", "setState", "Landroid/app/PendingIntent;", "getPendingIntent", "setPendingIntent", "(Landroid/app/PendingIntent;)V", "Landroid/content/Intent;", "getClickIntent", "setClickIntent", "(Landroid/content/Intent;)V", "getSubjectId", "setSubjectId", "getMediaId", "setMediaId", "Ljava/lang/Boolean;", "setMusic", "(Ljava/lang/Boolean;)V", "getPageName", "setPageName", "getInBackground", "setInBackground", "getOps", "setOps", "Companion", "a", "LibPlayer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaItem> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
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

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Parcelable.Creator {
        /* renamed from: a */
        public final MediaItem createFromParcel(Parcel parcel) {
            Long l11;
            Long l12;
            Boolean bool;
            Boolean bool2;
            boolean z10;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                l11 = null;
            } else {
                l11 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                l12 = null;
            } else {
                l12 = Long.valueOf(parcel.readLong());
            }
            String readString4 = parcel.readString();
            Class<MediaItem> cls = MediaItem.class;
            PendingIntent pendingIntent = (PendingIntent) parcel2.readParcelable(cls.getClassLoader());
            Intent intent = (Intent) parcel2.readParcelable(cls.getClassLoader());
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            boolean z11 = false;
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            String readString7 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z11 = true;
                }
                bool2 = Boolean.valueOf(z11);
            }
            return new MediaItem(readString, readString2, readString3, l11, l12, readString4, pendingIntent, intent, readString5, readString6, bool, readString7, bool2, parcel.readString());
        }

        /* renamed from: b */
        public final MediaItem[] newArray(int i11) {
            return new MediaItem[i11];
        }
    }

    public MediaItem() {
        this((String) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (PendingIntent) null, (Intent) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (String) null, 16383, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MediaItem copy$default(MediaItem mediaItem, String str, String str2, String str3, Long l11, Long l12, String str4, PendingIntent pendingIntent2, Intent intent, String str5, String str6, Boolean bool, String str7, Boolean bool2, String str8, int i11, Object obj) {
        String str9;
        String str10;
        String str11;
        Long l13;
        Long l14;
        String str12;
        PendingIntent pendingIntent3;
        Intent intent2;
        String str13;
        String str14;
        Boolean bool3;
        String str15;
        Boolean bool4;
        String str16;
        MediaItem mediaItem2 = mediaItem;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str9 = mediaItem2.title;
        } else {
            str9 = str;
        }
        if ((i12 & 2) != 0) {
            str10 = mediaItem2.subTitle;
        } else {
            str10 = str2;
        }
        if ((i12 & 4) != 0) {
            str11 = mediaItem2.coverUrl;
        } else {
            str11 = str3;
        }
        if ((i12 & 8) != 0) {
            l13 = mediaItem2.duration;
        } else {
            l13 = l11;
        }
        if ((i12 & 16) != 0) {
            l14 = mediaItem2.position;
        } else {
            l14 = l12;
        }
        if ((i12 & 32) != 0) {
            str12 = mediaItem2.state;
        } else {
            str12 = str4;
        }
        if ((i12 & 64) != 0) {
            pendingIntent3 = mediaItem2.pendingIntent;
        } else {
            pendingIntent3 = pendingIntent2;
        }
        if ((i12 & 128) != 0) {
            intent2 = mediaItem2.clickIntent;
        } else {
            intent2 = intent;
        }
        if ((i12 & 256) != 0) {
            str13 = mediaItem2.subjectId;
        } else {
            str13 = str5;
        }
        if ((i12 & 512) != 0) {
            str14 = mediaItem2.mediaId;
        } else {
            str14 = str6;
        }
        if ((i12 & 1024) != 0) {
            bool3 = mediaItem2.isMusic;
        } else {
            bool3 = bool;
        }
        if ((i12 & 2048) != 0) {
            str15 = mediaItem2.pageName;
        } else {
            str15 = str7;
        }
        if ((i12 & 4096) != 0) {
            bool4 = mediaItem2.inBackground;
        } else {
            bool4 = bool2;
        }
        if ((i12 & 8192) != 0) {
            str16 = mediaItem2.ops;
        } else {
            str16 = str8;
        }
        return mediaItem.copy(str9, str10, str11, l13, l14, str12, pendingIntent3, intent2, str13, str14, bool3, str15, bool4, str16);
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

    public final MediaItem copy(String str, String str2, String str3, Long l11, Long l12, String str4, PendingIntent pendingIntent2, Intent intent, String str5, String str6, Boolean bool, String str7, Boolean bool2, String str8) {
        return new MediaItem(str, str2, str3, l11, l12, str4, pendingIntent2, intent, str5, str6, bool, str7, bool2, str8);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) obj;
        if (Intrinsics.c(this.title, mediaItem.title) && Intrinsics.c(this.subTitle, mediaItem.subTitle) && Intrinsics.c(this.coverUrl, mediaItem.coverUrl) && Intrinsics.c(this.duration, mediaItem.duration) && Intrinsics.c(this.position, mediaItem.position) && Intrinsics.c(this.state, mediaItem.state) && Intrinsics.c(this.pendingIntent, mediaItem.pendingIntent) && Intrinsics.c(this.clickIntent, mediaItem.clickIntent) && Intrinsics.c(this.subjectId, mediaItem.subjectId) && Intrinsics.c(this.mediaId, mediaItem.mediaId) && Intrinsics.c(this.isMusic, mediaItem.isMusic) && Intrinsics.c(this.pageName, mediaItem.pageName) && Intrinsics.c(this.inBackground, mediaItem.inBackground) && Intrinsics.c(this.ops, mediaItem.ops)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        String str = this.title;
        int i24 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i25 = i11 * 31;
        String str2 = this.subTitle;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i26 = (i25 + i12) * 31;
        String str3 = this.coverUrl;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i27 = (i26 + i13) * 31;
        Long l11 = this.duration;
        if (l11 == null) {
            i14 = 0;
        } else {
            i14 = l11.hashCode();
        }
        int i28 = (i27 + i14) * 31;
        Long l12 = this.position;
        if (l12 == null) {
            i15 = 0;
        } else {
            i15 = l12.hashCode();
        }
        int i29 = (i28 + i15) * 31;
        String str4 = this.state;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i30 = (i29 + i16) * 31;
        PendingIntent pendingIntent2 = this.pendingIntent;
        if (pendingIntent2 == null) {
            i17 = 0;
        } else {
            i17 = pendingIntent2.hashCode();
        }
        int i31 = (i30 + i17) * 31;
        Intent intent = this.clickIntent;
        if (intent == null) {
            i18 = 0;
        } else {
            i18 = intent.hashCode();
        }
        int i32 = (i31 + i18) * 31;
        String str5 = this.subjectId;
        if (str5 == null) {
            i19 = 0;
        } else {
            i19 = str5.hashCode();
        }
        int i33 = (i32 + i19) * 31;
        String str6 = this.mediaId;
        if (str6 == null) {
            i20 = 0;
        } else {
            i20 = str6.hashCode();
        }
        int i34 = (i33 + i20) * 31;
        Boolean bool = this.isMusic;
        if (bool == null) {
            i21 = 0;
        } else {
            i21 = bool.hashCode();
        }
        int i35 = (i34 + i21) * 31;
        String str7 = this.pageName;
        if (str7 == null) {
            i22 = 0;
        } else {
            i22 = str7.hashCode();
        }
        int i36 = (i35 + i22) * 31;
        Boolean bool2 = this.inBackground;
        if (bool2 == null) {
            i23 = 0;
        } else {
            i23 = bool2.hashCode();
        }
        int i37 = (i36 + i23) * 31;
        String str8 = this.ops;
        if (str8 != null) {
            i24 = str8.hashCode();
        }
        return i37 + i24;
    }

    public final Boolean isMusic() {
        return this.isMusic;
    }

    public final void setClickIntent(Intent intent) {
        this.clickIntent = intent;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setDuration(Long l11) {
        this.duration = l11;
    }

    public final void setInBackground(Boolean bool) {
        this.inBackground = bool;
    }

    public final void setMediaId(String str) {
        this.mediaId = str;
    }

    public final void setMusic(Boolean bool) {
        this.isMusic = bool;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPageName(String str) {
        this.pageName = str;
    }

    public final void setPendingIntent(PendingIntent pendingIntent2) {
        this.pendingIntent = pendingIntent2;
    }

    public final void setPosition(Long l11) {
        this.position = l11;
    }

    public final void setState(String str) {
        this.state = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subTitle;
        String str3 = this.coverUrl;
        Long l11 = this.duration;
        Long l12 = this.position;
        String str4 = this.state;
        PendingIntent pendingIntent2 = this.pendingIntent;
        Intent intent = this.clickIntent;
        String str5 = this.subjectId;
        String str6 = this.mediaId;
        Boolean bool = this.isMusic;
        String str7 = this.pageName;
        Boolean bool2 = this.inBackground;
        String str8 = this.ops;
        return "MediaItem(title=" + str + ", subTitle=" + str2 + ", coverUrl=" + str3 + ", duration=" + l11 + ", position=" + l12 + ", state=" + str4 + ", pendingIntent=" + pendingIntent2 + ", clickIntent=" + intent + ", subjectId=" + str5 + ", mediaId=" + str6 + ", isMusic=" + bool + ", pageName=" + str7 + ", inBackground=" + bool2 + ", ops=" + str8 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.coverUrl);
        Long l11 = this.duration;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        Long l12 = this.position;
        if (l12 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l12.longValue());
        }
        parcel.writeString(this.state);
        parcel.writeParcelable(this.pendingIntent, i11);
        parcel.writeParcelable(this.clickIntent, i11);
        parcel.writeString(this.subjectId);
        parcel.writeString(this.mediaId);
        Boolean bool = this.isMusic;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.pageName);
        Boolean bool2 = this.inBackground;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.ops);
    }

    public MediaItem(String str, String str2, String str3, Long l11, Long l12, String str4, PendingIntent pendingIntent2, Intent intent, String str5, String str6, Boolean bool, String str7, Boolean bool2, String str8) {
        this.title = str;
        this.subTitle = str2;
        this.coverUrl = str3;
        this.duration = l11;
        this.position = l12;
        this.state = str4;
        this.pendingIntent = pendingIntent2;
        this.clickIntent = intent;
        this.subjectId = str5;
        this.mediaId = str6;
        this.isMusic = bool;
        this.pageName = str7;
        this.inBackground = bool2;
        this.ops = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MediaItem(java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.Long r19, java.lang.Long r20, java.lang.String r21, android.app.PendingIntent r22, android.content.Intent r23, java.lang.String r24, java.lang.String r25, java.lang.Boolean r26, java.lang.String r27, java.lang.Boolean r28, java.lang.String r29, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
        /*
            r15 = this;
            r0 = r30
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r16
        L_0x000b:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r17
        L_0x0013:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            r4 = r2
            goto L_0x001b
        L_0x0019:
            r4 = r18
        L_0x001b:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0021
            r5 = r2
            goto L_0x0023
        L_0x0021:
            r5 = r19
        L_0x0023:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            r6 = r2
            goto L_0x002b
        L_0x0029:
            r6 = r20
        L_0x002b:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0032
            java.lang.String r7 = "idea"
            goto L_0x0034
        L_0x0032:
            r7 = r21
        L_0x0034:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x003a
            r8 = r2
            goto L_0x003c
        L_0x003a:
            r8 = r22
        L_0x003c:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0042
            r9 = r2
            goto L_0x0044
        L_0x0042:
            r9 = r23
        L_0x0044:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x004a
            r10 = r2
            goto L_0x004c
        L_0x004a:
            r10 = r24
        L_0x004c:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0052
            r11 = r2
            goto L_0x0054
        L_0x0052:
            r11 = r25
        L_0x0054:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005a
            r12 = r2
            goto L_0x005c
        L_0x005a:
            r12 = r26
        L_0x005c:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0063
            java.lang.String r13 = ""
            goto L_0x0065
        L_0x0063:
            r13 = r27
        L_0x0065:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x006c
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            goto L_0x006e
        L_0x006c:
            r14 = r28
        L_0x006e:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L_0x0073
            goto L_0x0075
        L_0x0073:
            r2 = r29
        L_0x0075:
            r16 = r15
            r17 = r1
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r13
            r29 = r14
            r30 = r2
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.mediasession.MediaItem.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, java.lang.String, android.app.PendingIntent, android.content.Intent, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.Boolean, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
