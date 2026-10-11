package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.shorttv.bean.Pager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020 HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020 R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000f¨\u0006,"}, d2 = {"Lcom/transsion/shorttv/_channel/model/ShortTvCategoryBean;", "Landroid/os/Parcelable;", "desc", "", "list", "", "Lcom/transsion/shorttv/_channel/model/ShortTvCategoryItemBean;", "pager", "Lcom/transsion/shorttv/bean/Pager;", "ops", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/transsion/shorttv/bean/Pager;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "setDesc", "(Ljava/lang/String;)V", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getPager", "()Lcom/transsion/shorttv/bean/Pager;", "setPager", "(Lcom/transsion/shorttv/bean/Pager;)V", "getOps", "setOps", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTvCategoryBean implements Parcelable {
    public static final Parcelable.Creator<ShortTvCategoryBean> CREATOR = new a();
    private String desc;
    private List<ShortTvCategoryItemBean> list;
    private String ops;
    private Pager pager;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final ShortTvCategoryBean createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(ShortTvCategoryItemBean.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new ShortTvCategoryBean(readString, arrayList, (Pager) parcel.readSerializable(), parcel.readString());
        }

        /* renamed from: b */
        public final ShortTvCategoryBean[] newArray(int i11) {
            return new ShortTvCategoryBean[i11];
        }
    }

    public ShortTvCategoryBean(String str, List<ShortTvCategoryItemBean> list2, Pager pager2, String str2) {
        Intrinsics.h(str2, "ops");
        this.desc = str;
        this.list = list2;
        this.pager = pager2;
        this.ops = str2;
    }

    public static /* synthetic */ ShortTvCategoryBean copy$default(ShortTvCategoryBean shortTvCategoryBean, String str, List<ShortTvCategoryItemBean> list2, Pager pager2, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = shortTvCategoryBean.desc;
        }
        if ((i11 & 2) != 0) {
            list2 = shortTvCategoryBean.list;
        }
        if ((i11 & 4) != 0) {
            pager2 = shortTvCategoryBean.pager;
        }
        if ((i11 & 8) != 0) {
            str2 = shortTvCategoryBean.ops;
        }
        return shortTvCategoryBean.copy(str, list2, pager2, str2);
    }

    public final String component1() {
        return this.desc;
    }

    public final List<ShortTvCategoryItemBean> component2() {
        return this.list;
    }

    public final Pager component3() {
        return this.pager;
    }

    public final String component4() {
        return this.ops;
    }

    public final ShortTvCategoryBean copy(String str, List<ShortTvCategoryItemBean> list2, Pager pager2, String str2) {
        Intrinsics.h(str2, "ops");
        return new ShortTvCategoryBean(str, list2, pager2, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTvCategoryBean)) {
            return false;
        }
        ShortTvCategoryBean shortTvCategoryBean = (ShortTvCategoryBean) obj;
        if (Intrinsics.c(this.desc, shortTvCategoryBean.desc) && Intrinsics.c(this.list, shortTvCategoryBean.list) && Intrinsics.c(this.pager, shortTvCategoryBean.pager) && Intrinsics.c(this.ops, shortTvCategoryBean.ops)) {
            return true;
        }
        return false;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final List<ShortTvCategoryItemBean> getList() {
        return this.list;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int i11;
        int i12;
        String str = this.desc;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = i11 * 31;
        List<ShortTvCategoryItemBean> list2 = this.list;
        if (list2 == null) {
            i12 = 0;
        } else {
            i12 = list2.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        Pager pager2 = this.pager;
        if (pager2 != null) {
            i13 = pager2.hashCode();
        }
        return ((i15 + i13) * 31) + this.ops.hashCode();
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setList(List<ShortTvCategoryItemBean> list2) {
        this.list = list2;
    }

    public final void setOps(String str) {
        Intrinsics.h(str, "<set-?>");
        this.ops = str;
    }

    public final void setPager(Pager pager2) {
        this.pager = pager2;
    }

    public String toString() {
        String str = this.desc;
        List<ShortTvCategoryItemBean> list2 = this.list;
        Pager pager2 = this.pager;
        String str2 = this.ops;
        return "ShortTvCategoryBean(desc=" + str + ", list=" + list2 + ", pager=" + pager2 + ", ops=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.desc);
        List<ShortTvCategoryItemBean> list2 = this.list;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (ShortTvCategoryItemBean writeToParcel : list2) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        parcel.writeSerializable(this.pager);
        parcel.writeString(this.ops);
    }
}
