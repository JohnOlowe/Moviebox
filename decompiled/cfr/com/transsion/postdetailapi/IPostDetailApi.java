/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetailapi;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView$s;
import bg.b;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.therouter.router.RouteItem;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomTabItem;

public interface IPostDetailApi {
    public void a(RouteItem var1, b var2);

    public Fragment b(String var1, RoomTabItem var2, int var3);

    public Fragment c(String var1, RoomTabItem var2, int var3);

    public Fragment d(String var1, String var2, String var3);

    public Fragment e(String var1);

    public Fragment f(String var1, String var2, long var3, boolean var5, boolean var6, String var7, String var8, String var9, String var10, String var11, String var12, String var13, String var14);

    public void g(Fragment var1, boolean var2);

    public BaseItemProvider h(String var1, String var2, RecyclerView.s var3);

    public void i(PostSubjectItem var1);

    public void j(Application var1);

    public Fragment k(String var1);

    public Fragment l(String var1);

    public void m(String var1);

    public void n(Fragment var1);

    public BaseItemProvider o(String var1, String var2, RecyclerView.s var3);
}

