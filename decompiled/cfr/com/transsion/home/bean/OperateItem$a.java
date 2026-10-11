/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.BffCommonOpData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.FilterItem;
import com.transsion.home.bean.LiveListItem;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.SingleImagePage;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class OperateItem$a
implements Parcelable.Creator {
    public final OperateItem a(Parcel parcel) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Serializable serializable;
        ArrayList<Serializable> arrayList;
        ArrayList<Serializable> arrayList2;
        Object object5;
        Object object6;
        int n8;
        Object object7;
        int n9;
        Object object8;
        ArrayList<Serializable> arrayList3;
        Object object9;
        Object object10;
        Object object11;
        Object object12 = parcel;
        Object object13 = "parcel";
        Intrinsics.h(parcel, (String)object13);
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        int n10 = parcel.readInt();
        if (n10 == 0) {
            object11 = null;
        } else {
            n10 = parcel.readInt();
            object11 = object13 = Integer.valueOf(n10);
        }
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        n10 = parcel.readInt();
        if (n10 == 0) {
            object10 = null;
        } else {
            n10 = parcel.readInt();
            object10 = object13 = Integer.valueOf(n10);
        }
        n10 = parcel.readInt();
        if (n10 == 0) {
            object9 = null;
        } else {
            n10 = parcel.readInt();
            object9 = object13 = Integer.valueOf(n10);
        }
        n10 = parcel.readInt();
        if (n10 == 0) {
            n10 = 0;
            object13 = null;
        } else {
            object13 = BannerBean.CREATOR.createFromParcel((Parcel)object12);
        }
        Object object14 = object13;
        object14 = (BannerBean)object13;
        n10 = parcel.readInt();
        if (n10 == 0) {
            arrayList3 = null;
        } else {
            n10 = parcel.readInt();
            arrayList3 = new ArrayList<Serializable>(n10);
            object8 = null;
            for (n9 = 0; n9 != n10; ++n9) {
                object7 = FilterItem.CREATOR.createFromParcel((Parcel)object12);
                arrayList3.add((Serializable)object7);
            }
        }
        n10 = parcel.readInt();
        if (n10 == 0) {
            n9 = 0;
            object8 = null;
        } else {
            n10 = parcel.readInt();
            object8 = new ArrayList(n10);
            object7 = null;
            for (n8 = 0; n8 != n10; ++n8) {
                object6 = parcel.readSerializable();
                ((ArrayList)object8).add(object6);
            }
        }
        n10 = parcel.readInt();
        if (n10 == 0) {
            n10 = 0;
            object13 = null;
        } else {
            object13 = CustomData.CREATOR.createFromParcel((Parcel)object12);
        }
        object13 = (CustomData)object13;
        object6 = parcel.readSerializable();
        object7 = object6;
        object7 = (Subject)object6;
        int n11 = parcel.readInt();
        if (n11 == 0) {
            n11 = 0;
            object6 = null;
        } else {
            object6 = SingleImagePage.CREATOR.createFromParcel((Parcel)object12);
        }
        Object object15 = object6;
        object15 = (SingleImagePage)object6;
        n11 = parcel.readInt();
        if (n11 == 0) {
            n11 = 0;
            object6 = null;
        } else {
            object6 = RankingData.CREATOR.createFromParcel((Parcel)object12);
        }
        Object object16 = object6;
        object16 = (RankingData)object6;
        n11 = parcel.readInt();
        if (n11 == 0) {
            n11 = 0;
            object6 = null;
        } else {
            object6 = RankingListData.CREATOR.createFromParcel((Parcel)object12);
        }
        ArrayList<Serializable> arrayList4 = object6;
        arrayList4 = (RankingListData)object6;
        n11 = parcel.readInt();
        if (n11 == 0) {
            object5 = object7;
            arrayList2 = null;
        } else {
            n11 = parcel.readInt();
            arrayList = new ArrayList<Serializable>(n11);
            object5 = object7;
            object7 = null;
            for (n8 = 0; n8 != n11; ++n8) {
                object6 = LiveListItem.CREATOR.createFromParcel((Parcel)object12);
                arrayList.add((Serializable)object6);
            }
            arrayList2 = arrayList;
        }
        n11 = parcel.readInt();
        if (n11 == 0) {
            serializable = null;
        } else {
            n11 = parcel.readInt();
            arrayList = new ArrayList<Serializable>(n11);
            object7 = null;
            for (n8 = 0; n8 != n11; ++n8) {
                object6 = parcel.readSerializable();
                arrayList.add((Serializable)object6);
            }
            serializable = arrayList;
        }
        n11 = parcel.readInt();
        if (n11 == 0) {
            object4 = null;
        } else {
            n11 = parcel.readInt();
            arrayList = new ArrayList<Serializable>(n11);
            object7 = null;
            for (n8 = 0; n8 != n11; ++n8) {
                object6 = parcel.readSerializable();
                arrayList.add((Serializable)object6);
            }
            object4 = arrayList;
        }
        n11 = parcel.readInt();
        if (n11 == 0) {
            object3 = null;
        } else {
            n11 = parcel.readInt();
            arrayList = new ArrayList<Serializable>(n11);
            object7 = null;
            for (n8 = 0; n8 != n11; ++n8) {
                object6 = BffCommonOpData.CREATOR.createFromParcel((Parcel)object12);
                arrayList.add((Serializable)object6);
            }
            object3 = arrayList;
        }
        Object object17 = object6 = parcel.readSerializable();
        object17 = (UGCVideo)object6;
        n11 = parcel.readInt();
        arrayList = OperateItem.class;
        if (n11 == 0) {
            object2 = object13;
            n10 = 0;
            object13 = null;
        } else {
            n11 = parcel.readInt();
            object7 = new Object(n11);
            object2 = object13;
            object13 = null;
            for (n10 = 0; n10 != n11; ++n10) {
                object6 = ((Class)((Object)arrayList)).getClassLoader();
                object6 = ((Parcel)object12).readParcelable((ClassLoader)object6);
                ((ArrayList)object7).add((Object)object6);
            }
            object13 = object7;
        }
        n11 = parcel.readInt();
        if (n11 == 0) {
            object = object13;
            n10 = 0;
            object13 = null;
        } else {
            n11 = parcel.readInt();
            object7 = new Object(n11);
            object = object13;
            object13 = null;
            for (n10 = 0; n10 != n11; ++n10) {
                object6 = ((Class)((Object)arrayList)).getClassLoader();
                object6 = ((Parcel)object12).readParcelable((ClassLoader)object6);
                ((ArrayList)object7).add(object6);
            }
            object13 = object7;
        }
        String string7 = parcel.readString();
        Object object18 = object6 = parcel.readSerializable();
        object18 = (MemberRemindData)object6;
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        n11 = parcel.readInt();
        if (n11 == 0) {
            n11 = 0;
            object6 = null;
        } else {
            object6 = OperateItem.CREATOR.createFromParcel((Parcel)object12);
        }
        Object object19 = object6;
        object19 = (OperateItem)object6;
        n11 = parcel.readInt();
        if (n11 == 0) {
            n11 = 0;
            object6 = null;
        } else {
            object6 = TvChannelItem.CREATOR.createFromParcel((Parcel)object12);
        }
        Object object20 = object6;
        object20 = (TvChannelItem)object6;
        object6 = object12;
        arrayList = arrayList3;
        arrayList3 = object8;
        object8 = object2;
        object7 = object5;
        Object object21 = object15;
        object15 = object16;
        object16 = arrayList4;
        arrayList4 = arrayList2;
        ArrayList<Serializable> arrayList5 = serializable;
        object5 = object4;
        arrayList2 = object3;
        serializable = object17;
        object4 = object;
        object3 = object13;
        object17 = string7;
        object2 = object18;
        object = string8;
        string7 = string9;
        object18 = object19;
        object12 = new OperateItem(string2, string3, (Integer)object11, string4, string5, string6, (Integer)object10, (Integer)object9, (BannerBean)object14, arrayList, arrayList3, (CustomData)object8, (Subject)object7, (SingleImagePage)object21, (RankingData)object15, (RankingListData)object16, arrayList4, arrayList5, (List)object5, arrayList2, (UGCVideo)serializable, (List)object4, (List)object13, (String)object17, (MemberRemindData)object2, null, string8, string9, (OperateItem)object19, null, (TvChannelItem)object20, 0x22000000, null);
        return object12;
    }

    public final OperateItem[] b(int n8) {
        return new OperateItem[n8];
    }
}

