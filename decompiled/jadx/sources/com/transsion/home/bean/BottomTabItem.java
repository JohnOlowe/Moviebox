package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import com.transsion.home.p000enum.BottomTabType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0006\u0010E\u001a\u00020\nJ\b\u0010F\u001a\u0004\u0018\u00010\u0003J\b\u0010G\u001a\u0004\u0018\u00010\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010L\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J\t\u0010M\u001a\u00020\nHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00103J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J°\u0001\u0010V\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010WJ\u0006\u0010X\u001a\u00020\u0010J\u0013\u0010Y\u001a\u00020\n2\b\u0010Z\u001a\u0004\u0018\u00010[HÖ\u0003J\t\u0010\\\u001a\u00020\u0010HÖ\u0001J\t\u0010]\u001a\u00020\u0003HÖ\u0001J\u0016\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020\u0010R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR$\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u0010\u001dR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001b\"\u0004\b>\u0010\u001dR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001b\"\u0004\bD\u0010\u001dR\u0011\u0010H\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bH\u0010'¨\u0006c"}, d2 = {"Lcom/transsion/home/bean/BottomTabItem;", "Landroid/os/Parcelable;", "btTabType", "", "name", "btTabCode", "subTabs", "", "Lcom/transsion/home/bean/HomeTabItem;", "statusWhite", "", "icon", "Lcom/transsion/home/bean/Icon;", "text", "Lcom/transsion/home/bean/Text;", "operateTabId", "", "url", "badge", "Lcom/transsion/home/bean/Badge;", "displayType", "gradeFilter", "Lcom/transsion/home/bean/GradeBean;", "defaultSubTabCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/transsion/home/bean/Icon;Lcom/transsion/home/bean/Text;Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/home/bean/Badge;Ljava/lang/String;Lcom/transsion/home/bean/GradeBean;Ljava/lang/String;)V", "getBtTabType", "()Ljava/lang/String;", "setBtTabType", "(Ljava/lang/String;)V", "getName", "setName", "getBtTabCode", "setBtTabCode", "getSubTabs", "()Ljava/util/List;", "setSubTabs", "(Ljava/util/List;)V", "getStatusWhite", "()Z", "setStatusWhite", "(Z)V", "getIcon", "()Lcom/transsion/home/bean/Icon;", "setIcon", "(Lcom/transsion/home/bean/Icon;)V", "getText", "()Lcom/transsion/home/bean/Text;", "setText", "(Lcom/transsion/home/bean/Text;)V", "getOperateTabId", "()Ljava/lang/Integer;", "setOperateTabId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getUrl", "setUrl", "getBadge", "()Lcom/transsion/home/bean/Badge;", "setBadge", "(Lcom/transsion/home/bean/Badge;)V", "getDisplayType", "setDisplayType", "getGradeFilter", "()Lcom/transsion/home/bean/GradeBean;", "setGradeFilter", "(Lcom/transsion/home/bean/GradeBean;)V", "getDefaultSubTabCode", "setDefaultSubTabCode", "isLargeUiType", "getDefaultIcon", "getSelectIcon", "isOpenLandPage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/transsion/home/bean/Icon;Lcom/transsion/home/bean/Text;Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/home/bean/Badge;Ljava/lang/String;Lcom/transsion/home/bean/GradeBean;Ljava/lang/String;)Lcom/transsion/home/bean/BottomTabItem;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BottomTabItem implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BottomTabItem> CREATOR = new a();
    private Badge badge;
    private String btTabCode;
    private String btTabType;
    private String defaultSubTabCode;
    private String displayType;
    private GradeBean gradeFilter;
    private Icon icon;
    private String name;
    private Integer operateTabId;
    private boolean statusWhite;
    private List<HomeTabItem> subTabs;
    private Text text;
    private String url;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final BottomTabItem createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            boolean z10;
            Icon icon;
            Text text;
            Integer num;
            Badge badge;
            Object obj;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            GradeBean gradeBean = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    if (parcel.readInt() == 0) {
                        obj = null;
                    } else {
                        obj = HomeTabItem.CREATOR.createFromParcel(parcel2);
                    }
                    arrayList.add(obj);
                }
            }
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() == 0) {
                icon = null;
            } else {
                icon = Icon.CREATOR.createFromParcel(parcel2);
            }
            Icon icon2 = icon;
            if (parcel.readInt() == 0) {
                text = null;
            } else {
                text = Text.CREATOR.createFromParcel(parcel2);
            }
            Text text2 = text;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                badge = null;
            } else {
                badge = Badge.CREATOR.createFromParcel(parcel2);
            }
            Badge badge2 = badge;
            String readString5 = parcel.readString();
            if (parcel.readInt() != 0) {
                gradeBean = GradeBean.CREATOR.createFromParcel(parcel2);
            }
            return new BottomTabItem(readString, readString2, readString3, arrayList, z10, icon2, text2, num, readString4, badge2, readString5, gradeBean, parcel.readString());
        }

        /* renamed from: b */
        public final BottomTabItem[] newArray(int i11) {
            return new BottomTabItem[i11];
        }
    }

    public BottomTabItem(String str, String str2, String str3, List<HomeTabItem> list, boolean z10, Icon icon2, Text text2, Integer num, String str4, Badge badge2, String str5, GradeBean gradeBean, String str6) {
        this.btTabType = str;
        this.name = str2;
        this.btTabCode = str3;
        this.subTabs = list;
        this.statusWhite = z10;
        this.icon = icon2;
        this.text = text2;
        this.operateTabId = num;
        this.url = str4;
        this.badge = badge2;
        this.displayType = str5;
        this.gradeFilter = gradeBean;
        this.defaultSubTabCode = str6;
    }

    public static /* synthetic */ BottomTabItem copy$default(BottomTabItem bottomTabItem, String str, String str2, String str3, List list, boolean z10, Icon icon2, Text text2, Integer num, String str4, Badge badge2, String str5, GradeBean gradeBean, String str6, int i11, Object obj) {
        String str7;
        String str8;
        String str9;
        List list2;
        boolean z11;
        Icon icon3;
        Text text3;
        Integer num2;
        String str10;
        Badge badge3;
        String str11;
        GradeBean gradeBean2;
        String str12;
        BottomTabItem bottomTabItem2 = bottomTabItem;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str7 = bottomTabItem2.btTabType;
        } else {
            str7 = str;
        }
        if ((i12 & 2) != 0) {
            str8 = bottomTabItem2.name;
        } else {
            str8 = str2;
        }
        if ((i12 & 4) != 0) {
            str9 = bottomTabItem2.btTabCode;
        } else {
            str9 = str3;
        }
        if ((i12 & 8) != 0) {
            list2 = bottomTabItem2.subTabs;
        } else {
            list2 = list;
        }
        if ((i12 & 16) != 0) {
            z11 = bottomTabItem2.statusWhite;
        } else {
            z11 = z10;
        }
        if ((i12 & 32) != 0) {
            icon3 = bottomTabItem2.icon;
        } else {
            icon3 = icon2;
        }
        if ((i12 & 64) != 0) {
            text3 = bottomTabItem2.text;
        } else {
            text3 = text2;
        }
        if ((i12 & 128) != 0) {
            num2 = bottomTabItem2.operateTabId;
        } else {
            num2 = num;
        }
        if ((i12 & 256) != 0) {
            str10 = bottomTabItem2.url;
        } else {
            str10 = str4;
        }
        if ((i12 & 512) != 0) {
            badge3 = bottomTabItem2.badge;
        } else {
            badge3 = badge2;
        }
        if ((i12 & 1024) != 0) {
            str11 = bottomTabItem2.displayType;
        } else {
            str11 = str5;
        }
        if ((i12 & 2048) != 0) {
            gradeBean2 = bottomTabItem2.gradeFilter;
        } else {
            gradeBean2 = gradeBean;
        }
        if ((i12 & 4096) != 0) {
            str12 = bottomTabItem2.defaultSubTabCode;
        } else {
            str12 = str6;
        }
        return bottomTabItem.copy(str7, str8, str9, list2, z11, icon3, text3, num2, str10, badge3, str11, gradeBean2, str12);
    }

    public final String component1() {
        return this.btTabType;
    }

    public final Badge component10() {
        return this.badge;
    }

    public final String component11() {
        return this.displayType;
    }

    public final GradeBean component12() {
        return this.gradeFilter;
    }

    public final String component13() {
        return this.defaultSubTabCode;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.btTabCode;
    }

    public final List<HomeTabItem> component4() {
        return this.subTabs;
    }

    public final boolean component5() {
        return this.statusWhite;
    }

    public final Icon component6() {
        return this.icon;
    }

    public final Text component7() {
        return this.text;
    }

    public final Integer component8() {
        return this.operateTabId;
    }

    public final String component9() {
        return this.url;
    }

    public final BottomTabItem copy(String str, String str2, String str3, List<HomeTabItem> list, boolean z10, Icon icon2, Text text2, Integer num, String str4, Badge badge2, String str5, GradeBean gradeBean, String str6) {
        return new BottomTabItem(str, str2, str3, list, z10, icon2, text2, num, str4, badge2, str5, gradeBean, str6);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomTabItem)) {
            return false;
        }
        BottomTabItem bottomTabItem = (BottomTabItem) obj;
        if (Intrinsics.c(this.btTabType, bottomTabItem.btTabType) && Intrinsics.c(this.name, bottomTabItem.name) && Intrinsics.c(this.btTabCode, bottomTabItem.btTabCode) && Intrinsics.c(this.subTabs, bottomTabItem.subTabs) && this.statusWhite == bottomTabItem.statusWhite && Intrinsics.c(this.icon, bottomTabItem.icon) && Intrinsics.c(this.text, bottomTabItem.text) && Intrinsics.c(this.operateTabId, bottomTabItem.operateTabId) && Intrinsics.c(this.url, bottomTabItem.url) && Intrinsics.c(this.badge, bottomTabItem.badge) && Intrinsics.c(this.displayType, bottomTabItem.displayType) && Intrinsics.c(this.gradeFilter, bottomTabItem.gradeFilter) && Intrinsics.c(this.defaultSubTabCode, bottomTabItem.defaultSubTabCode)) {
            return true;
        }
        return false;
    }

    public final Badge getBadge() {
        return this.badge;
    }

    public final String getBtTabCode() {
        return this.btTabCode;
    }

    public final String getBtTabType() {
        return this.btTabType;
    }

    public final String getDefaultIcon() {
        if (isLargeUiType()) {
            Icon icon2 = this.icon;
            if (icon2 != null) {
                return icon2.getDefaultBigIcon();
            }
            return null;
        }
        Icon icon3 = this.icon;
        if (icon3 != null) {
            return icon3.getDefaultIcon();
        }
        return null;
    }

    public final String getDefaultSubTabCode() {
        return this.defaultSubTabCode;
    }

    public final String getDisplayType() {
        return this.displayType;
    }

    public final GradeBean getGradeFilter() {
        return this.gradeFilter;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getOperateTabId() {
        return this.operateTabId;
    }

    public final String getSelectIcon() {
        if (isLargeUiType()) {
            Icon icon2 = this.icon;
            if (icon2 != null) {
                return icon2.getSelectBigIcon();
            }
            return null;
        }
        Icon icon3 = this.icon;
        if (icon3 != null) {
            return icon3.getSelectIcon();
        }
        return null;
    }

    public final boolean getStatusWhite() {
        return this.statusWhite;
    }

    public final List<HomeTabItem> getSubTabs() {
        return this.subTabs;
    }

    public final Text getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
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
        String str = this.btTabType;
        int i22 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i23 = i11 * 31;
        String str2 = this.name;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i24 = (i23 + i12) * 31;
        String str3 = this.btTabCode;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i25 = (i24 + i13) * 31;
        List<HomeTabItem> list = this.subTabs;
        if (list == null) {
            i14 = 0;
        } else {
            i14 = list.hashCode();
        }
        int a11 = (((i25 + i14) * 31) + e.a(this.statusWhite)) * 31;
        Icon icon2 = this.icon;
        if (icon2 == null) {
            i15 = 0;
        } else {
            i15 = icon2.hashCode();
        }
        int i26 = (a11 + i15) * 31;
        Text text2 = this.text;
        if (text2 == null) {
            i16 = 0;
        } else {
            i16 = text2.hashCode();
        }
        int i27 = (i26 + i16) * 31;
        Integer num = this.operateTabId;
        if (num == null) {
            i17 = 0;
        } else {
            i17 = num.hashCode();
        }
        int i28 = (i27 + i17) * 31;
        String str4 = this.url;
        if (str4 == null) {
            i18 = 0;
        } else {
            i18 = str4.hashCode();
        }
        int i29 = (i28 + i18) * 31;
        Badge badge2 = this.badge;
        if (badge2 == null) {
            i19 = 0;
        } else {
            i19 = badge2.hashCode();
        }
        int i30 = (i29 + i19) * 31;
        String str5 = this.displayType;
        if (str5 == null) {
            i20 = 0;
        } else {
            i20 = str5.hashCode();
        }
        int i31 = (i30 + i20) * 31;
        GradeBean gradeBean = this.gradeFilter;
        if (gradeBean == null) {
            i21 = 0;
        } else {
            i21 = gradeBean.hashCode();
        }
        int i32 = (i31 + i21) * 31;
        String str6 = this.defaultSubTabCode;
        if (str6 != null) {
            i22 = str6.hashCode();
        }
        return i32 + i22;
    }

    public final boolean isLargeUiType() {
        String str;
        boolean z10;
        Icon icon2 = this.icon;
        if (icon2 != null) {
            str = icon2.getDefaultBigIcon();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return !z10;
    }

    public final boolean isOpenLandPage() {
        String str;
        if (!Intrinsics.c(this.displayType, BottomTabType.TAB_OPEN_TYPE_LAND_PAGE) || (str = this.url) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final void setBadge(Badge badge2) {
        this.badge = badge2;
    }

    public final void setBtTabCode(String str) {
        this.btTabCode = str;
    }

    public final void setBtTabType(String str) {
        this.btTabType = str;
    }

    public final void setDefaultSubTabCode(String str) {
        this.defaultSubTabCode = str;
    }

    public final void setDisplayType(String str) {
        this.displayType = str;
    }

    public final void setGradeFilter(GradeBean gradeBean) {
        this.gradeFilter = gradeBean;
    }

    public final void setIcon(Icon icon2) {
        this.icon = icon2;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOperateTabId(Integer num) {
        this.operateTabId = num;
    }

    public final void setStatusWhite(boolean z10) {
        this.statusWhite = z10;
    }

    public final void setSubTabs(List<HomeTabItem> list) {
        this.subTabs = list;
    }

    public final void setText(Text text2) {
        this.text = text2;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        String str = this.btTabType;
        String str2 = this.name;
        String str3 = this.btTabCode;
        List<HomeTabItem> list = this.subTabs;
        boolean z10 = this.statusWhite;
        Icon icon2 = this.icon;
        Text text2 = this.text;
        Integer num = this.operateTabId;
        String str4 = this.url;
        Badge badge2 = this.badge;
        String str5 = this.displayType;
        GradeBean gradeBean = this.gradeFilter;
        String str6 = this.defaultSubTabCode;
        return "BottomTabItem(btTabType=" + str + ", name=" + str2 + ", btTabCode=" + str3 + ", subTabs=" + list + ", statusWhite=" + z10 + ", icon=" + icon2 + ", text=" + text2 + ", operateTabId=" + num + ", url=" + str4 + ", badge=" + badge2 + ", displayType=" + str5 + ", gradeFilter=" + gradeBean + ", defaultSubTabCode=" + str6 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.btTabType);
        parcel.writeString(this.name);
        parcel.writeString(this.btTabCode);
        List<HomeTabItem> list = this.subTabs;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (HomeTabItem next : list) {
                if (next == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    next.writeToParcel(parcel, i11);
                }
            }
        }
        parcel.writeInt(this.statusWhite ? 1 : 0);
        Icon icon2 = this.icon;
        if (icon2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            icon2.writeToParcel(parcel, i11);
        }
        Text text2 = this.text;
        if (text2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            text2.writeToParcel(parcel, i11);
        }
        Integer num = this.operateTabId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.url);
        Badge badge2 = this.badge;
        if (badge2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            badge2.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.displayType);
        GradeBean gradeBean = this.gradeFilter;
        if (gradeBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            gradeBean.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.defaultSubTabCode);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ BottomTabItem(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.util.List r20, boolean r21, com.transsion.home.bean.Icon r22, com.transsion.home.bean.Text r23, java.lang.Integer r24, java.lang.String r25, com.transsion.home.bean.Badge r26, java.lang.String r27, com.transsion.home.bean.GradeBean r28, java.lang.String r29, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
        /*
            r16 = this;
            r0 = r30
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0009
            r1 = 0
            r7 = r1
            goto L_0x000b
        L_0x0009:
            r7 = r21
        L_0x000b:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L_0x0012
            r9 = r2
            goto L_0x0014
        L_0x0012:
            r9 = r23
        L_0x0014:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x001a
            r12 = r2
            goto L_0x001c
        L_0x001a:
            r12 = r26
        L_0x001c:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0024
            java.lang.String r1 = "REDIRECT"
            r13 = r1
            goto L_0x0026
        L_0x0024:
            r13 = r27
        L_0x0026:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x002c
            r14 = r2
            goto L_0x002e
        L_0x002c:
            r14 = r28
        L_0x002e:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x0034
            r15 = r2
            goto L_0x0036
        L_0x0034:
            r15 = r29
        L_0x0036:
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r8 = r22
            r10 = r24
            r11 = r25
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.bean.BottomTabItem.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.List, boolean, com.transsion.home.bean.Icon, com.transsion.home.bean.Text, java.lang.Integer, java.lang.String, com.transsion.home.bean.Badge, java.lang.String, com.transsion.home.bean.GradeBean, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
