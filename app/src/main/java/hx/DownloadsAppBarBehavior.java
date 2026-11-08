package hx;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.appbar.AppBarLayout;

/**
 * Custom AppBarLayout.Behavior for fragment_file_manager.xml.
 *
 * Ensures that whenever flDownloadingContainer is visible (totalScrollRange > 0, e.g. when
 * downloading a full TV season of 10+ episodes), the user can always drag and fling the
 * AppBarLayout directly from anywhere on the downloading header/list regardless of whether
 * the underlying Downloaded RecyclerView was previously scrolled.
 */
public class DownloadsAppBarBehavior extends AppBarLayout.Behavior {

    public DownloadsAppBarBehavior() {
        super();
        installAlwaysScrollableWhenActiveCallback();
    }

    public DownloadsAppBarBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
        installAlwaysScrollableWhenActiveCallback();
    }

    private void installAlwaysScrollableWhenActiveCallback() {
        u0(new AppBarLayout.Behavior.a() {
            @Override
            public boolean a(AppBarLayout appBarLayout) {
                return appBarLayout != null && appBarLayout.getTotalScrollRange() > 0;
            }
        });
    }
}
