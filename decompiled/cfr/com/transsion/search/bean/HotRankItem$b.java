/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search.bean.GroupInfo;
import com.transsion.search.bean.HotRankItem;
import com.transsion.search.bean.HotSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class HotRankItem$b
implements Parcelable.Creator {
    /*
     * Enabled aggressive block sorting
     */
    public final HotRankItem a(Parcel object) {
        int n8;
        Object e9;
        Object object2;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        int n10 = 0;
        ArrayList<Object> arrayList = null;
        if (n9 == 0) {
            object2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object2 = new ArrayList(n9);
            e9 = null;
            for (n8 = 0; n8 != n9; ++n8) {
                Object t8 = HotSubject.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)object2).add(t8);
            }
        }
        n9 = ((Parcel)object).readInt();
        if (n9 != 0) {
            n9 = ((Parcel)object).readInt();
            arrayList = new ArrayList<Object>(n9);
            while (n10 != n9) {
                e9 = GroupInfo.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(e9);
                ++n10;
            }
        }
        string2 = arrayList;
        n8 = ((Parcel)object).readInt();
        arrayList = object2;
        object2 = string2;
        return new HotRankItem(string3, string4, arrayList, (List)((Object)string2), n8);
    }

    public final HotRankItem[] b(int n8) {
        return new HotRankItem[n8];
    }
}

