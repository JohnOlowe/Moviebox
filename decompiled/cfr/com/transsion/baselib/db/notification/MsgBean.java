/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.baselib.db.notification.MsgBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MsgBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private boolean builtIn;
    private String deeplink;
    private String desc;
    private boolean forceShow;
    private boolean hasScreenOn;
    private int id;
    private String imageList;
    private boolean isFloat;
    private boolean isPermanent;
    private boolean isRefresh;
    private String messageId;
    private int msgStatus;
    private int permanentMsgPosition;
    private int permanentMsgSize;
    private int permanentMsgStatus;
    private Long receiveTime;
    private Long showTime;
    private String source;
    private String style;
    private String title;
    private int triggerSource;
    private String type;

    static {
        MsgBean$a msgBean$a = new MsgBean$a();
        CREATOR = msgBean$a;
    }

    public MsgBean() {
        this(0, null, null, null, null, null, null, null, null, null, 0, null, false, false, false, 0, (char)-1, null);
    }

    public MsgBean(int n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Long l8, int n9, Long l9, boolean bl, boolean bl2, boolean bl3, int n10) {
        int n11 = n8;
        this.id = n8;
        this.deeplink = string2;
        this.desc = string3;
        this.imageList = string4;
        this.messageId = string5;
        this.source = string6;
        this.style = string7;
        this.title = string8;
        this.type = string9;
        this.receiveTime = l8;
        n11 = n9;
        this.msgStatus = n9;
        this.showTime = l9;
        n11 = bl ? 1 : 0;
        this.forceShow = bl;
        n11 = bl2 ? 1 : 0;
        this.hasScreenOn = bl2;
        n11 = bl3 ? 1 : 0;
        this.builtIn = bl3;
        n11 = n10;
        this.permanentMsgStatus = n10;
        this.permanentMsgPosition = n11 = 1;
        this.permanentMsgSize = n11;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ MsgBean(int n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Long object, int n9, Long l8, boolean bl, boolean bl2, boolean bl3, int n10, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        void var44_54;
        void var41_45;
        void var43_50;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        int n12;
        int n13 = n12;
        int n14 = n12 & 1;
        n14 = n14 != 0 ? 0 : n8;
        int n15 = n13 & 2;
        String string17 = null;
        if (n15 != 0) {
            n15 = 0;
            string16 = null;
        } else {
            string16 = string2;
        }
        int n16 = n13 & 4;
        if (n16 != 0) {
            n16 = 0;
            string15 = null;
        } else {
            string15 = string3;
        }
        int n17 = n13 & 8;
        if (n17 != 0) {
            n17 = 0;
            string14 = null;
        } else {
            string14 = string4;
        }
        int n18 = n13 & 0x10;
        if (n18 != 0) {
            n18 = 0;
            string13 = null;
        } else {
            string13 = string5;
        }
        int n19 = n13 & 0x20;
        if (n19 != 0) {
            n19 = 0;
            string12 = null;
        } else {
            string12 = string6;
        }
        int n20 = n13 & 0x40;
        if (n20 != 0) {
            n20 = 0;
            string11 = null;
        } else {
            string11 = string7;
        }
        int n21 = n13 & 0x80;
        if (n21 != 0) {
            n21 = 0;
            string10 = null;
        } else {
            string10 = string8;
        }
        int n22 = n13 & 0x100;
        if (n22 == 0) {
            string17 = string9;
        }
        n22 = n13 & 0x200;
        long l9 = 0L;
        Object object2 = n22 != 0 ? Long.valueOf(l9) : object;
        int n23 = n13 & 0x400;
        n23 = n23 != 0 ? 0 : n9;
        int n24 = n13 & 0x800;
        Long l10 = n24 != 0 ? Long.valueOf(l9) : l8;
        int n25 = n13 & 0x1000;
        if (n25 != 0) {
            boolean bl4 = false;
        } else {
            boolean bl5 = bl;
        }
        int n26 = n13 & 0x2000;
        if (n26 != 0) {
            boolean bl6 = false;
        } else {
            boolean bl7 = bl2;
        }
        int n27 = n13 & 0x4000;
        if (n27 != 0) {
            boolean bl8 = false;
        } else {
            boolean bl9 = bl3;
        }
        int n28 = 32768;
        n13 = (n13 &= n28) != 0 ? 0 : n10;
        string3 = string16;
        string4 = string15;
        string5 = string14;
        string6 = string13;
        string7 = string12;
        string8 = string11;
        string9 = string10;
        object = string17;
        bl2 = var43_50;
        bl3 = var41_45;
        void var16_17 = var44_54;
        n12 = n13;
        this(n14, string16, string15, string14, string13, string12, string11, string10, string17, (Long)object2, n23, l10, (boolean)var43_50, (boolean)var41_45, (boolean)var44_54, n13);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ MsgBean copy$default(MsgBean msgBean, int n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Long l8, int n9, Long l9, boolean bl, boolean bl2, boolean bl3, int n10, int n11, Object object) {
        void var44_54;
        void var43_46;
        void var44_50;
        MsgBean msgBean2 = msgBean;
        int n12 = n11;
        int n13 = n11 & 1;
        n13 = n13 != 0 ? msgBean.id : n8;
        int n14 = n12 & 2;
        String string10 = n14 != 0 ? msgBean2.deeplink : string2;
        int n15 = n12 & 4;
        String string11 = n15 != 0 ? msgBean2.desc : string3;
        int n16 = n12 & 8;
        String string12 = n16 != 0 ? msgBean2.imageList : string4;
        int n17 = n12 & 0x10;
        String string13 = n17 != 0 ? msgBean2.messageId : string5;
        int n18 = n12 & 0x20;
        String string14 = n18 != 0 ? msgBean2.source : string6;
        int n19 = n12 & 0x40;
        String string15 = n19 != 0 ? msgBean2.style : string7;
        int n20 = n12 & 0x80;
        String string16 = n20 != 0 ? msgBean2.title : string8;
        int n21 = n12 & 0x100;
        String string17 = n21 != 0 ? msgBean2.type : string9;
        int n22 = n12 & 0x200;
        Long l10 = n22 != 0 ? msgBean2.receiveTime : l8;
        int n23 = n12 & 0x400;
        n23 = n23 != 0 ? msgBean2.msgStatus : n9;
        int n24 = n12 & 0x800;
        Long l11 = n24 != 0 ? msgBean2.showTime : l9;
        int bl4 = n12 & 0x1000;
        if (bl4 != 0) {
            boolean bl5 = msgBean2.forceShow;
        } else {
            boolean bl6 = bl;
        }
        int n25 = n12 & 0x2000;
        if (n25 != 0) {
            boolean bl7 = msgBean2.hasScreenOn;
        } else {
            boolean bl8 = bl2;
        }
        bl2 = var44_50;
        int n26 = n12 & 0x4000;
        if (n26 != 0) {
            boolean bl9 = msgBean2.builtIn;
        } else {
            boolean bl10 = bl3;
        }
        int n27 = 32768;
        n12 = (n12 &= n27) != 0 ? msgBean2.permanentMsgStatus : n10;
        n8 = n13;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        string6 = string14;
        string7 = string15;
        string8 = string16;
        string9 = string17;
        l8 = l10;
        n9 = n23;
        l9 = l11;
        bl = var43_46;
        bl3 = var44_54;
        n10 = n12;
        return msgBean.copy(n13, string10, string11, string12, string13, string14, string15, string16, string17, l10, n23, l11, (boolean)var43_46, bl2, (boolean)var44_54, n12);
    }

    public static /* synthetic */ void getPermanentMsgPosition$annotations() {
    }

    public static /* synthetic */ void getPermanentMsgSize$annotations() {
    }

    public static /* synthetic */ void getTriggerSource$annotations() {
    }

    public static /* synthetic */ void isFloat$annotations() {
    }

    public static /* synthetic */ void isPermanent$annotations() {
    }

    public static /* synthetic */ void isRefresh$annotations() {
    }

    public final int component1() {
        return this.id;
    }

    public final Long component10() {
        return this.receiveTime;
    }

    public final int component11() {
        return this.msgStatus;
    }

    public final Long component12() {
        return this.showTime;
    }

    public final boolean component13() {
        return this.forceShow;
    }

    public final boolean component14() {
        return this.hasScreenOn;
    }

    public final boolean component15() {
        return this.builtIn;
    }

    public final int component16() {
        return this.permanentMsgStatus;
    }

    public final String component2() {
        return this.deeplink;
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
        return this.source;
    }

    public final String component7() {
        return this.style;
    }

    public final String component8() {
        return this.title;
    }

    public final String component9() {
        return this.type;
    }

    public final MsgBean copy(int n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Long l8, int n9, Long l9, boolean bl, boolean bl2, boolean bl3, int n10) {
        MsgBean msgBean = new MsgBean(n8, string2, string3, string4, string5, string6, string7, string8, string9, l8, n9, l9, bl, bl2, bl3, n10);
        return msgBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MsgBean;
        if (n8 == 0) {
            return false;
        }
        object = (MsgBean)object;
        n8 = this.id;
        int n9 = ((MsgBean)object).id;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.deeplink;
        Object object3 = ((MsgBean)object).deeplink;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.desc;
        object3 = ((MsgBean)object).desc;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.imageList;
        object3 = ((MsgBean)object).imageList;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.messageId;
        object3 = ((MsgBean)object).messageId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.source;
        object3 = ((MsgBean)object).source;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.style;
        object3 = ((MsgBean)object).style;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((MsgBean)object).title;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.type;
        object3 = ((MsgBean)object).type;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.receiveTime;
        object3 = ((MsgBean)object).receiveTime;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.msgStatus;
        n9 = ((MsgBean)object).msgStatus;
        if (n8 != n9) {
            return false;
        }
        object2 = this.showTime;
        object3 = ((MsgBean)object).showTime;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.forceShow ? 1 : 0;
        n9 = ((MsgBean)object).forceShow ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.hasScreenOn ? 1 : 0;
        n9 = ((MsgBean)object).hasScreenOn ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.builtIn ? 1 : 0;
        n9 = ((MsgBean)object).builtIn ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.permanentMsgStatus;
        int n10 = ((MsgBean)object).permanentMsgStatus;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final boolean getForceShow() {
        return this.forceShow;
    }

    public final boolean getHasScreenOn() {
        return this.hasScreenOn;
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

    public final int getMsgStatus() {
        return this.msgStatus;
    }

    public final int getPermanentMsgPosition() {
        return this.permanentMsgPosition;
    }

    public final int getPermanentMsgSize() {
        return this.permanentMsgSize;
    }

    public final int getPermanentMsgStatus() {
        return this.permanentMsgStatus;
    }

    public final Long getReceiveTime() {
        return this.receiveTime;
    }

    public final Long getShowTime() {
        return this.showTime;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTriggerSource() {
        return this.triggerSource;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9 = this.id * 31;
        Object object = this.deeplink;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.desc;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.imageList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.messageId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.source;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.style;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        object = this.type;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.receiveTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.msgStatus;
        n9 = (n9 + n8) * 31;
        object = this.showTime;
        if (object != null) {
            n10 = object.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = e.a(this.forceShow);
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.hasScreenOn);
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.builtIn);
        n9 = (n9 + n8) * 31;
        n8 = this.permanentMsgStatus;
        return n9 + n8;
    }

    public final boolean isFloat() {
        return this.isFloat;
    }

    public final boolean isPermanent() {
        return this.isPermanent;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setBuiltIn(boolean bl) {
        this.builtIn = bl;
    }

    public final void setDeeplink(String string2) {
        this.deeplink = string2;
    }

    public final void setDesc(String string2) {
        this.desc = string2;
    }

    public final void setFloat(boolean bl) {
        this.isFloat = bl;
    }

    public final void setForceShow(boolean bl) {
        this.forceShow = bl;
    }

    public final void setHasScreenOn(boolean bl) {
        this.hasScreenOn = bl;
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

    public final void setMsgStatus(int n8) {
        this.msgStatus = n8;
    }

    public final void setPermanent(boolean bl) {
        this.isPermanent = bl;
    }

    public final void setPermanentMsgPosition(int n8) {
        this.permanentMsgPosition = n8;
    }

    public final void setPermanentMsgSize(int n8) {
        this.permanentMsgSize = n8;
    }

    public final void setPermanentMsgStatus(int n8) {
        this.permanentMsgStatus = n8;
    }

    public final void setReceiveTime(Long l8) {
        this.receiveTime = l8;
    }

    public final void setRefresh(boolean bl) {
        this.isRefresh = bl;
    }

    public final void setShowTime(Long l8) {
        this.showTime = l8;
    }

    public final void setSource(String string2) {
        this.source = string2;
    }

    public final void setStyle(String string2) {
        this.style = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setTriggerSource(int n8) {
        this.triggerSource = n8;
    }

    public final void setType(String string2) {
        this.type = string2;
    }

    public String toString() {
        Object object = this;
        int n8 = this.id;
        String string2 = this.deeplink;
        String string3 = this.desc;
        String string4 = this.imageList;
        String string5 = this.messageId;
        String string6 = this.source;
        String string7 = this.style;
        String string8 = this.title;
        String string9 = this.type;
        Long l8 = this.receiveTime;
        int n9 = this.msgStatus;
        Long l9 = this.showTime;
        boolean bl = this.forceShow;
        boolean bl2 = this.hasScreenOn;
        boolean bl3 = this.builtIn;
        int n10 = this.permanentMsgStatus;
        object = new StringBuilder();
        ((StringBuilder)object).append("MsgBean(id=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", deeplink=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", desc=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", imageList=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", messageId=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", source=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", style=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", title=");
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", type=");
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", receiveTime=");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", msgStatus=");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", showTime=");
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(", forceShow=");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", hasScreenOn=");
        ((StringBuilder)object).append(bl2);
        ((StringBuilder)object).append(", builtIn=");
        n8 = bl3 ? 1 : 0;
        ((StringBuilder)object).append(bl3);
        ((StringBuilder)object).append(", permanentMsgStatus=");
        n8 = n10;
        ((StringBuilder)object).append(n10);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.id;
        parcel.writeInt(n8);
        Object object = this.deeplink;
        parcel.writeString((String)object);
        object = this.desc;
        parcel.writeString((String)object);
        object = this.imageList;
        parcel.writeString((String)object);
        object = this.messageId;
        parcel.writeString((String)object);
        object = this.source;
        parcel.writeString((String)object);
        object = this.style;
        parcel.writeString((String)object);
        object = this.title;
        parcel.writeString((String)object);
        object = this.type;
        parcel.writeString((String)object);
        object = this.receiveTime;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            long l8 = (Long)object;
            parcel.writeLong(l8);
        }
        n8 = this.msgStatus;
        parcel.writeInt(n8);
        object = this.showTime;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            long l9 = (Long)object;
            parcel.writeLong(l9);
        }
        n8 = this.forceShow ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.hasScreenOn ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.builtIn ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.permanentMsgStatus;
        parcel.writeInt(n8);
    }
}

