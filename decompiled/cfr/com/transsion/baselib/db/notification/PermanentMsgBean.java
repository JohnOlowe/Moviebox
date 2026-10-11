/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.notification.PermanentMsgBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PermanentMsgBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String deeplinkList;
    private String desc;
    private int id;
    private String imageList;
    private String messageId;
    private String style;
    private String title;

    static {
        PermanentMsgBean$a permanentMsgBean$a = new PermanentMsgBean$a();
        CREATOR = permanentMsgBean$a;
    }

    public PermanentMsgBean(int n8, String string2, String string3, String string4, String string5, String string6, String string7) {
        this.id = n8;
        this.deeplinkList = string2;
        this.desc = string3;
        this.imageList = string4;
        this.messageId = string5;
        this.style = string6;
        this.title = string7;
    }

    public /* synthetic */ PermanentMsgBean(int n8, String string2, String string3, String string4, String string5, String string6, String string7, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10;
        int n11 = n9 & 1;
        if (n11 != 0) {
            n11 = 0;
            n10 = 0;
        } else {
            n10 = n8;
        }
        this(n10, string2, string3, string4, string5, string6, string7);
    }

    public static /* synthetic */ PermanentMsgBean copy$default(PermanentMsgBean permanentMsgBean, int n8, String object, String string2, String object2, String string3, String string4, String string5, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = permanentMsgBean.id;
        }
        if ((n10 = n9 & 2) != 0) {
            object = permanentMsgBean.deeplinkList;
        }
        object3 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            string2 = permanentMsgBean.desc;
        }
        String string6 = string2;
        n11 = n9 & 8;
        if (n11 != 0) {
            object2 = permanentMsgBean.imageList;
        }
        String string7 = object2;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            string3 = permanentMsgBean.messageId;
        }
        String string8 = string3;
        n11 = n9 & 0x20;
        if (n11 != 0) {
            string4 = permanentMsgBean.style;
        }
        String string9 = string4;
        n11 = n9 & 0x40;
        if (n11 != 0) {
            string5 = permanentMsgBean.title;
        }
        String string10 = string5;
        object = permanentMsgBean;
        object2 = object3;
        string3 = string6;
        string4 = string7;
        string5 = string8;
        object3 = string10;
        return permanentMsgBean.copy(n8, (String)object2, string6, string7, string8, string9, string10);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.deeplinkList;
    }

    public final String component3() {
        return this.desc;
    }

    public final String component4() {
        return this.imageList;
    }

    public final String component5() {
        return this.messageId;
    }

    public final String component6() {
        return this.style;
    }

    public final String component7() {
        return this.title;
    }

    public final PermanentMsgBean copy(int n8, String string2, String string3, String string4, String string5, String string6, String string7) {
        PermanentMsgBean permanentMsgBean = new PermanentMsgBean(n8, string2, string3, string4, string5, string6, string7);
        return permanentMsgBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PermanentMsgBean;
        if (n8 == 0) {
            return false;
        }
        object = (PermanentMsgBean)object;
        n8 = this.id;
        int n9 = ((PermanentMsgBean)object).id;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.deeplinkList;
        String string3 = ((PermanentMsgBean)object).deeplinkList;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.desc;
        string3 = ((PermanentMsgBean)object).desc;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.imageList;
        string3 = ((PermanentMsgBean)object).imageList;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.messageId;
        string3 = ((PermanentMsgBean)object).messageId;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.style;
        string3 = ((PermanentMsgBean)object).style;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.title;
        object = ((PermanentMsgBean)object).title;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getDeeplinkList() {
        return this.deeplinkList;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getId() {
        return this.id;
    }

    public final String getImageList() {
        return this.imageList;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9 = this.id * 31;
        String string2 = this.deeplinkList;
        int n10 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.desc;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.imageList;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.messageId;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.style;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.title;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n9 + n10;
    }

    public final void setDeeplinkList(String string2) {
        this.deeplinkList = string2;
    }

    public final void setDesc(String string2) {
        this.desc = string2;
    }

    public final void setId(int n8) {
        this.id = n8;
    }

    public final void setImageList(String string2) {
        this.imageList = string2;
    }

    public final void setMessageId(String string2) {
        this.messageId = string2;
    }

    public final void setStyle(String string2) {
        this.style = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        int n8 = this.id;
        String string2 = this.deeplinkList;
        String string3 = this.desc;
        String string4 = this.imageList;
        String string5 = this.messageId;
        String string6 = this.style;
        String string7 = this.title;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PermanentMsgBean(id=");
        stringBuilder.append(n8);
        stringBuilder.append(", deeplinkList=");
        stringBuilder.append(string2);
        stringBuilder.append(", desc=");
        stringBuilder.append(string3);
        stringBuilder.append(", imageList=");
        stringBuilder.append(string4);
        stringBuilder.append(", messageId=");
        stringBuilder.append(string5);
        stringBuilder.append(", style=");
        stringBuilder.append(string6);
        stringBuilder.append(", title=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.id;
        parcel.writeInt(n8);
        String string2 = this.deeplinkList;
        parcel.writeString(string2);
        string2 = this.desc;
        parcel.writeString(string2);
        string2 = this.imageList;
        parcel.writeString(string2);
        string2 = this.messageId;
        parcel.writeString(string2);
        string2 = this.style;
        parcel.writeString(string2);
        string2 = this.title;
        parcel.writeString(string2);
    }
}

