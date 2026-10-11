/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.moviedetailapi.bean.PlayListItemBean$a;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PlayListItemBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private boolean builtIn;
    private String deepLink;
    private String id;
    private transient boolean isLastOne;
    private String md5;
    private String ops;
    private List subjects;
    private String title;

    static {
        PlayListItemBean$a playListItemBean$a = new PlayListItemBean$a();
        CREATOR = playListItemBean$a;
    }

    public PlayListItemBean(String string2, String string3, String string4, List list2, String string5, boolean bl, String string6, boolean bl2) {
        this.id = string2;
        this.deepLink = string3;
        this.ops = string4;
        this.subjects = list2;
        this.title = string5;
        this.builtIn = bl;
        this.md5 = string6;
        this.isLastOne = bl2;
    }

    public /* synthetic */ PlayListItemBean(String string2, String string3, String string4, List list2, String string5, boolean bl, String string6, boolean bl2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string7;
        int n9 = n8;
        int n10 = n8 & 0x20;
        boolean bl3 = n10 != 0 ? false : bl;
        n10 = n9 & 0x40;
        if (n10 != 0) {
            n10 = 0;
            string7 = null;
        } else {
            string7 = string6;
        }
        boolean bl4 = (n9 &= 0x80) != 0 ? false : bl2;
        this(string2, string3, string4, list2, string5, bl3, string7, bl4);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ PlayListItemBean copy$default(PlayListItemBean playListItemBean, String string2, String string3, String string4, List list2, String string5, boolean bl, String string6, boolean bl2, int n8, Object object) {
        void var23_27;
        void var9_10;
        PlayListItemBean playListItemBean2 = playListItemBean;
        int bl3 = var9_10;
        int n9 = var9_10 & 1;
        String string7 = n9 != 0 ? playListItemBean.id : string2;
        int n10 = bl3 & 2;
        String string8 = n10 != 0 ? playListItemBean2.deepLink : string3;
        int n11 = bl3 & 4;
        String string9 = n11 != 0 ? playListItemBean2.ops : string4;
        int n12 = bl3 & 8;
        List list3 = n12 != 0 ? playListItemBean2.subjects : list2;
        int n13 = bl3 & 0x10;
        String string10 = n13 != 0 ? playListItemBean2.title : string5;
        int n14 = bl3 & 0x20;
        if (n14 != 0) {
            boolean bl4 = playListItemBean2.builtIn;
        } else {
            boolean bl5 = bl;
        }
        int n15 = bl3 & 0x40;
        String string11 = n15 != 0 ? playListItemBean2.md5 : string6;
        bl3 = (bl3 &= 0x80) ? (int)playListItemBean2.isLastOne : (int)bl2;
        string2 = string7;
        string3 = string8;
        string4 = string9;
        list2 = list3;
        string5 = string10;
        bl = var23_27;
        string6 = string11;
        int bl6 = bl3;
        return playListItemBean.copy(string7, string8, string9, list3, string10, (boolean)var23_27, string11, (boolean)bl3);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.deepLink;
    }

    public final String component3() {
        return this.ops;
    }

    public final List component4() {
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

    public final PlayListItemBean copy(String string2, String string3, String string4, List list2, String string5, boolean bl, String string6, boolean bl2) {
        PlayListItemBean playListItemBean = new PlayListItemBean(string2, string3, string4, list2, string5, bl, string6, bl2);
        return playListItemBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PlayListItemBean;
        if (!bl2) {
            return false;
        }
        object = (PlayListItemBean)object;
        Object object2 = this.id;
        Object object3 = ((PlayListItemBean)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deepLink;
        object3 = ((PlayListItemBean)object).deepLink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object3 = ((PlayListItemBean)object).ops;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjects;
        object3 = ((PlayListItemBean)object).subjects;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((PlayListItemBean)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.builtIn;
        boolean bl3 = ((PlayListItemBean)object).builtIn;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.md5;
        object3 = ((PlayListItemBean)object).md5;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.isLastOne;
        boolean bl4 = ((PlayListItemBean)object).isLastOne;
        if (bl2 != bl4) {
            return false;
        }
        return bl;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getOps() {
        return this.ops;
    }

    public final List getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.deepLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subjects;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.builtIn);
        n9 = (n9 + n8) * 31;
        object = this.md5;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = e.a(this.isLastOne);
        return n9 + n10;
    }

    public final boolean isLastOne() {
        return this.isLastOne;
    }

    public final void setBuiltIn(boolean bl) {
        this.builtIn = bl;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setLastOne(boolean bl) {
        this.isLastOne = bl;
    }

    public final void setMd5(String string2) {
        this.md5 = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setSubjects(List list2) {
        this.subjects = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.deepLink;
        String string4 = this.ops;
        List list2 = this.subjects;
        String string5 = this.title;
        boolean bl = this.builtIn;
        String string6 = this.md5;
        boolean bl2 = this.isLastOne;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayListItemBean(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", deepLink=");
        stringBuilder.append(string3);
        stringBuilder.append(", ops=");
        stringBuilder.append(string4);
        stringBuilder.append(", subjects=");
        stringBuilder.append(list2);
        stringBuilder.append(", title=");
        stringBuilder.append(string5);
        stringBuilder.append(", builtIn=");
        stringBuilder.append(bl);
        stringBuilder.append(", md5=");
        stringBuilder.append(string6);
        stringBuilder.append(", isLastOne=");
        stringBuilder.append(bl2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.deepLink;
        parcel.writeString((String)object);
        object = this.ops;
        parcel.writeString((String)object);
        object = this.subjects;
        if (object == null) {
            n8 = 0;
            object = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                Serializable serializable = (Serializable)object.next();
                parcel.writeSerializable(serializable);
            }
        }
        object = this.title;
        parcel.writeString((String)object);
        n8 = this.builtIn ? 1 : 0;
        parcel.writeInt(n8);
        object = this.md5;
        parcel.writeString((String)object);
        n8 = this.isLastOne ? 1 : 0;
        parcel.writeInt(n8);
    }
}

