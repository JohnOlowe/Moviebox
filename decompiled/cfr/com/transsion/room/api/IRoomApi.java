/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import aq.a;
import aq.c;
import com.transsion.room.api.RoomsViewType;
import kotlin.jvm.functions.Function1;

public interface IRoomApi {
    public void a(FragmentActivity var1, boolean var2, Function1 var3);

    public void b(FragmentActivity var1, Function1 var2);

    public c c(Context var1, RoomsViewType var2);

    public String d();

    public void e(double var1, double var3, Function1 var5);

    public a f(Fragment var1);
}

