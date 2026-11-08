package hx;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/**
 * Custom AppBarLayout.ScrollingViewBehavior for NestedScrollableHost in fragment_file_manager.xml.
 *
 * Older Material HeaderScrollingViewBehavior computes:
 *   height = availableHeight - header.getMeasuredHeight() + header.getTotalScrollRange()
 * without clamping to >= 0 before calling View.MeasureSpec.makeMeasureSpec(height, mode).
 * If height ever goes negative (e.g. -301), makeMeasureSpec wraps the negative value into
 * View.MEASURED_SIZE_MASK (~16,776,915 px), defeating RecyclerView view recycling and
 * freezing the UI thread for 40+ seconds (ANR).
 *
 * Clamping availableHeight to at least nonScrollHeaderHeight guarantees the computed child
 * height is always >= 0 under all download counts, transient layout passes, and window sizes.
 */
public class DownloadsScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

    private static final int MEASURE_MODE_MASK = 0x3 << 30;
    private static final int MEASURE_SIZE_MASK = ~MEASURE_MODE_MASK;

    public DownloadsScrollingViewBehavior() {
        super();
    }

    public DownloadsScrollingViewBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public static int clampParentHeightMeasureSpec(
            int parentHeightMeasureSpec, int appBarMeasuredHeight, int appBarTotalScrollRange) {
        int mode = parentHeightMeasureSpec & MEASURE_MODE_MASK;
        if (mode == 0) { // MeasureSpec.UNSPECIFIED
            return parentHeightMeasureSpec;
        }
        int availableHeight = parentHeightMeasureSpec & MEASURE_SIZE_MASK;
        int nonScrollHeaderHeight = Math.max(0, appBarMeasuredHeight - Math.max(0, appBarTotalScrollRange));
        if (availableHeight < nonScrollHeaderHeight) {
            return (nonScrollHeaderHeight & MEASURE_SIZE_MASK) | mode;
        }
        return parentHeightMeasureSpec;
    }

    @Override
    public boolean m(
            CoordinatorLayout parent,
            View child,
            int parentWidthMeasureSpec,
            int widthUsed,
            int parentHeightMeasureSpec,
            int heightUsed) {
        int safeHeightSpec = parentHeightMeasureSpec;
        if (parent != null) {
            for (int i = 0, count = parent.getChildCount(); i < count; i++) {
                View sibling = parent.getChildAt(i);
                if (sibling instanceof AppBarLayout) {
                    AppBarLayout appBar = (AppBarLayout) sibling;
                    safeHeightSpec = clampParentHeightMeasureSpec(
                            parentHeightMeasureSpec,
                            appBar.getMeasuredHeight(),
                            appBar.getTotalScrollRange());
                    break;
                }
            }
        }
        return super.m(parent, child, parentWidthMeasureSpec, widthUsed, safeHeightSpec, heightUsed);
    }
}
