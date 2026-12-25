
import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {

        n = Math.min(n, 6);

        Set<Integer> curr = new HashSet<>();
        curr.add((1 << n) - 1);

        for (int p = 0; p < presses; p++) {
            Set<Integer> next = new HashSet<>();

            for (int state : curr) {
                for (int button = 0; button < 4; button++) {
                    int mask = 0;

                    for (int i = 0; i < n; i++) {
                        boolean flip = false;

                        if (button == 0) flip = true;
                        else if (button == 1) flip = (i + 1) % 2 == 0;
                        else if (button == 2) flip = (i + 1) % 2 == 1;
                        else if (button == 3) flip = i % 3 == 0;

                        if (flip) mask |= (1 << i);
                    }

                    next.add(state ^ mask);
                }
            }

            curr = next;
        }

        return curr.size();
    }
}
