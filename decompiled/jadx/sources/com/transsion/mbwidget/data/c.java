package com.transsion.mbwidget.data;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public abstract class c {
    public static final ServerMatchItem a(List list) {
        Object obj;
        Object obj2;
        if (list == null) {
            list = CollectionsKt.l();
        }
        if (list.isEmpty()) {
            return null;
        }
        Iterable iterable = list;
        Iterator it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (MatchStatus.Companion.a(((ServerMatchItem) obj).getStatus()) == MatchStatus.NOT_START) {
                break;
            }
        }
        ServerMatchItem serverMatchItem = (ServerMatchItem) obj;
        if (serverMatchItem != null) {
            return serverMatchItem;
        }
        Iterator it2 = iterable.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (MatchStatus.Companion.a(((ServerMatchItem) obj2).getStatus()) == MatchStatus.ING) {
                break;
            }
        }
        ServerMatchItem serverMatchItem2 = (ServerMatchItem) obj2;
        if (serverMatchItem2 != null) {
            return serverMatchItem2;
        }
        return null;
    }

    public static final SportMatch b(ServerMatchItem serverMatchItem) {
        ServerTeam team1;
        ServerTeam team2;
        String str;
        String abbreviation;
        String str2;
        long j11;
        Long x10;
        Intrinsics.h(serverMatchItem, "<this>");
        SportType a11 = SportType.Companion.a(serverMatchItem.getType());
        SportMatch sportMatch = null;
        if (a11 == null || (team1 = serverMatchItem.getTeam1()) == null || (team2 = serverMatchItem.getTeam2()) == null) {
            return null;
        }
        String abbreviation2 = team1.getAbbreviation();
        if (abbreviation2 != null) {
            if (!StringsKt.q0(abbreviation2)) {
                str = abbreviation2;
            } else {
                str = null;
            }
            if (!(str == null || (abbreviation = team2.getAbbreviation()) == null)) {
                if (!StringsKt.q0(abbreviation)) {
                    str2 = abbreviation;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    String id2 = serverMatchItem.getId();
                    if (id2 == null) {
                        return null;
                    }
                    String avatar = team1.getAvatar();
                    String avatar2 = team2.getAvatar();
                    String startTime = serverMatchItem.getStartTime();
                    if (startTime == null || (x10 = StringsKt.x(startTime)) == null) {
                        j11 = 0;
                    } else {
                        j11 = x10.longValue();
                    }
                    sportMatch = new SportMatch(id2, a11, str, avatar, str2, avatar2, j11, serverMatchItem.getDeeplink(), MatchStatus.Companion.a(serverMatchItem.getStatus()));
                }
            }
        }
        return sportMatch;
    }
}
