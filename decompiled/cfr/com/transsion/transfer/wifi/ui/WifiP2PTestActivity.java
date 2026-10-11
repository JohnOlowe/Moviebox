/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import com.therouter.TheRouter;
import com.transsion.transfer.R$id;
import com.transsion.transfer.R$layout;
import com.transsion.transfer.itransfer.ITransferApi;
import com.transsion.transfer.wifi.ui.y;
import com.transsion.transfer.wifi.ui.z;

public final class WifiP2PTestActivity
extends AppCompatActivity {
    public static /* synthetic */ void R(WifiP2PTestActivity wifiP2PTestActivity, View view) {
        WifiP2PTestActivity.V(wifiP2PTestActivity, view);
    }

    public static /* synthetic */ void T(WifiP2PTestActivity wifiP2PTestActivity, View view) {
        WifiP2PTestActivity.U(wifiP2PTestActivity, view);
    }

    private static final void U(WifiP2PTestActivity wifiP2PTestActivity, View object) {
        object = new Object[]{};
        Class<ITransferApi> clazz = ITransferApi.class;
        if ((object = (ITransferApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.a(wifiP2PTestActivity);
        }
    }

    private static final void V(WifiP2PTestActivity wifiP2PTestActivity, View object) {
        object = new Object[]{};
        Class<ITransferApi> clazz = ITransferApi.class;
        if ((object = (ITransferApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.b(wifiP2PTestActivity);
        }
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$layout.activity_wifi_p2p_test;
        this.setContentView(n8);
        n8 = R$id.btnWifiCreate;
        object = (AppCompatButton)this.findViewById(n8);
        View.OnClickListener onClickListener = new y(this);
        ((View)object).setOnClickListener(onClickListener);
        n8 = R$id.btnWifiConnect;
        object = (AppCompatButton)this.findViewById(n8);
        onClickListener = new z(this);
        ((View)object).setOnClickListener(onClickListener);
    }
}

