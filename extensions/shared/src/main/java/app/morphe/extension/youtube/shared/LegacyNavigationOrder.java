package app.morphe.extension.youtube.shared;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import app.morphe.extension.youtube.shared.NavigationBar.NavigationButton;

/** Keeps tab identities stable when hidden views lose their screen position. */
final class LegacyNavigationOrder {
    static NavigationButton[] resolve(int count, boolean notifications, NavigationButton[] cached) {
        NavigationButton[] expected;
        if (count == 4) {
            expected = new NavigationButton[]{NavigationButton.HOME, NavigationButton.SHORTS,
                    NavigationButton.SUBSCRIPTIONS, NavigationButton.LIBRARY};
        } else if (count == 5 && notifications) {
            expected = new NavigationButton[]{NavigationButton.HOME, NavigationButton.SHORTS,
                    NavigationButton.SUBSCRIPTIONS, NavigationButton.NOTIFICATIONS, NavigationButton.LIBRARY};
        } else if (count == 5) {
            expected = new NavigationButton[]{NavigationButton.HOME, NavigationButton.SHORTS,
                    NavigationButton.CREATE, NavigationButton.SUBSCRIPTIONS, NavigationButton.LIBRARY};
        } else return null;
        if (cached != null && cached.length == count) {
            Set<NavigationButton> identities = new HashSet<>(Arrays.asList(cached));
            if (identities.size() == count && identities.equals(new HashSet<>(Arrays.asList(expected)))) {
                return cached.clone();
            }
            // Do not relabel a known tab when a partial layout contradicts the fallback.
            for (int i = 0; i < count; i++) {
                if (cached[i] != null && cached[i] != expected[i]) return null;
            }
        }
        return expected;
    }
}
