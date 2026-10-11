package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Cover;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\b\u0018\u0000 =2\u00020\u0001:\u0001>B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0017Jd\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0017J\u0010\u0010#\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b#\u0010\u0015J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010,R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u00100R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010)\u001a\u0004\b1\u0010\u0017\"\u0004\b2\u0010,R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010)\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010,R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010)\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010,R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u00107\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u0010:R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010)\u001a\u0004\b;\u0010\u0017\"\u0004\b<\u0010,¨\u0006?"}, d2 = {"Lcom/transsion/home/bean/BffCommonOpData;", "Landroid/os/Parcelable;", "", "id", "Lcom/transsion/moviedetailapi/bean/Cover;", "image", "content", "deepLink", "opItemId", "", "postType", "ops", "<init>", "(Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/transsion/moviedetailapi/bean/Cover;", "component3", "component4", "component5", "component6", "()Ljava/lang/Integer;", "component7", "copy", "(Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/transsion/home/bean/BffCommonOpData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "Lcom/transsion/moviedetailapi/bean/Cover;", "getImage", "setImage", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "getContent", "setContent", "getDeepLink", "setDeepLink", "getOpItemId", "setOpItemId", "Ljava/lang/Integer;", "getPostType", "setPostType", "(Ljava/lang/Integer;)V", "getOps", "setOps", "Companion", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BffCommonOpData implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BffCommonOpData> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int POST_TYPE_AUDIO = 2;
    public static final int POST_TYPE_IMAGE = 1;
    public static final int POST_TYPE_TEXT = 0;
    public static final int POST_TYPE_VIDEO = 4;
    private String content;
    private String deepLink;

    /* renamed from: id  reason: collision with root package name */
    private String f53958id;
    private Cover image;
    private String opItemId;
    private String ops;
    private Integer postType;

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
        public final BffCommonOpData createFromParcel(Parcel parcel) {
            Integer valueOf;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            Cover cover = (Cover) parcel.readSerializable();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                valueOf = null;
            } else {
                valueOf = Integer.valueOf(parcel.readInt());
            }
            return new BffCommonOpData(readString, cover, readString2, readString3, readString4, valueOf, parcel.readString());
        }

        /* renamed from: b */
        public final BffCommonOpData[] newArray(int i11) {
            return new BffCommonOpData[i11];
        }
    }

    public BffCommonOpData() {
        this((String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ BffCommonOpData copy$default(BffCommonOpData bffCommonOpData, String str, Cover cover, String str2, String str3, String str4, Integer num, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = bffCommonOpData.f53958id;
        }
        if ((i11 & 2) != 0) {
            cover = bffCommonOpData.image;
        }
        Cover cover2 = cover;
        if ((i11 & 4) != 0) {
            str2 = bffCommonOpData.content;
        }
        String str6 = str2;
        if ((i11 & 8) != 0) {
            str3 = bffCommonOpData.deepLink;
        }
        String str7 = str3;
        if ((i11 & 16) != 0) {
            str4 = bffCommonOpData.opItemId;
        }
        String str8 = str4;
        if ((i11 & 32) != 0) {
            num = bffCommonOpData.postType;
        }
        Integer num2 = num;
        if ((i11 & 64) != 0) {
            str5 = bffCommonOpData.ops;
        }
        return bffCommonOpData.copy(str, cover2, str6, str7, str8, num2, str5);
    }

    public final String component1() {
        return this.f53958id;
    }

    public final Cover component2() {
        return this.image;
    }

    public final String component3() {
        return this.content;
    }

    public final String component4() {
        return this.deepLink;
    }

    public final String component5() {
        return this.opItemId;
    }

    public final Integer component6() {
        return this.postType;
    }

    public final String component7() {
        return this.ops;
    }

    public final BffCommonOpData copy(String str, Cover cover, String str2, String str3, String str4, Integer num, String str5) {
        return new BffCommonOpData(str, cover, str2, str3, str4, num, str5);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BffCommonOpData)) {
            return false;
        }
        BffCommonOpData bffCommonOpData = (BffCommonOpData) obj;
        if (Intrinsics.c(this.f53958id, bffCommonOpData.f53958id) && Intrinsics.c(this.image, bffCommonOpData.image) && Intrinsics.c(this.content, bffCommonOpData.content) && Intrinsics.c(this.deepLink, bffCommonOpData.deepLink) && Intrinsics.c(this.opItemId, bffCommonOpData.opItemId) && Intrinsics.c(this.postType, bffCommonOpData.postType) && Intrinsics.c(this.ops, bffCommonOpData.ops)) {
            return true;
        }
        return false;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getId() {
        return this.f53958id;
    }

    public final Cover getImage() {
        return this.image;
    }

    public final String getOpItemId() {
        return this.opItemId;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Integer getPostType() {
        return this.postType;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str = this.f53958id;
        int i17 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i18 = i11 * 31;
        Cover cover = this.image;
        if (cover == null) {
            i12 = 0;
        } else {
            i12 = cover.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        String str2 = this.content;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        String str3 = this.deepLink;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i21 = (i20 + i14) * 31;
        String str4 = this.opItemId;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        Integer num = this.postType;
        if (num == null) {
            i16 = 0;
        } else {
            i16 = num.hashCode();
        }
        int i23 = (i22 + i16) * 31;
        String str5 = this.ops;
        if (str5 != null) {
            i17 = str5.hashCode();
        }
        return i23 + i17;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setId(String str) {
        this.f53958id = str;
    }

    public final void setImage(Cover cover) {
        this.image = cover;
    }

    public final void setOpItemId(String str) {
        this.opItemId = str;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPostType(Integer num) {
        this.postType = num;
    }

    public String toString() {
        String str = this.f53958id;
        Cover cover = this.image;
        String str2 = this.content;
        String str3 = this.deepLink;
        String str4 = this.opItemId;
        Integer num = this.postType;
        String str5 = this.ops;
        return "BffCommonOpData(id=" + str + ", image=" + cover + ", content=" + str2 + ", deepLink=" + str3 + ", opItemId=" + str4 + ", postType=" + num + ", ops=" + str5 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        int intValue;
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f53958id);
        parcel.writeSerializable(this.image);
        parcel.writeString(this.content);
        parcel.writeString(this.deepLink);
        parcel.writeString(this.opItemId);
        Integer num = this.postType;
        if (num == null) {
            intValue = 0;
        } else {
            parcel.writeInt(1);
            intValue = num.intValue();
        }
        parcel.writeInt(intValue);
        parcel.writeString(this.ops);
    }

    public BffCommonOpData(String str, Cover cover, String str2, String str3, String str4, Integer num, String str5) {
        this.f53958id = str;
        this.image = cover;
        this.content = str2;
        this.deepLink = str3;
        this.opItemId = str4;
        this.postType = num;
        this.ops = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ BffCommonOpData(java.lang.String r7, com.transsion.moviedetailapi.bean.Cover r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.Integer r12, java.lang.String r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.bean.BffCommonOpData.<init>(java.lang.String, com.transsion.moviedetailapi.bean.Cover, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
