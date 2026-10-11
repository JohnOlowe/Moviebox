package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, d2 = {"Lcom/transsion/usercenter/profile/bean/BffNovelEntry;", "", "title", "", "icon", "buttonText", "buttonUrl", "subItems", "", "Lcom/transsion/usercenter/profile/bean/BffNovelSubItem;", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getIcon", "getButtonText", "getButtonUrl", "getSubItems", "()Ljava/util/List;", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BffNovelEntry {
    @SerializedName("buttonText")
    private final String buttonText;
    @SerializedName("buttonUrl")
    private final String buttonUrl;
    @SerializedName("description")
    private final String description;
    @SerializedName("icon")
    private final String icon;
    @SerializedName("subItems")
    private final List<BffNovelSubItem> subItems;
    @SerializedName("title")
    private final String title;

    public BffNovelEntry(String str, String str2, String str3, String str4, List<BffNovelSubItem> list, String str5) {
        this.title = str;
        this.icon = str2;
        this.buttonText = str3;
        this.buttonUrl = str4;
        this.subItems = list;
        this.description = str5;
    }

    public static /* synthetic */ BffNovelEntry copy$default(BffNovelEntry bffNovelEntry, String str, String str2, String str3, String str4, List<BffNovelSubItem> list, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = bffNovelEntry.title;
        }
        if ((i11 & 2) != 0) {
            str2 = bffNovelEntry.icon;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = bffNovelEntry.buttonText;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            str4 = bffNovelEntry.buttonUrl;
        }
        String str8 = str4;
        if ((i11 & 16) != 0) {
            list = bffNovelEntry.subItems;
        }
        List<BffNovelSubItem> list2 = list;
        if ((i11 & 32) != 0) {
            str5 = bffNovelEntry.description;
        }
        return bffNovelEntry.copy(str, str6, str7, str8, list2, str5);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.icon;
    }

    public final String component3() {
        return this.buttonText;
    }

    public final String component4() {
        return this.buttonUrl;
    }

    public final List<BffNovelSubItem> component5() {
        return this.subItems;
    }

    public final String component6() {
        return this.description;
    }

    public final BffNovelEntry copy(String str, String str2, String str3, String str4, List<BffNovelSubItem> list, String str5) {
        return new BffNovelEntry(str, str2, str3, str4, list, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BffNovelEntry)) {
            return false;
        }
        BffNovelEntry bffNovelEntry = (BffNovelEntry) obj;
        if (Intrinsics.c(this.title, bffNovelEntry.title) && Intrinsics.c(this.icon, bffNovelEntry.icon) && Intrinsics.c(this.buttonText, bffNovelEntry.buttonText) && Intrinsics.c(this.buttonUrl, bffNovelEntry.buttonUrl) && Intrinsics.c(this.subItems, bffNovelEntry.subItems) && Intrinsics.c(this.description, bffNovelEntry.description)) {
            return true;
        }
        return false;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getButtonUrl() {
        return this.buttonUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final List<BffNovelSubItem> getSubItems() {
        return this.subItems;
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
        String str = this.title;
        int i16 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i17 = i11 * 31;
        String str2 = this.icon;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        String str3 = this.buttonText;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        String str4 = this.buttonUrl;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        List<BffNovelSubItem> list = this.subItems;
        if (list == null) {
            i15 = 0;
        } else {
            i15 = list.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        String str5 = this.description;
        if (str5 != null) {
            i16 = str5.hashCode();
        }
        return i21 + i16;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.icon;
        String str3 = this.buttonText;
        String str4 = this.buttonUrl;
        List<BffNovelSubItem> list = this.subItems;
        String str5 = this.description;
        return "BffNovelEntry(title=" + str + ", icon=" + str2 + ", buttonText=" + str3 + ", buttonUrl=" + str4 + ", subItems=" + list + ", description=" + str5 + ")";
    }
}
