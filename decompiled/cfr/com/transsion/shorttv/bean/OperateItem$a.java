/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.bean.BannerBean;
import com.transsion.shorttv.bean.CustomData;
import com.transsion.shorttv.bean.FilterItem;
import com.transsion.shorttv.bean.LiveListItem;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.PlayListItem;
import com.transsion.shorttv.bean.RankingData;
import com.transsion.shorttv.bean.RankingListData;
import com.transsion.shorttv.bean.SingleImagePage;
import com.transsion.shorttv.bean.Subject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class OperateItem$a
implements Parcelable.Creator {
    public final OperateItem a(Parcel parcel) {
        OperateItem operateItem;
        ArrayList<Object> arrayList;
        Serializable serializable;
        ArrayList<Object> arrayList2;
        Object object;
        Serializable serializable2;
        SingleImagePage singleImagePage;
        Serializable serializable3;
        int n8;
        Object object2;
        int n9;
        Object object3;
        ArrayList arrayList3;
        Object object4;
        Object object5 = parcel;
        Object object6 = "parcel";
        Intrinsics.h(parcel, (String)object6);
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        int n10 = parcel.readInt();
        if (n10 == 0) {
            object4 = null;
        } else {
            n10 = parcel.readInt();
            object4 = object6 = Integer.valueOf(n10);
        }
        String string4 = parcel.readString();
        n10 = parcel.readInt();
        if (n10 == 0) {
            n10 = 0;
            object6 = null;
        } else {
            object6 = BannerBean.CREATOR.createFromParcel((Parcel)object5);
        }
        Object object7 = object6;
        object7 = (BannerBean)object6;
        n10 = parcel.readInt();
        if (n10 == 0) {
            arrayList3 = null;
        } else {
            n10 = parcel.readInt();
            arrayList3 = new ArrayList(n10);
            object3 = null;
            for (n9 = 0; n9 != n10; ++n9) {
                object2 = FilterItem.CREATOR.createFromParcel((Parcel)object5);
                arrayList3.add(object2);
            }
        }
        n10 = parcel.readInt();
        if (n10 == 0) {
            n9 = 0;
            object3 = null;
        } else {
            n10 = parcel.readInt();
            object3 = new ArrayList(n10);
            object2 = null;
            for (n8 = 0; n8 != n10; ++n8) {
                serializable3 = parcel.readSerializable();
                ((ArrayList)object3).add(serializable3);
            }
        }
        n10 = parcel.readInt();
        if (n10 == 0) {
            n10 = 0;
            object6 = null;
        } else {
            object6 = CustomData.CREATOR.createFromParcel((Parcel)object5);
        }
        object6 = (CustomData)object6;
        n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = PlayListItem.CREATOR.createFromParcel((Parcel)object5);
        }
        object2 = (PlayListItem)object2;
        serializable3 = (Subject)parcel.readSerializable();
        String string5 = parcel.readString();
        int n11 = parcel.readInt();
        if (n11 == 0) {
            n11 = 0;
            singleImagePage = null;
        } else {
            singleImagePage = (SingleImagePage)SingleImagePage.CREATOR.createFromParcel((Parcel)object5);
        }
        singleImagePage = singleImagePage;
        int n12 = parcel.readInt();
        if (n12 == 0) {
            n12 = 0;
            serializable2 = null;
        } else {
            n12 = parcel.readInt();
            object = new ArrayList(n12);
            arrayList2 = null;
            for (int i8 = 0; i8 != n12; ++i8) {
                serializable2 = parcel.readSerializable();
                ((ArrayList)object).add(serializable2);
            }
            serializable2 = object;
        }
        int n13 = parcel.readInt();
        if (n13 == 0) {
            n13 = 0;
            object = null;
        } else {
            object = RankingData.CREATOR.createFromParcel((Parcel)object5);
        }
        ArrayList<Object> arrayList4 = object;
        arrayList4 = (RankingData)object;
        n13 = parcel.readInt();
        if (n13 == 0) {
            n13 = 0;
            object = null;
        } else {
            object = RankingListData.CREATOR.createFromParcel((Parcel)object5);
        }
        Object object8 = object;
        object8 = (RankingListData)object;
        n13 = parcel.readInt();
        if (n13 == 0) {
            serializable = serializable2;
            arrayList = null;
        } else {
            n13 = parcel.readInt();
            arrayList2 = new ArrayList<Object>(n13);
            serializable = serializable2;
            serializable2 = null;
            for (n12 = 0; n12 != n13; ++n12) {
                object = LiveListItem.CREATOR.createFromParcel((Parcel)object5);
                arrayList2.add(object);
            }
            arrayList = arrayList2;
        }
        n13 = parcel.readInt();
        if (n13 == 0) {
            object5 = null;
        } else {
            n13 = parcel.readInt();
            arrayList2 = new ArrayList<Object>(n13);
            serializable2 = null;
            for (n12 = 0; n12 != n13; ++n12) {
                object5 = parcel.readSerializable();
                arrayList2.add(object5);
                object5 = parcel;
            }
            object5 = arrayList2;
        }
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        object = operateItem;
        arrayList2 = arrayList3;
        arrayList3 = object3;
        object3 = object6;
        serializable2 = serializable;
        ArrayList<Object> arrayList5 = arrayList4;
        Object object9 = object8;
        arrayList4 = arrayList;
        object8 = object5;
        operateItem = new OperateItem(string2, string3, (Integer)object4, string4, (BannerBean)object7, arrayList2, arrayList3, (CustomData)object6, (PlayListItem)object2, (Subject)serializable3, string5, singleImagePage, (List)((Object)serializable), (RankingData)((Object)arrayList5), (RankingListData)object9, arrayList, (List)object5, null, string6, string7, string8, 131072, null);
        return operateItem;
    }

    public final OperateItem[] b(int n8) {
        return new OperateItem[n8];
    }
}

