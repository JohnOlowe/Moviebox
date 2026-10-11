/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.mpush.api.LocalPushMessage$Companion;
import com.transsion.mpush.api.LocalPushMessage$Creator;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

public final class LocalPushMessage
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final LocalPushMessage$Companion Companion;
    public static final String NATIVE_LOCAL = "3";
    public static final String NATIVE_STANDARD = "3";
    public static final int STATUS_CLICKED = 2;
    public static final int STATUS_SHOWN = 1;
    public static final int STATUS_UNSHOW = 0;
    public static final String STYLE_HOR_TYPE = "101";
    public static final String STYLE_VERTICAL_TYPE = "102";
    private boolean builtIn;
    private String deeplink;
    private String desc;
    private String extraMap;
    private boolean forceShow;
    private boolean hasScreenOn;
    private int id;
    private String imageList;
    private boolean isRefresh;
    private String messageId;
    private int msgStatus;
    private int permanentMsgStatus;
    private String pushTime;
    private long receiveTime;
    private long showTime;
    private String source;
    private String style;
    private String title;
    private int triggerSource;
    private String type;

    static {
        Object object = new LocalPushMessage$Companion(null);
        Companion = object;
        CREATOR = object = new LocalPushMessage$Creator();
    }

    public LocalPushMessage() {
        this(0, null, null, null, null, null, null, null, null, null, 0L, 0, 0L, false, false, null, false, 0, 262143, null);
    }

    public LocalPushMessage(int n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, long l8, int n9, long l9, boolean bl, boolean bl2, String string11, boolean bl3, int n10) {
        this.id = n8;
        this.messageId = string2;
        this.title = string3;
        this.desc = string4;
        this.deeplink = string5;
        this.imageList = string6;
        this.pushTime = string7;
        this.source = string8;
        this.style = string9;
        this.type = string10;
        this.receiveTime = l8;
        this.msgStatus = n9;
        this.showTime = l9;
        this.forceShow = bl;
        this.hasScreenOn = bl2;
        this.extraMap = string11;
        this.builtIn = bl3;
        this.permanentMsgStatus = n10;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ LocalPushMessage(int n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, long l8, int n9, long l9, boolean bl, boolean bl2, String string11, boolean bl3, int n10, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        void var49_53;
        void var52_59;
        void var48_49;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        String string17;
        String string18;
        String string19;
        String string20;
        String string21;
        int n12;
        int n13 = n12;
        int n14 = n12 & 1;
        n14 = n14 != 0 ? 0 : n8;
        int n15 = n13 & 2;
        if (n15 != 0) {
            n15 = 0;
            string21 = null;
        } else {
            string21 = string2;
        }
        int n16 = n13 & 4;
        if (n16 != 0) {
            n16 = 0;
            string20 = null;
        } else {
            string20 = string3;
        }
        int n17 = n13 & 8;
        if (n17 != 0) {
            n17 = 0;
            string19 = null;
        } else {
            string19 = string4;
        }
        int n18 = n13 & 0x10;
        if (n18 != 0) {
            n18 = 0;
            string18 = null;
        } else {
            string18 = string5;
        }
        int n19 = n13 & 0x20;
        if (n19 != 0) {
            n19 = 0;
            string17 = null;
        } else {
            string17 = string6;
        }
        int n20 = n13 & 0x40;
        if (n20 != 0) {
            n20 = 0;
            string16 = null;
        } else {
            string16 = string7;
        }
        int n21 = n13 & 0x80;
        if (n21 != 0) {
            n21 = 0;
            string15 = null;
        } else {
            string15 = string8;
        }
        int n22 = n13 & 0x100;
        if (n22 != 0) {
            n22 = 0;
            string14 = null;
        } else {
            string14 = string9;
        }
        int n23 = n13 & 0x200;
        if (n23 != 0) {
            n23 = 0;
            string13 = null;
        } else {
            string13 = string10;
        }
        int n24 = n13 & 0x400;
        long l10 = 0L;
        long l11 = n24 != 0 ? l10 : l8;
        n24 = n13 & 0x800;
        n24 = n24 != 0 ? 0 : n9;
        int n25 = n13 & 0x1000;
        if (n25 == 0) {
            l10 = l9;
        }
        int n26 = n13 & 0x2000;
        if (n26 != 0) {
            boolean bl4 = false;
        } else {
            boolean bl5 = bl;
        }
        int n27 = n13 & 0x4000;
        if (n27 != 0) {
            boolean bl6 = false;
        } else {
            boolean bl7 = bl2;
        }
        int n28 = n13 & 0x8000;
        if (n28 != 0) {
            n28 = 0;
            string12 = null;
        } else {
            string12 = string11;
        }
        int n29 = n13 & 0x10000;
        if (n29 != 0) {
            boolean bl8 = false;
        } else {
            boolean bl9 = bl3;
        }
        int n30 = 131072;
        n13 = (n13 &= n30) != 0 ? 0 : n10;
        string3 = string21;
        string4 = string20;
        string5 = string19;
        string6 = string18;
        string7 = string17;
        string8 = string16;
        string9 = string15;
        string10 = string14;
        bl2 = var48_49;
        void var20_19 = var52_59;
        n12 = n13;
        this(n14, string21, string20, string19, string18, string17, string16, string15, string14, string13, l11, n24, l10, (boolean)var48_49, (boolean)var49_53, string12, (boolean)var52_59, n13);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ LocalPushMessage copy$default(LocalPushMessage localPushMessage, int n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, long l8, int bl, long l9, boolean bl2, boolean bl3, String string11, boolean bl4, int n9, int n10, Object object) {
        void var48_59;
        void var47_51;
        void var48_56;
        void var47_47;
        LocalPushMessage localPushMessage2 = localPushMessage;
        int n11 = n10;
        int n12 = n10 & 1;
        n12 = n12 != 0 ? localPushMessage.id : n8;
        int n13 = n11 & 2;
        String string12 = n13 != 0 ? localPushMessage2.messageId : string2;
        int n14 = n11 & 4;
        String string13 = n14 != 0 ? localPushMessage2.title : string3;
        int n15 = n11 & 8;
        String string14 = n15 != 0 ? localPushMessage2.desc : string4;
        int n16 = n11 & 0x10;
        String string15 = n16 != 0 ? localPushMessage2.deeplink : string5;
        int n17 = n11 & 0x20;
        String string16 = n17 != 0 ? localPushMessage2.imageList : string6;
        int n18 = n11 & 0x40;
        String string17 = n18 != 0 ? localPushMessage2.pushTime : string7;
        int n19 = n11 & 0x80;
        String string18 = n19 != 0 ? localPushMessage2.source : string8;
        int n20 = n11 & 0x100;
        String string19 = n20 != 0 ? localPushMessage2.style : string9;
        int n21 = n11 & 0x200;
        String string20 = n21 != 0 ? localPushMessage2.type : string10;
        int n22 = n11 & 0x400;
        long l10 = n22 != 0 ? localPushMessage2.receiveTime : l8;
        int bl5 = n11 & 0x800;
        if (bl5 != 0) {
            int n23 = localPushMessage2.msgStatus;
        } else {
            boolean bl6 = bl;
        }
        int n24 = n11 & 0x1000;
        bl = var47_47;
        long l11 = n24 != 0 ? localPushMessage2.showTime : l9;
        l9 = l11;
        int n25 = n11 & 0x2000;
        if (n25 != 0) {
            boolean bl7 = localPushMessage2.forceShow;
        } else {
            boolean bl8 = bl2;
        }
        int n26 = n11 & 0x4000;
        if (n26 != 0) {
            boolean bl9 = localPushMessage2.hasScreenOn;
        } else {
            boolean bl10 = bl3;
        }
        int n27 = n11 & 0x8000;
        bl3 = var48_56;
        String string21 = n27 != 0 ? localPushMessage2.extraMap : string11;
        n27 = n11 & 0x10000;
        string11 = string21;
        if (n27 != 0) {
            boolean bl11 = localPushMessage2.builtIn;
        } else {
            boolean bl12 = bl4;
        }
        n27 = 131072;
        n11 = (n11 &= n27) != 0 ? localPushMessage2.permanentMsgStatus : n9;
        n8 = n12;
        string2 = string12;
        string3 = string13;
        string4 = string14;
        string5 = string15;
        string6 = string16;
        string7 = string17;
        string8 = string18;
        string9 = string19;
        string10 = string20;
        l8 = l10;
        bl2 = var47_51;
        bl4 = var48_59;
        n9 = n11;
        return localPushMessage.copy(n12, string12, string13, string14, string15, string16, string17, string18, string19, string20, l10, bl ? 1 : 0, l9, (boolean)var47_51, bl3, string11, (boolean)var48_59, n11);
    }

    public static /* synthetic */ void getTriggerSource$annotations() {
    }

    public static /* synthetic */ void isRefresh$annotations() {
    }

    public final int component1() {
        return this.id;
    }

    public final String component10() {
        return this.type;
    }

    public final long component11() {
        return this.receiveTime;
    }

    public final int component12() {
        return this.msgStatus;
    }

    public final long component13() {
        return this.showTime;
    }

    public final boolean component14() {
        return this.forceShow;
    }

    public final boolean component15() {
        return this.hasScreenOn;
    }

    public final String component16() {
        return this.extraMap;
    }

    public final boolean component17() {
        return this.builtIn;
    }

    public final int component18() {
        return this.permanentMsgStatus;
    }

    public final String component2() {
        return this.messageId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.desc;
    }

    public final String component5() {
        return this.deeplink;
    }

    public final String component6() {
        return this.imageList;
    }

    public final String component7() {
        return this.pushTime;
    }

    public final String component8() {
        return this.source;
    }

    public final String component9() {
        return this.style;
    }

    public final LocalPushMessage copy(int n8, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, long l8, int n9, long l9, boolean bl, boolean bl2, String string11, boolean bl3, int n10) {
        LocalPushMessage localPushMessage = new LocalPushMessage(n8, string2, string3, string4, string5, string6, string7, string8, string9, string10, l8, n9, l9, bl, bl2, string11, bl3, n10);
        return localPushMessage;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof LocalPushMessage;
        if (n8 == 0) {
            return false;
        }
        object = (LocalPushMessage)object;
        n8 = this.id;
        int n9 = ((LocalPushMessage)object).id;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.messageId;
        String string3 = ((LocalPushMessage)object).messageId;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.title;
        string3 = ((LocalPushMessage)object).title;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.desc;
        string3 = ((LocalPushMessage)object).desc;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.deeplink;
        string3 = ((LocalPushMessage)object).deeplink;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.imageList;
        string3 = ((LocalPushMessage)object).imageList;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.pushTime;
        string3 = ((LocalPushMessage)object).pushTime;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.source;
        string3 = ((LocalPushMessage)object).source;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.style;
        string3 = ((LocalPushMessage)object).style;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.type;
        string3 = ((LocalPushMessage)object).type;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        long l8 = this.receiveTime;
        long l9 = ((LocalPushMessage)object).receiveTime;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        n8 = this.msgStatus;
        n9 = ((LocalPushMessage)object).msgStatus;
        if (n8 != n9) {
            return false;
        }
        l8 = this.showTime;
        l9 = ((LocalPushMessage)object).showTime;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        n8 = this.forceShow ? 1 : 0;
        n9 = ((LocalPushMessage)object).forceShow ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.hasScreenOn ? 1 : 0;
        n9 = ((LocalPushMessage)object).hasScreenOn ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        string2 = this.extraMap;
        string3 = ((LocalPushMessage)object).extraMap;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.builtIn ? 1 : 0;
        n9 = ((LocalPushMessage)object).builtIn ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.permanentMsgStatus;
        int n10 = ((LocalPushMessage)object).permanentMsgStatus;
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

    public final String getExtraMap() {
        return this.extraMap;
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

    public final List getImageArray() {
        int n8;
        String string2;
        int n9;
        Object object = this.imageList;
        Object object2 = null;
        if (object != null) {
            object = ((Object)StringsKt.n1((CharSequence)object)).toString();
        } else {
            n9 = 0;
            object = null;
        }
        if (object == null) {
            object = "";
        }
        String string3 = object;
        n9 = object.length();
        if (n9 == 0) {
            return CollectionsKt.l();
        }
        object = new Object(",(?=\\s*https?://)");
        int n10 = 0;
        Object object3 = null;
        object = ((Regex)object).split(string3, 0);
        int n11 = 10;
        int n12 = CollectionsKt.v((Iterable)object, n11);
        Object object4 = new ArrayList(n12);
        object = object.iterator();
        while ((n12 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            string2 = ((Object)StringsKt.n1((String)object.next())).toString();
            object4.add(string2);
        }
        object = new Object();
        object4 = object4.iterator();
        while ((n12 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
            String string4 = string2 = object4.next();
            string4 = string2;
            n8 = string4.length();
            if (n8 <= 0) continue;
            object.add(string2);
        }
        int n13 = object.size();
        if (n13 <= (n12 = 1) && (n8 = (int)(StringsKt.c0(string3, (CharSequence)(object4 = ","), false, n12 = 2, null) ? 1 : 0)) != 0) {
            object = "http://";
            n9 = StringsKt.W(string3, (String)object, false, n12, null) ? 1 : 0;
            if (n9 == 0 && (n9 = (int)(StringsKt.W(string3, (String)(object = "https://"), false, n12, null) ? 1 : 0)) == 0) {
                object3 = new String[]{object4};
                n8 = 6;
                n13 = 0;
                object4 = null;
                n12 = 0;
                string2 = null;
                object = StringsKt.S0(string3, (String[])object3, false, 0, n8, null);
                int n14 = CollectionsKt.v((Iterable)object, n11);
                object2 = new ArrayList(n14);
                object = object.iterator();
                while ((n14 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    string3 = ((Object)StringsKt.n1((String)object.next())).toString();
                    object2.add(string3);
                }
                object = new Object();
                object2 = object2.iterator();
                while ((n14 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                    string3 = object2.next();
                    object3 = string3;
                    object3 = string3;
                    n10 = object3.length();
                    if (n10 <= 0) continue;
                    object.add(string3);
                }
                return object;
            }
            object = CollectionsKt.e(string3);
        }
        return object;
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

    public final int getPermanentMsgStatus() {
        return this.permanentMsgStatus;
    }

    public final String getPushTime() {
        return this.pushTime;
    }

    public final long getReceiveTime() {
        return this.receiveTime;
    }

    public final long getShowTime() {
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
        String string2 = this.messageId;
        int n10 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.title;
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
        string2 = this.deeplink;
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
        string2 = this.pushTime;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.source;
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
        string2 = this.type;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = s.a(this.receiveTime);
        n9 = (n9 + n8) * 31;
        n8 = this.msgStatus;
        n9 = (n9 + n8) * 31;
        long l8 = this.showTime;
        n8 = s.a(l8);
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.forceShow);
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.hasScreenOn);
        n9 = (n9 + n8) * 31;
        string2 = this.extraMap;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = e.a(this.builtIn);
        n9 = (n9 + n8) * 31;
        n8 = this.permanentMsgStatus;
        return n9 + n8;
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

    public final void setExtraMap(String string2) {
        this.extraMap = string2;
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

    public final void setPermanentMsgStatus(int n8) {
        this.permanentMsgStatus = n8;
    }

    public final void setPushTime(String string2) {
        this.pushTime = string2;
    }

    public final void setReceiveTime(long l8) {
        this.receiveTime = l8;
    }

    public final void setRefresh(boolean bl) {
        this.isRefresh = bl;
    }

    public final void setShowTime(long l8) {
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
        String string2 = this.messageId;
        String string3 = this.title;
        String string4 = this.desc;
        String string5 = this.deeplink;
        String string6 = this.imageList;
        String string7 = this.pushTime;
        String string8 = this.source;
        String string9 = this.style;
        String string10 = this.type;
        long l8 = this.receiveTime;
        int n9 = this.msgStatus;
        long l9 = this.showTime;
        boolean bl = this.forceShow;
        boolean bl2 = this.hasScreenOn;
        String string11 = this.extraMap;
        boolean bl3 = this.builtIn;
        int n10 = this.permanentMsgStatus;
        object = new StringBuilder();
        ((StringBuilder)object).append("LocalPushMessage(id=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", messageId=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", title=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", desc=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", deeplink=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", imageList=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", pushTime=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", source=");
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", style=");
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", type=");
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", receiveTime=");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", msgStatus=");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", showTime=");
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(", forceShow=");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", hasScreenOn=");
        n8 = bl2 ? 1 : 0;
        ((StringBuilder)object).append(bl2);
        ((StringBuilder)object).append(", extraMap=");
        ((StringBuilder)object).append(string11);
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
        String string2 = this.messageId;
        parcel.writeString(string2);
        string2 = this.title;
        parcel.writeString(string2);
        string2 = this.desc;
        parcel.writeString(string2);
        string2 = this.deeplink;
        parcel.writeString(string2);
        string2 = this.imageList;
        parcel.writeString(string2);
        string2 = this.pushTime;
        parcel.writeString(string2);
        string2 = this.source;
        parcel.writeString(string2);
        string2 = this.style;
        parcel.writeString(string2);
        string2 = this.type;
        parcel.writeString(string2);
        long l8 = this.receiveTime;
        parcel.writeLong(l8);
        n8 = this.msgStatus;
        parcel.writeInt(n8);
        l8 = this.showTime;
        parcel.writeLong(l8);
        n8 = this.forceShow ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.hasScreenOn ? 1 : 0;
        parcel.writeInt(n8);
        string2 = this.extraMap;
        parcel.writeString(string2);
        n8 = this.builtIn ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.permanentMsgStatus;
        parcel.writeInt(n8);
    }
}

