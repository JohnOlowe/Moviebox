/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.AhaGameData$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class AhaGameData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List allGames;
    private List peoplePlaying;

    static {
        AhaGameData$a ahaGameData$a = new AhaGameData$a();
        CREATOR = ahaGameData$a;
    }

    public AhaGameData(List list2, List list3) {
        this.peoplePlaying = list2;
        this.allGames = list3;
    }

    public static /* synthetic */ AhaGameData copy$default(AhaGameData ahaGameData, List list2, List list3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = ahaGameData.peoplePlaying;
        }
        if ((n8 &= 2) != 0) {
            list3 = ahaGameData.allGames;
        }
        return ahaGameData.copy(list2, list3);
    }

    public final List component1() {
        return this.peoplePlaying;
    }

    public final List component2() {
        return this.allGames;
    }

    public final AhaGameData copy(List list2, List list3) {
        AhaGameData ahaGameData = new AhaGameData(list2, list3);
        return ahaGameData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AhaGameData;
        if (!bl2) {
            return false;
        }
        object = (AhaGameData)object;
        List list2 = this.peoplePlaying;
        List list3 = ((AhaGameData)object).peoplePlaying;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.allGames;
        object = ((AhaGameData)object).allGames;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getAllGames() {
        return this.allGames;
    }

    public final List getPeoplePlaying() {
        return this.peoplePlaying;
    }

    public int hashCode() {
        int n8;
        List list2 = this.peoplePlaying;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        List list3 = this.allGames;
        if (list3 != null) {
            n9 = ((Object)list3).hashCode();
        }
        return n8 + n9;
    }

    public final void setAllGames(List list2) {
        this.allGames = list2;
    }

    public final void setPeoplePlaying(List list2) {
        this.peoplePlaying = list2;
    }

    public String toString() {
        List list2 = this.peoplePlaying;
        List list3 = this.allGames;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AhaGameData(peoplePlaying=");
        stringBuilder.append(list2);
        stringBuilder.append(", allGames=");
        stringBuilder.append(list3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.peoplePlaying;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                AhaGameAllGames ahaGameAllGames = (AhaGameAllGames)iterator.next();
                ahaGameAllGames.writeToParcel(parcel, n8);
            }
        }
        iterator = this.allGames;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                AhaGameAllGames ahaGameAllGames = (AhaGameAllGames)iterator.next();
                ahaGameAllGames.writeToParcel(parcel, n8);
            }
        }
    }
}

