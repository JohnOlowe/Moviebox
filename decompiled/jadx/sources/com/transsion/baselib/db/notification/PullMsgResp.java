package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0013\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0019R$\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\r¨\u0006&"}, d2 = {"Lcom/transsion/baselib/db/notification/PullMsgResp;", "Landroid/os/Parcelable;", "items", "", "Lcom/transsion/baselib/db/notification/MsgBean;", "config", "Lcom/transsion/baselib/db/notification/MsgConfig;", "seekingItems", "<init>", "(Ljava/util/List;Lcom/transsion/baselib/db/notification/MsgConfig;Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getConfig", "()Lcom/transsion/baselib/db/notification/MsgConfig;", "setConfig", "(Lcom/transsion/baselib/db/notification/MsgConfig;)V", "getSeekingItems", "setSeekingItems", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PullMsgResp implements Parcelable {
    public static final Parcelable.Creator<PullMsgResp> CREATOR = new a();
    private MsgConfig config;
    private List<MsgBean> items;
    private List<MsgBean> seekingItems;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PullMsgResp createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            MsgConfig msgConfig;
            Object obj;
            Object obj2;
            Intrinsics.h(parcel, "parcel");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    if (parcel.readInt() == 0) {
                        obj2 = null;
                    } else {
                        obj2 = MsgBean.CREATOR.createFromParcel(parcel);
                    }
                    arrayList.add(obj2);
                }
            }
            if (parcel.readInt() == 0) {
                msgConfig = null;
            } else {
                msgConfig = MsgConfig.CREATOR.createFromParcel(parcel);
            }
            MsgConfig msgConfig2 = msgConfig;
            if (parcel.readInt() != 0) {
                int readInt2 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(readInt2);
                for (int i12 = 0; i12 != readInt2; i12++) {
                    if (parcel.readInt() == 0) {
                        obj = null;
                    } else {
                        obj = MsgBean.CREATOR.createFromParcel(parcel);
                    }
                    arrayList3.add(obj);
                }
                arrayList2 = arrayList3;
            }
            return new PullMsgResp(arrayList, msgConfig2, arrayList2);
        }

        /* renamed from: b */
        public final PullMsgResp[] newArray(int i11) {
            return new PullMsgResp[i11];
        }
    }

    public PullMsgResp(List<MsgBean> list, MsgConfig msgConfig, List<MsgBean> list2) {
        this.items = list;
        this.config = msgConfig;
        this.seekingItems = list2;
    }

    public static /* synthetic */ PullMsgResp copy$default(PullMsgResp pullMsgResp, List<MsgBean> list, MsgConfig msgConfig, List<MsgBean> list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = pullMsgResp.items;
        }
        if ((i11 & 2) != 0) {
            msgConfig = pullMsgResp.config;
        }
        if ((i11 & 4) != 0) {
            list2 = pullMsgResp.seekingItems;
        }
        return pullMsgResp.copy(list, msgConfig, list2);
    }

    public final List<MsgBean> component1() {
        return this.items;
    }

    public final MsgConfig component2() {
        return this.config;
    }

    public final List<MsgBean> component3() {
        return this.seekingItems;
    }

    public final PullMsgResp copy(List<MsgBean> list, MsgConfig msgConfig, List<MsgBean> list2) {
        return new PullMsgResp(list, msgConfig, list2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PullMsgResp)) {
            return false;
        }
        PullMsgResp pullMsgResp = (PullMsgResp) obj;
        if (Intrinsics.c(this.items, pullMsgResp.items) && Intrinsics.c(this.config, pullMsgResp.config) && Intrinsics.c(this.seekingItems, pullMsgResp.seekingItems)) {
            return true;
        }
        return false;
    }

    public final MsgConfig getConfig() {
        return this.config;
    }

    public final List<MsgBean> getItems() {
        return this.items;
    }

    public final List<MsgBean> getSeekingItems() {
        return this.seekingItems;
    }

    public int hashCode() {
        int i11;
        int i12;
        List<MsgBean> list = this.items;
        int i13 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i14 = i11 * 31;
        MsgConfig msgConfig = this.config;
        if (msgConfig == null) {
            i12 = 0;
        } else {
            i12 = msgConfig.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        List<MsgBean> list2 = this.seekingItems;
        if (list2 != null) {
            i13 = list2.hashCode();
        }
        return i15 + i13;
    }

    public final void setConfig(MsgConfig msgConfig) {
        this.config = msgConfig;
    }

    public final void setItems(List<MsgBean> list) {
        this.items = list;
    }

    public final void setSeekingItems(List<MsgBean> list) {
        this.seekingItems = list;
    }

    public String toString() {
        List<MsgBean> list = this.items;
        MsgConfig msgConfig = this.config;
        List<MsgBean> list2 = this.seekingItems;
        return "PullMsgResp(items=" + list + ", config=" + msgConfig + ", seekingItems=" + list2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<MsgBean> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (MsgBean next : list) {
                if (next == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    next.writeToParcel(parcel, i11);
                }
            }
        }
        MsgConfig msgConfig = this.config;
        if (msgConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            msgConfig.writeToParcel(parcel, i11);
        }
        List<MsgBean> list2 = this.seekingItems;
        if (list2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list2.size());
        for (MsgBean next2 : list2) {
            if (next2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                next2.writeToParcel(parcel, i11);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PullMsgResp(List list, MsgConfig msgConfig, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, msgConfig, (i11 & 4) != 0 ? null : list2);
    }
}
