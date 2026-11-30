package app.morphe.extension.youtube.shared;

import org.junit.Test;
import static org.junit.Assert.*;
import static app.morphe.extension.youtube.shared.NavigationBar.NavigationButton.*;

public class LegacyNavigationOrderTest {
    @Test public void resolvesBothNativeLayoutsWithoutLabels() {
        assertArrayEquals(new NavigationBar.NavigationButton[]{HOME, SHORTS, SUBSCRIPTIONS, LIBRARY}, LegacyNavigationOrder.resolve(4, false, null));
        assertArrayEquals(new NavigationBar.NavigationButton[]{HOME, SHORTS, CREATE, SUBSCRIPTIONS, LIBRARY}, LegacyNavigationOrder.resolve(5, false, null));
        assertArrayEquals(new NavigationBar.NavigationButton[]{HOME, SHORTS, SUBSCRIPTIONS, NOTIFICATIONS, LIBRARY}, LegacyNavigationOrder.resolve(5, true, null));
    }
    @Test public void retainsIdentitiesWhenHiddenTabsSortBeforeVisibleTabs() {
        var cached = new NavigationBar.NavigationButton[]{LIBRARY, HOME, SHORTS, SUBSCRIPTIONS};
        assertArrayEquals(cached, LegacyNavigationOrder.resolve(4, false, cached));
        assertNotSame(cached, LegacyNavigationOrder.resolve(4, false, cached));
    }
    @Test public void rejectsPartialDuplicateOrDifferentLayoutIdentities() {
        var expected = LegacyNavigationOrder.resolve(4, false, null);
        assertNull(LegacyNavigationOrder.resolve(4, false, new NavigationBar.NavigationButton[]{HOME, SHORTS, HOME, LIBRARY}));
        assertArrayEquals(expected, LegacyNavigationOrder.resolve(4, false, new NavigationBar.NavigationButton[]{HOME, SHORTS, null, LIBRARY}));
        assertNull(LegacyNavigationOrder.resolve(4, false, new NavigationBar.NavigationButton[]{HOME, SHORTS, CREATE, LIBRARY}));
        assertNull(LegacyNavigationOrder.resolve(3, false, null));
        assertNull(LegacyNavigationOrder.resolve(6, false, null));
    }
}
