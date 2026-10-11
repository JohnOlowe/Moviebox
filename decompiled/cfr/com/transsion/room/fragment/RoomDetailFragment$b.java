/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.graphics.Typeface;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.baselib.helper.a;
import com.transsion.room.fragment.RoomDetailFragment;
import java.util.HashMap;

public final class RoomDetailFragment$b
implements TabLayout$OnTabSelectedListener {
    final /* synthetic */ RoomDetailFragment a;

    RoomDetailFragment$b(RoomDetailFragment roomDetailFragment) {
        this.a = roomDetailFragment;
    }

    public void onTabReselected(TabLayout$Tab tabLayout$Tab) {
    }

    public void onTabSelected(TabLayout$Tab object) {
        Object object2;
        boolean bl;
        HashMap<String, Object> hashMap;
        if (object != null) {
            hashMap = ((TabLayout$Tab)object).getCustomView();
        } else {
            bl = false;
            hashMap = null;
        }
        hashMap = (TextView)((Object)hashMap);
        if (hashMap != null) {
            int n8 = 1;
            object2 = Typeface.defaultFromStyle(n8);
            ((TextView)((Object)hashMap)).setTypeface((Typeface)object2);
        }
        if (bl = ((Fragment)((Object)(hashMap = this.a))).isVisible()) {
            int n9;
            hashMap = new HashMap<String, Object>();
            object2 = RoomDetailFragment.x0(this.a);
            if (object2 == null) {
                object2 = "";
            }
            String string2 = "group_id";
            hashMap.put(string2, object2);
            object2 = this.a;
            if (object != null) {
                n9 = ((TabLayout$Tab)object).getPosition();
            } else {
                n9 = 0;
                object = null;
            }
            object = RoomDetailFragment.z0((RoomDetailFragment)object2, n9);
            hashMap.put("page_tab_name", object);
            object = com.transsion.baselib.helper.a.a;
            object2 = "groupdetail";
            ((a)object).l((String)object2, hashMap);
        }
    }

    public void onTabUnselected(TabLayout$Tab object) {
        object = object != null ? ((TabLayout$Tab)object).getCustomView() : null;
        if ((object = (TextView)object) != null) {
            Typeface typeface = Typeface.defaultFromStyle(0);
            ((TextView)object).setTypeface(typeface);
        }
    }
}

