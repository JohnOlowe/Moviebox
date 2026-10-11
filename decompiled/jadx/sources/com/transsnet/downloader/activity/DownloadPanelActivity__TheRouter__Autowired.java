package com.transsnet.downloader.activity;

import androidx.annotation.Keep;
import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import java.util.Iterator;

@Keep
/* compiled from: source */
public class DownloadPanelActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object obj) {
        if (obj instanceof DownloadPanelActivity) {
            DownloadPanelActivity downloadPanelActivity = (DownloadPanelActivity) obj;
            Iterator it = TheRouter.g().iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                try {
                    Integer num = (Integer) aVar.a("int", downloadPanelActivity, new b("int", "extra_page_index", 0, "", "com.transsnet.downloader.activity.DownloadPanelActivity", "index", false, "No desc."));
                    if (num != null) {
                        downloadPanelActivity.f70513c = num.intValue();
                    }
                } catch (Exception e11) {
                    if (TheRouter.m()) {
                        e11.printStackTrace();
                    }
                }
                try {
                    String str = (String) aVar.a("java.lang.String", downloadPanelActivity, new b("java.lang.String", "extra_target_resource_id", 0, "", "com.transsnet.downloader.activity.DownloadPanelActivity", "focusResourceId", false, "No desc."));
                    if (str != null) {
                        downloadPanelActivity.f70514d = str;
                    }
                } catch (Exception e12) {
                    if (TheRouter.m()) {
                        e12.printStackTrace();
                    }
                }
            }
        }
    }
}
