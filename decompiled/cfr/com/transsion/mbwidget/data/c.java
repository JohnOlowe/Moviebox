/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.MatchStatus;
import com.transsion.mbwidget.data.MatchStatus$a;
import com.transsion.mbwidget.data.ServerMatchItem;
import com.transsion.mbwidget.data.ServerTeam;
import com.transsion.mbwidget.data.SportMatch;
import com.transsion.mbwidget.data.SportType;
import com.transsion.mbwidget.data.SportType$a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public abstract class c {
    public static final ServerMatchItem a(List object) {
        Object object2;
        block7: {
            Object object3;
            Object object4;
            boolean bl;
            block6: {
                boolean bl2;
                if (object == null) {
                    object = CollectionsKt.l();
                }
                if (bl = object.isEmpty()) {
                    return null;
                }
                object = (Iterable)object;
                object2 = object.iterator();
                while (bl2 = object2.hasNext()) {
                    object3 = object4 = object2.next();
                    object3 = (ServerMatchItem)object4;
                    Object object5 = MatchStatus.Companion;
                    object3 = ((ServerMatchItem)object3).getStatus();
                    if ((object3 = object5.a((String)object3)) != (object5 = MatchStatus.NOT_START)) continue;
                    break block6;
                }
                bl2 = false;
                object4 = null;
            }
            object4 = (ServerMatchItem)object4;
            if (object4 != null) {
                return object4;
            }
            object = object.iterator();
            while (bl = object.hasNext()) {
                object2 = object.next();
                object4 = object2;
                object4 = (ServerMatchItem)object2;
                object3 = MatchStatus.Companion;
                object4 = ((ServerMatchItem)object4).getStatus();
                if ((object4 = ((MatchStatus$a)object3).a((String)object4)) != (object3 = MatchStatus.ING)) continue;
                break block7;
            }
            bl = false;
            object2 = null;
        }
        object2 = (ServerMatchItem)object2;
        if (object2 != null) {
            return object2;
        }
        return null;
    }

    public static final SportMatch b(ServerMatchItem object) {
        Intrinsics.h(object, "<this>");
        Object object2 = SportType.Companion;
        Object object3 = ((ServerMatchItem)object).getType();
        SportType sportType = ((SportType$a)object2).a((String)object3);
        object2 = null;
        if (sportType == null) {
            return null;
        }
        object3 = ((ServerMatchItem)object).getTeam1();
        if (object3 == null) {
            return null;
        }
        Object object4 = ((ServerMatchItem)object).getTeam2();
        if (object4 == null) {
            return null;
        }
        String string2 = ((ServerTeam)object3).getAbbreviation();
        if (string2 != null) {
            boolean bl;
            String string3;
            String string4;
            boolean bl2 = StringsKt.q0(string2);
            if (!bl2) {
                string4 = string2;
            } else {
                bl2 = false;
                string4 = null;
            }
            if (string4 != null && (string2 = ((ServerTeam)object4).getAbbreviation()) != null && (string3 = !(bl = StringsKt.q0(string2)) ? string2 : null) != null) {
                string2 = ((ServerMatchItem)object).getId();
                if (string2 == null) {
                    return null;
                }
                String string5 = ((ServerTeam)object3).getAvatar();
                String string6 = ((ServerTeam)object4).getAvatar();
                object3 = ((ServerMatchItem)object).getStartTime();
                long l8 = object3 != null && (object3 = StringsKt.x((String)object3)) != null ? (Long)object3 : 0L;
                String string7 = ((ServerMatchItem)object).getDeeplink();
                object3 = MatchStatus.Companion;
                object = ((ServerMatchItem)object).getStatus();
                MatchStatus matchStatus = ((MatchStatus$a)object3).a((String)object);
                object4 = object2;
                object2 = new SportMatch(string2, sportType, string4, string5, string3, string6, l8, string7, matchStatus);
            }
        }
        return object2;
    }
}

