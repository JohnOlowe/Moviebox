package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003Jk\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000bHÆ\u0001J\u0006\u0010.\u001a\u00020/J\u0013\u00100\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020/HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001J\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020/R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001a\u0010\r\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u001f\"\u0004\b$\u0010!¨\u0006:"}, d2 = {"Lcom/transsion/moviedetailapi/bean/PlayListItemBean;", "Landroid/os/Parcelable;", "id", "", "deepLink", "ops", "subjects", "", "Lcom/transsion/moviedetailapi/bean/Subject;", "title", "builtIn", "", "md5", "isLastOne", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getDeepLink", "setDeepLink", "getOps", "setOps", "getSubjects", "()Ljava/util/List;", "setSubjects", "(Ljava/util/List;)V", "getTitle", "setTitle", "getBuiltIn", "()Z", "setBuiltIn", "(Z)V", "getMd5", "setMd5", "setLastOne", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PlayListItemBean implements Parcelable {
    public static final Parcelable.Creator<PlayListItemBean> CREATOR = new a();
    private boolean builtIn;
    private String deepLink;

    /* renamed from: id  reason: collision with root package name */
    private String f56360id;
    private transient boolean isLastOne;
    private String md5;
    private String ops;
    private List<? extends Subject> subjects;
    private String title;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PlayListItemBean createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            boolean z10;
            boolean z11;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            String readString4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            String readString5 = parcel.readString();
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            return new PlayListItemBean(readString, readString2, readString3, arrayList, readString4, z10, readString5, z11);
        }

        /* renamed from: b */
        public final PlayListItemBean[] newArray(int i11) {
            return new PlayListItemBean[i11];
        }
    }

    public PlayListItemBean(String str, String str2, String str3, List<? extends Subject> list, String str4, boolean z10, String str5, boolean z11) {
        this.f56360id = str;
        this.deepLink = str2;
        this.ops = str3;
        this.subjects = list;
        this.title = str4;
        this.builtIn = z10;
        this.md5 = str5;
        this.isLastOne = z11;
    }

    public static /* synthetic */ PlayListItemBean copy$default(PlayListItemBean playListItemBean, String str, String str2, String str3, List list, String str4, boolean z10, String str5, boolean z11, int i11, Object obj) {
        String str6;
        String str7;
        String str8;
        List list2;
        String str9;
        boolean z12;
        String str10;
        boolean z13;
        PlayListItemBean playListItemBean2 = playListItemBean;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str6 = playListItemBean2.f56360id;
        } else {
            str6 = str;
        }
        if ((i12 & 2) != 0) {
            str7 = playListItemBean2.deepLink;
        } else {
            str7 = str2;
        }
        if ((i12 & 4) != 0) {
            str8 = playListItemBean2.ops;
        } else {
            str8 = str3;
        }
        if ((i12 & 8) != 0) {
            list2 = playListItemBean2.subjects;
        } else {
            list2 = list;
        }
        if ((i12 & 16) != 0) {
            str9 = playListItemBean2.title;
        } else {
            str9 = str4;
        }
        if ((i12 & 32) != 0) {
            z12 = playListItemBean2.builtIn;
        } else {
            z12 = z10;
        }
        if ((i12 & 64) != 0) {
            str10 = playListItemBean2.md5;
        } else {
            str10 = str5;
        }
        if ((i12 & 128) != 0) {
            z13 = playListItemBean2.isLastOne;
        } else {
            z13 = z11;
        }
        return playListItemBean.copy(str6, str7, str8, list2, str9, z12, str10, z13);
    }

    public final String component1() {
        return this.f56360id;
    }

    public final String component2() {
        return this.deepLink;
    }

    public final String component3() {
        return this.ops;
    }

    public final List<Subject> component4() {
        return this.subjects;
    }

    public final String component5() {
        return this.title;
    }

    public final boolean component6() {
        return this.builtIn;
    }

    public final String component7() {
        return this.md5;
    }

    public final boolean component8() {
        return this.isLastOne;
    }

    public final PlayListItemBean copy(String str, String str2, String str3, List<? extends Subject> list, String str4, boolean z10, String str5, boolean z11) {
        return new PlayListItemBean(str, str2, str3, list, str4, z10, str5, z11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayListItemBean)) {
            return false;
        }
        PlayListItemBean playListItemBean = (PlayListItemBean) obj;
        if (Intrinsics.c(this.f56360id, playListItemBean.f56360id) && Intrinsics.c(this.deepLink, playListItemBean.deepLink) && Intrinsics.c(this.ops, playListItemBean.ops) && Intrinsics.c(this.subjects, playListItemBean.subjects) && Intrinsics.c(this.title, playListItemBean.title) && this.builtIn == playListItemBean.builtIn && Intrinsics.c(this.md5, playListItemBean.md5) && this.isLastOne == playListItemBean.isLastOne) {
            return true;
        }
        return false;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getId() {
        return this.f56360id;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getOps() {
        return this.ops;
    }

    public final List<Subject> getSubjects() {
        return this.subjects;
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
        String str = this.f56360id;
        int i16 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i17 = i11 * 31;
        String str2 = this.deepLink;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        String str3 = this.ops;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        List<? extends Subject> list = this.subjects;
        if (list == null) {
            i14 = 0;
        } else {
            i14 = list.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        String str4 = this.title;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int a11 = (((i20 + i15) * 31) + e.a(this.builtIn)) * 31;
        String str5 = this.md5;
        if (str5 != null) {
            i16 = str5.hashCode();
        }
        return ((a11 + i16) * 31) + e.a(this.isLastOne);
    }

    public final boolean isLastOne() {
        return this.isLastOne;
    }

    public final void setBuiltIn(boolean z10) {
        this.builtIn = z10;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setId(String str) {
        this.f56360id = str;
    }

    public final void setLastOne(boolean z10) {
        this.isLastOne = z10;
    }

    public final void setMd5(String str) {
        this.md5 = str;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setSubjects(List<? extends Subject> list) {
        this.subjects = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.f56360id;
        String str2 = this.deepLink;
        String str3 = this.ops;
        List<? extends Subject> list = this.subjects;
        String str4 = this.title;
        boolean z10 = this.builtIn;
        String str5 = this.md5;
        boolean z11 = this.isLastOne;
        return "PlayListItemBean(id=" + str + ", deepLink=" + str2 + ", ops=" + str3 + ", subjects=" + list + ", title=" + str4 + ", builtIn=" + z10 + ", md5=" + str5 + ", isLastOne=" + z11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f56360id);
        parcel.writeString(this.deepLink);
        parcel.writeString(this.ops);
        List<? extends Subject> list = this.subjects;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (Serializable writeSerializable : list) {
                parcel.writeSerializable(writeSerializable);
            }
        }
        parcel.writeString(this.title);
        parcel.writeInt(this.builtIn ? 1 : 0);
        parcel.writeString(this.md5);
        parcel.writeInt(this.isLastOne ? 1 : 0);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PlayListItemBean(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.util.List r16, java.lang.String r17, boolean r18, java.lang.String r19, boolean r20, int r21, kotlin.jvm.internal.DefaultConstructorMarker r22) {
        /*
            r12 = this;
            r0 = r21
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r9 = r2
            goto L_0x000b
        L_0x0009:
            r9 = r18
        L_0x000b:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0012
            r1 = 0
            r10 = r1
            goto L_0x0014
        L_0x0012:
            r10 = r19
        L_0x0014:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x001a
            r11 = r2
            goto L_0x001c
        L_0x001a:
            r11 = r20
        L_0x001c:
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetailapi.bean.PlayListItemBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, boolean, java.lang.String, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
