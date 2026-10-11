/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberViewModel;
import com.transsion.member.constants.TaskType;
import com.transsion.memberapi.MemberAdTaskInfo;
import com.transsion.memberapi.MemberTaskGroup;
import com.transsion.memberapi.MemberTaskInfo;
import com.transsion.memberapi.MemberTaskItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import qi.b;
import zm.c;
import zm.c$a;

public final class MemberViewModel$i
implements c {
    final /* synthetic */ MemberViewModel a;

    MemberViewModel$i(MemberViewModel memberViewModel) {
        this.a = memberViewModel;
    }

    public void a(MemberAdTaskInfo memberAdTaskInfo, boolean bl) {
        c$a.a(this, memberAdTaskInfo, bl);
    }

    public void b(MemberTaskInfo memberTaskInfo, boolean bl) {
        Iterator iterator;
        boolean bl2;
        Object object;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        if (memberTaskInfo == null || (object = memberTaskInfo.getList()) == null) {
            object = new ArrayList();
        }
        object = object.iterator();
        while (bl2 = object.hasNext()) {
            boolean bl3;
            int n8;
            Object object2;
            iterator = (MemberTaskGroup)object.next();
            Object object3 = object2 = ((MemberTaskGroup)((Object)iterator)).getTaskItems();
            object3 = (Collection)object2;
            int n9 = object3.isEmpty();
            if (n9 != 0) continue;
            object3 = (MemberTaskItem)CollectionsKt.i0((List)object2);
            Object object4 = ((MemberTaskItem)object3).getInviteList();
            int n10 = 0;
            int n11 = 1;
            if (object4 != null && (n8 = (object4 = (Collection)object4).isEmpty() ^ n11) == n11) {
                n8 = n11;
            } else {
                n8 = 0;
                object4 = null;
            }
            object3 = ((MemberTaskItem)object3).getCheckInList();
            if (object3 != null && (n9 = (object3 = (Collection)object3).isEmpty() ^ n11) == n11) {
                n10 = n11;
            }
            if (n8 == 0 && n10 == 0) continue;
            object3 = TaskType.TITLE;
            n9 = ((TaskType)((Object)object3)).getValue();
            String string2 = ((MemberTaskGroup)((Object)iterator)).getGroupUrl();
            Object object5 = ((MemberTaskGroup)((Object)iterator)).getGroupInfo();
            String string3 = ((MemberTaskGroup)((Object)iterator)).getGroupName();
            String string4 = ((MemberTaskGroup)((Object)iterator)).getGroupName();
            object4 = iterator;
            Integer n12 = n9;
            int n13 = 2097115;
            n10 = 0;
            n11 = 0;
            iterator = new Iterator(null, null, n12, null, null, string4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, string3, string2, object5, n13, null);
            arrayList.add(iterator);
            iterator = object2.iterator();
            while (bl3 = iterator.hasNext()) {
                block10: {
                    block9: {
                        object2 = (MemberTaskItem)iterator.next();
                        object3 = ((MemberTaskItem)object2).getTaskSubType();
                        object4 = TaskType.DOWNLOAD_APP;
                        n8 = ((TaskType)((Object)object4)).getValue();
                        if (object3 != null && (n9 = ((Integer)object3).intValue()) == n8) break block9;
                        object3 = ((MemberTaskItem)object2).getTaskSubType();
                        object4 = TaskType.OPEN_APP;
                        n8 = ((TaskType)((Object)object4)).getValue();
                        if (object3 == null || (n9 = ((Integer)object3).intValue()) != n8) break block10;
                    }
                    if ((n9 = (int)(((b)(object3 = b.a)).n() ? 1 : 0)) == 0) continue;
                }
                arrayList.add(object2);
            }
        }
        iterator = this;
        MemberViewModel.p(this.a).q(arrayList);
    }
}

